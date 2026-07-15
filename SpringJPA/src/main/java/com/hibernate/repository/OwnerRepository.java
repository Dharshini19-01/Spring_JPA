package com.hibernate.repository;

import com.hibernate.entity.Owner;
import com.hibernate.exception.OwnerNotFoundException;

import java.util.List;
import java.util.Optional;

public interface OwnerRepository {

	void save(Owner owner);

	Optional<Owner> findById(int ownerId);

	void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;

	void deleteById(int ownerId) throws OwnerNotFoundException;

	List<Owner> findAll();
}
