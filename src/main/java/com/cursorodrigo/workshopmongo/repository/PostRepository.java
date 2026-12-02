package com.cursorodrigo.workshopmongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.cursorodrigo.workshopmongo.domain.Post;

public interface PostRepository extends MongoRepository<Post, String>{

}
