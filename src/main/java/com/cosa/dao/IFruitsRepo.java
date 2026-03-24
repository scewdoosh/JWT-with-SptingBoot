package com.cosa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cosa.model.Fruits;

public interface IFruitsRepo extends JpaRepository<Fruits, Integer>{
	Fruits findByName(String name);
}
