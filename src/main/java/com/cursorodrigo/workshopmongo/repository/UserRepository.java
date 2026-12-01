package com.cursorodrigo.workshopmongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.cursorodrigo.workshopmongo.domain.User;

public interface UserRepository extends MongoRepository<User, String>{
	
}
