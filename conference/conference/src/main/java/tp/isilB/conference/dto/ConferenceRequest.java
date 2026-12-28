package tp.isilB.conference.dto;

import java.time.LocalDate;

public record ConferenceRequest(String titre, LocalDate dateDebut,
                                LocalDate dateFin, String thematique, Long editorId) {
}