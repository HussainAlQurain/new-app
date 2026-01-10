package com.example.demo.repo;

import com.example.demo.domain.Meaning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


@RepositoryRestResource
public interface MeaningRepository extends JpaRepository<Meaning, Long> {
}
