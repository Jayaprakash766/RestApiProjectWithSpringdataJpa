package com.controller;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
 import  com.RestApiProject1Application;
import com.entityClass.EntityClass;
import com.repository.RepoInterface;

@RestController

@EnableJpaRepositories("com.repository")
public class ControllerClass {

   @Autowired
	RepoInterface repoInterface;
	
	@GetMapping("/alldetails")
	public String getDetails() {
		//This Method is used for to fetch all details.
		List<EntityClass> all = repoInterface.findAll();
		if (all!=null) {
			for(EntityClass entityClass:all) {
				return(entityClass.id+" "+entityClass.name+" "+entityClass.emailid+" "+entityClass.mobilenumber);
			}
		}
		return "No Data is Present";
	}	
	@PutMapping("/save")
	public String  save(Integer id,String name,Long mobilenumber,String emailid) {
		//This Method is used  to register
		EntityClass entityClass=new EntityClass();
		entityClass.id=id;
		entityClass.name=name;
		entityClass.mobilenumber=mobilenumber;
		entityClass.emailid=emailid;
		EntityClass save = repoInterface.save(entityClass);
		System.out.println("Saved Successfully");
		return name;
	}
	
	@GetMapping("/getbyid")
	public String getbyid(Integer id) {
		//This Method is used to find details by using id.
		EntityClass entityClass = repoInterface.findById(id).orElseThrow(() -> new NullPointerException());
		return(entityClass.id+" "+entityClass.name+" "+entityClass.emailid+" "+entityClass.mobilenumber);
	}
	@PostMapping("/update")
	public String updateDetails(Integer id,String name,Long mobilenumber,String emailid) {
		//This Method is used to update Details
		EntityClass entityClass=new EntityClass();
		entityClass.id=id;
		entityClass.name=name;
		entityClass.mobilenumber=mobilenumber;
		entityClass.emailid=emailid;
		EntityClass update= repoInterface.save(entityClass);
		System.out.println("Updated Successfully");
		return ""+update;
	}
}

