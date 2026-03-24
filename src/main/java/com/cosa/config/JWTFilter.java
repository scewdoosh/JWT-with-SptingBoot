package com.cosa.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cosa.service.FruitsService;
import com.cosa.service.JWTTokenService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTFilter extends OncePerRequestFilter{
	
	@Autowired
	private JWTTokenService service;

	@Autowired
	private FruitsService userservice;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String token = null;
		String name = null;
		String authHeader = request.getHeader("Authorization");
		if(authHeader != null && authHeader.startsWith("Bearer")) {
			token = authHeader.substring(7);
			name = service.extractUserName(token);
		}
		if(name != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userdetails = userservice.loadUserByUsername(name);
			Boolean status = service.validateToken(token,userdetails);
			if(status) {
				UsernamePasswordAuthenticationToken authToken = 
				        new UsernamePasswordAuthenticationToken(
				            userdetails,
				            null,
				            userdetails.getAuthorities()
				        );
				    
				    authToken.setDetails(new WebAuthenticationDetailsSource()
				            .buildDetails(request));
				    
				    SecurityContextHolder.getContext()
				            .setAuthentication(authToken);
			}
			
		}
		filterChain.doFilter(request, response);
	}
	
}
