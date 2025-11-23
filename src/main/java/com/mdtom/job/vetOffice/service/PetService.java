package com.mdtom.job.vetOffice.service;

import com.mdtom.job.vetOffice.model.Pet;

import java.util.List;
import java.util.Optional;

public interface PetService {

    Pet create(Pet pet);

    Optional<Pet> getById(Long id);

    List<Pet> getAll();

    void delete(Long id);

}
