package TD.Pressing.Dto.DtoRequests;

import TD.Pressing.enumeration.Statut;

import java.time.LocalDate;

public record PayementDtoRequests(
        Double montant,
        LocalDate date,
        Statut statut
) {}
