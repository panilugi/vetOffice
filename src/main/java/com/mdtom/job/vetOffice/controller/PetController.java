package com.mdtom.job.vetOffice.controller;


import com.mdtom.job.vetOffice.model.Pet;
import com.mdtom.job.vetOffice.service.PetService;
import com.mdtom.job.vetOffice.service.impl.PetServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService service;

    public PetController(PetServiceImpl service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pet> createPet(@Valid @RequestBody Pet pet) {
        return ResponseEntity.ok(service.create(pet));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPet(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Pet> getAllPets() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
