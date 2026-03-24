package com.cosa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cosa.dao.IFruitsRepo;
import com.cosa.model.Fruits;

@Service
public class FruitsService implements UserDetailsService{
	
	@Autowired
	private IFruitsRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Fruits fruit = repo.findByName(username);
		if(fruit == null) throw new UsernameNotFoundException("fruit not found "+username);
		return new FruitPrinciple(fruit);
		
	}
	
}
