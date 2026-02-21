package com.example.demo.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.login;
import com.example.demo.repository.loginrepository;
import com.example.demo.service.loginservice;

import jakarta.transaction.Transactional;
@Service
public class loginserviceimplementation implements loginservice {
	@Autowired
	loginrepository repo;
	

	@Override
	public String add(login l) {
		repo.save(l);
		return "successfully added";
	}

	@Override
	public List<login> getall() {
	return repo.findAll();
	
	}
@Transactional
	@Override
	public String delete(String email) {
		// TODO Auto-generated method stub
		repo.deleteByEmail(email);
		return "successfully deleted"+email;
	}

	@Override
	public login getbyemail(String email) {
		// TODO Auto-generated method stub
		return repo.findByEmail(email);
	}

	@Override
	public String update(login l, String email) {
		login l1=repo.findByEmail(email);
		l1.setEmail(l.getEmail());
		l1.setPassword(l.getPassword());
		l1.setAddress(l.getAddress());
		repo.save(l1);
		return "succesfully updated";
	}

	@Override
	public List<login> adddatas(List<login> l) {
		// TODO Auto-generated method stub
	return	repo.saveAll(l);
		
	}

}
