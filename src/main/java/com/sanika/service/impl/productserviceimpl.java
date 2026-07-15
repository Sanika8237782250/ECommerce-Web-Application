package com.sanika.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanika.entity.product;
import com.sanika.repository.productrepository;
import com.sanika.service.productservice;

@Service
public class productserviceimpl implements productservice {

    @Autowired
    productrepository pr;

    @Override
    public product getById(int id)
    {
    	product p1=null;
    	Optional<product>op=pr.findById(id);
    	if(op.isPresent())
    	{
    		p1 =op.get();
    	}
         return p1;    }

	@Override
	public void saveproduct(product p1) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<product> getAllProducts() {
		// TODO Auto-generated method stub
		return pr.findAll();
	}
		
	
	

}