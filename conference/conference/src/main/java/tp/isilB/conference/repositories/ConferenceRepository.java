package tp.isilB.conference.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tp.isilB.conference.entities.Conference;
import tp.isilB.conference.entities.ConferenceStatus;
import java.util.List;

public interface ConferenceRepository
        extends JpaRepository<Conference, Long> {

    List<Conference> findByEtat(ConferenceStatus etat);

    List<Conference> findByCreatedById(Long editorId);
}