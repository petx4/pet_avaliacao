package com.example.pet_api_avaliacao.controller;

import com.example.pet_api_avaliacao.Service.petService;
import com.example.pet_api_avaliacao.entities.Pet;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/pets")
@RestController
public class petController {

    private final petService PetService;
public petController(petService petService){this.PetService=petService;}

    @GetMapping
    public List<Pet> mostrarPets(){
    return PetService.mostrarPet();
    }
@PostMapping
    public void criar
        (@RequestBody Pet pet){ PetService.criarPet(pet);}
}
