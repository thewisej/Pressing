package TD.Pressing.Dto.DtoResponses;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public record ClientDtoResponses (
         Long id,
         String nom,
         String prenom,
         String contact,
         String adresse,
        LocalDate dateCreation
){}
