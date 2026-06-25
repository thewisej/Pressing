package TD.Pressing.Dto.DtoResponses;

import TD.Pressing.enumeration.Role;

import java.time.LocalDate;

public record UtilisateurDtoResponses (
        Long id,
        String nomUtilisateur,
        String password,
        LocalDate dateCreation,
        Role role
){}
