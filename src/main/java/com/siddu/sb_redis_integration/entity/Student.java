package com.siddu.sb_redis_integration.entity;

import org.springframework.data.redis.core.RedisHash;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@RedisHash("stuHash")
public class Student {

	
	
	private Integer id;
	private String name;
}
