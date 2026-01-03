package com.example.demo.repo;

import com.example.demo.domain.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface WordRepository extends JpaRepository<Word, Long> {
}
