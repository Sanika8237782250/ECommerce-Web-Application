package com.sanika.service;

import java.util.List;
import java.util.Optional;

import com.sanika.entity.product;

public interface productservice {
public abstract void saveproduct(product p1);
public abstract List<product> getAllProducts();
public abstract product getById(int id);
}
