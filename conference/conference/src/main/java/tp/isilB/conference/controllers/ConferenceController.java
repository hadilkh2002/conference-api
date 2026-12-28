package tp.isilB.conference.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tp.isilB.conference.dto.ConferenceRequest;
import tp.isilB.conference.dto.StatusRequest;
import tp.isilB.conference.entities.Conference;
import tp.isilB.conference.entities.ConferenceStatus;
import tp.isilB.conference.services.ConferenceService;
import java.util.List;

@RestController
@RequestMapping("/conference")
public class ConferenceController {

    private final ConferenceService service;

    public ConferenceController(ConferenceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Conference> create(
            @RequestBody ConferenceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.addConference(request));
    }

    @GetMapping
    public List<Conference> getAll(
            @RequestParam(value = "etat", required = false)
            ConferenceStatus etat) {
        return etat == null
                ? service.findAllConference()
                : service.findByEtat(etat);
    }

    @GetMapping("/{id}")
    public Conference getById(@PathVariable("id") Long id) {
        return service.findConferenceById(id);
    }

    @PutMapping("/{id}")
    public Conference update(@PathVariable("id") Long id,
                             @RequestBody ConferenceRequest request) {
        return service.updateConference(id, request);
    }

    @PatchMapping("/{id}/status")
    public Conference changeStatus(@PathVariable("id") Long id,
                                   @RequestBody StatusRequest request) {
        return service.changeStatus(id,
                request.editorId(), request.status());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable("id") Long id,
            @RequestParam("editorId") Long editorId) {
        service.deleteConference(id, editorId);
        return ResponseEntity.noContent().build();
    }
}