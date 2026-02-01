package com.siddu.sb_redis_integration.repository;

import org.springframework.data.repository.CrudRepository;


import com.siddu.sb_redis_integration.entity.Student;

public interface StudentRepository extends CrudRepository<Student,Integer> {

	
}
