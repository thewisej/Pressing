package TD.Pressing.Dto.DtoRequests;

import TD.Pressing.enumeration.Role;

import java.time.LocalDate;

public record UtilisateurDtoResquests(
        String nomUtilisateur,
        String password,
        LocalDate dateCreation,
        Role role
) {}
