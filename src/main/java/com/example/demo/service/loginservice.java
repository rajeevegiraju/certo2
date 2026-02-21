package com.example.demo.service;

import java.util.List;

import com.example.demo.models.login;

public interface loginservice {
	public String add(login l);//add single data.
	public List<login>getall();//getting or fetch multiple data.
	public String delete(String email);//delete single data.
	public login getbyemail(String email);//single user fetching.
	public String update(login l,String email);//update.
	public List<login>adddatas(List<login>l);//add multiple data.

}
 