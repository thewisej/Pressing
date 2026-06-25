package TD.Pressing.Dto.DtoResponses;

import TD.Pressing.enumeration.Statut;

import java.time.LocalDate;

public record ColisDtoResponses(
        Long id,
        String description,
        Double poids,
        LocalDate dateDebut,
        LocalDate dateFin,
        Statut statut
) { }
