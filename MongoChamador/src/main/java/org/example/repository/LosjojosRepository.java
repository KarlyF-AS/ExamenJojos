package org.example.repository;

import org.example.model.Losjojos;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface LosjojosRepository extends MongoRepository<Losjojos, String> {
}
