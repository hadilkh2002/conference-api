package tp.isilB.conference.services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tp.isilB.conference.entities.UserApp;
import tp.isilB.conference.repositories.UserAppRepository;

@Service
public class UserAppService {
    private final UserAppRepository repository;

    public UserAppService(UserAppRepository repository) {
        this.repository = repository;
    }

    public UserApp findUserAppById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
    }
}