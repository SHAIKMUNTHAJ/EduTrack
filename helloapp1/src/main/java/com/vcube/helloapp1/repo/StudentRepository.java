package com.vcube.helloapp1.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.helloapp1.model.Student70;

public interface StudentRepository extends JpaRepository<Student70,Integer>{



	public Student70 findByName(String name);
	Optional<Student70> findByPhone(long phone) ;
		
	
}
