package tp.isilB.conference.services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tp.isilB.conference.dto.ConferenceRequest;
import tp.isilB.conference.entities.Conference;
import tp.isilB.conference.entities.ConferenceStatus;
import tp.isilB.conference.repositories.ConferenceRepository;
import java.util.List;

@Service
public class ConferenceService {

    private final ConferenceRepository repository;
    private final UserAppService userAppService;

    public ConferenceService(ConferenceRepository repository,
                             UserAppService userAppService) {
        this.repository = repository;
        this.userAppService = userAppService;
    }

    public Conference addConference(ConferenceRequest r) {
        validate(r);
        Conference c = new Conference(r.titre(), r.dateDebut(),
                r.dateFin(), r.thematique(),
                userAppService.findUserAppById(r.editorId()));
        return repository.save(c);
    }

    public List<Conference> findAllConference() {
        return repository.findAll();
    }

    public List<Conference> findByEtat(ConferenceStatus etat) {
        return repository.findByEtat(etat);
    }

    public Conference findConferenceById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Conférence introuvable"));
    }

    public Conference updateConference(Long id, ConferenceRequest r) {
        Conference c = findConferenceById(id);
        requireOwner(r.editorId(), c);
        validate(r);
        c.setTitre(r.titre());
        c.setDateDebut(r.dateDebut());
        c.setDateFin(r.dateFin());
        c.setThematique(r.thematique());
        return repository.save(c);
    }

    public Conference changeStatus(Long id, Long editorId,
                                   ConferenceStatus next) {
        Conference c = findConferenceById(id);
        requireOwner(editorId, c);
        if (next == null || next.ordinal() != c.getEtat().ordinal() + 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Changement d'état invalide");
        }
        c.setEtat(next);
        return repository.save(c);
    }

    public void deleteConference(Long id, Long editorId) {
        Conference c = findConferenceById(id);
        requireOwner(editorId, c);
        repository.delete(c);
    }

    private void validate(ConferenceRequest r) {
        if (r.titre() == null || r.titre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Titre obligatoire");
        }
        if (r.dateDebut() == null || r.dateFin() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Dates obligatoires");
        }
        if (r.dateFin().isBefore(r.dateDebut())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Date de fin avant le début");
        }
    }

    private void requireOwner(Long editorId, Conference c) {
        if (editorId == null
                || !c.getCreatedBy().getId().equals(editorId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Réservé au créateur de la conférence");
        }
    }
}