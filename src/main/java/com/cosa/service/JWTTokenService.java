package com.cosa.service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import io.jsonwebtoken.io.Decoders;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTTokenService {


    private static final String SECRET;

    static {
    	//Deprecated since jjwt 0.12+ cause the key and algorithm where the key will be used was defined separately defined
    	//the new way binds the key and algorithm together means no mismatch possibility
//        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    	
    	//here we call the SIG fron jwts which is just collection of the algos you can open deceleration and check.
    	//we call the key() specific to that algo in our case HS256 and build the key
    	//key is in bytes use the base64 to convert it into a string
    	SecretKey key = Jwts.SIG.HS256.key().build();
        SECRET = Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("Generated Secret: " + SECRET);
    }
	public String generateToken(String name) {
		Map<String, Object> claims = new HashMap<>();
//		claims.put(name, claims)

		return Jwts.builder()
		        .claims(claims)
		        .subject(name)
		        .issuedAt(new Date(System.currentTimeMillis()))
		        .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
		        .signWith(getKey())
		        .compact();
		
		
	}
	
	private Key getKey() {
	    byte[] keyBytes = Decoders.BASE64.decode(SECRET);
	    return Keys.hmacShaKeyFor(keyBytes);
	}

	public String extractUserName(String token) {
		return extractUserClaim(token,Claims::getSubject);
	}

	private <T> T extractUserClaim(String token, Function<Claims, T> claimresolver) {
		// TODO Auto-generated method stub
		System.out.println("token in claim class " + token);
		final Claims claims = extractAllClaims(token);
		System.out.println("claims "+ claims);
		return claimresolver.apply(claims);
	}

	private Claims extractAllClaims(String token) {
		// TODO Auto-generated method stub
		System.out.println("Token is extracted all claims "+token);
		return Jwts.parser() //opp of encode it reads of decodes the token
				.verifyWith((SecretKey) getKey()) //passes your secret key to the token so it can verify the signature
				.build().parseSignedClaims(token) //actually passes the token verify it internally
				.getPayload(); //get actual payload information
	}

	public Boolean validateToken(String token, UserDetails userdetails) {
		// TODO Auto-generated method stub
		final String userName = extractUserName(token);
		return (userName.equals(userdetails.getUsername()) && !isTokenExpires(token));
	}

	private boolean isTokenExpires(String token) {
		// TODO Auto-generated method stub
		System.out.println("Token is expired called");
		return extractExpirationToken(token).before(new Date());
	}

	private Date extractExpirationToken(String token) {
	    return extractUserClaim(token, Claims::getExpiration);
	}
	
}
