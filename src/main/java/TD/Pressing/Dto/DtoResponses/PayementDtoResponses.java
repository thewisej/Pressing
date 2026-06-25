package TD.Pressing.Dto.DtoResponses;

import TD.Pressing.enumeration.Statut;

import java.time.LocalDate;

public record PayementDtoResponses (
    Long id,
    Double montant,
    LocalDate date,
    Statut statut
){}
