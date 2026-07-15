package com.hibernate.util;

import com.hibernate.dto.PetDTO;
import com.hibernate.entity.DomesticPet;
import com.hibernate.entity.Pet;
import com.hibernate.entity.WildPet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface PetMapper {
    default PetDTO toPetDTO(Pet pet){
        return switch (pet) {
            case DomesticPet domesticPet -> domesticPetToDomesticPetDTO(domesticPet);
            case WildPet wildPet -> wildPetToWildPetDTO(wildPet);
            default -> throw new IllegalArgumentException("Pet not found");
        };
    }
    @Mapping(target = "ownerDTO.petDTO",ignore = true)
    @Mapping(source ="owner" ,target ="ownerDTO" )
    PetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);
    @Mapping(target = "ownerDTO.petDTO",ignore = true)
    @Mapping(source ="owner",target ="ownerDTO")
    PetDTO wildPetToWildPetDTO(WildPet wildPet);

}
