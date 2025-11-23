package com.mdtom.job.vetOffice.repository.mock;

import com.mdtom.job.vetOffice.model.Pet;
import com.mdtom.job.vetOffice.repository.PetRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MockPetRepository implements PetRepository {

    private final Map<Long, Pet> storage = new HashMap<>();
    private long idCounter = 1L;

    @Override
    public Pet save(Pet pet) {
        if (pet.getId() == null) {
            pet.setId(idCounter++);
        }
        storage.put(pet.getId(), pet);
        return pet;
    }

    @Override
    public Optional<Pet> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Pet> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}
