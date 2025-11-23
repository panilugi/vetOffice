package com.mdtom.job.vetOffice.service.impl;


import com.mdtom.job.vetOffice.model.Pet;
import com.mdtom.job.vetOffice.repository.PetRepository;
import com.mdtom.job.vetOffice.service.PetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetServiceImpl implements PetService {

    private static final Logger log = LoggerFactory.getLogger(PetServiceImpl.class);

    @Autowired
    PetRepository petRepository;

    public Pet create(Pet pet) {
        return petRepository.save(pet);
    }

    public Optional<Pet> getById(Long id) {
        return petRepository.findById(id);
    }

    public List<Pet> getAll() {
        return petRepository.findAll();
    }

    public void delete(Long id) {
        petRepository.deleteById(id);
    }
}
