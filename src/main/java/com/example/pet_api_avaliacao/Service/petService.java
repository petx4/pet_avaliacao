package com.example.pet_api_avaliacao.Service;

import com.example.pet_api_avaliacao.entities.Pet;
import com.example.pet_api_avaliacao.repositories.petRepositories;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class petService {

    private final petRepositories repository;
    public petService(petRepositories repository){
this.repository = repository;
    }
public List<Pet> mostrarPet() {
    List<Pet> petList = new ArrayList<>();
    return repository.findAll();
}
        public void criarPet(Pet pets){
Pet p = new Pet();
    p.setNome(pets.getNome());
            p.setRaca(pets.getRaca());
            p.setIdade(pets.getIdade());
            p.setId(pets.getId());
            repository.save(p);
        }
}
