package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entityClass.EntityClass;

public interface RepoInterface extends JpaRepository<EntityClass,Integer>
{

}
