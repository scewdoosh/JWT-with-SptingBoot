package com.cosa.service;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.cosa.model.Fruits;

public class FruitPrinciple implements UserDetails {

	private Fruits fruit;
	
	public FruitPrinciple(Fruits fruit) {
		this.fruit = fruit;
	}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return Collections.singleton(new SimpleGrantedAuthority("USER"));
	}

	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return fruit.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return fruit.getName();
	}

}
