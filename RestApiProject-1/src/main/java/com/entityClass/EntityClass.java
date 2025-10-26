package com.entityClass;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter

@Entity
public class EntityClass {
	
	@Id
	public Integer id;
	public String name;
	@	Column(unique = true)
	public Long mobilenumber;
	@Column(unique = true)
	public String emailid;
}
