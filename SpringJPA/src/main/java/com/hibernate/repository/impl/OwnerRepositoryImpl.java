package com.hibernate.repository.impl;

import com.hibernate.entity.Owner;
import com.hibernate.entity.Pet;
import com.hibernate.exception.OwnerNotFoundException;
import com.hibernate.repository.OwnerRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
@Repository
public class OwnerRepositoryImpl implements OwnerRepository {
    @PersistenceUnit
    private EntityManagerFactory entityManagerFactory;
	@Override
	public void save(Owner owner) {
		try(EntityManager em=entityManagerFactory.createEntityManager()){
            em.getTransaction().begin();
            em.persist(owner);
            em.getTransaction().commit();
        }
	}

	@Override
	public Optional<Owner> findById(int ownerId) {
        try(EntityManager em=entityManagerFactory.createEntityManager()){
            Owner owner=em.find(Owner.class,ownerId);
            return Optional.of(owner);
        }
	}

	@Override
	public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException{
        try(EntityManager em=entityManagerFactory.createEntityManager()){
            em.getTransaction().begin();
            Owner owner=em.find(Owner.class,ownerId);
            if (Objects.isNull(owner)) {
                throw new OwnerNotFoundException("Owner not found");
            }
            Pet pet=owner.getPet();
            if (Objects.nonNull(pet)) {
                pet.setName(petName);
                em.merge(pet);
            }
            em.getTransaction().commit();
        }
	}

	@Override
	public void deleteById(int ownerId) throws OwnerNotFoundException{
        try(EntityManager em=entityManagerFactory.createEntityManager()){
            em.getTransaction().begin();
            Owner owner= em.find(Owner.class,ownerId);
            if(Objects.nonNull(owner)){
                em.remove(owner);
            }else{
                throw new OwnerNotFoundException("owner not found");
            }
            em.getTransaction().commit();
        }
	}

	@Override
	public List<Owner> findAll() {
		throw new UnsupportedOperationException("Fetching all owners is not supported.");
	}
}

