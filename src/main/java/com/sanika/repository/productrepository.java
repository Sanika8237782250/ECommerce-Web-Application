package com.sanika.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanika.entity.product;

public interface productrepository extends JpaRepository<product, Integer> {

}
