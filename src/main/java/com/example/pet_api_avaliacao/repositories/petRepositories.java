package com.example.pet_api_avaliacao.repositories;

import com.example.pet_api_avaliacao.entities.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface petRepositories extends JpaRepository<Pet, Integer> {
}
