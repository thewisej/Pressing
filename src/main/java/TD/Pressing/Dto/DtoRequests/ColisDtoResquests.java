package TD.Pressing.Dto.DtoRequests;

import TD.Pressing.enumeration.Statut;

import java.time.LocalDate;

public record ColisDtoResquests(
        String description,
        Double poids,
        LocalDate dateDebut,
        LocalDate dateFin,
        Statut statut
) {}
