package tp.isilB.conference;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tp.isilB.conference.entities.Conference;
import tp.isilB.conference.entities.UserApp;
import tp.isilB.conference.repositories.ConferenceRepository;
import tp.isilB.conference.repositories.UserAppRepository;
import java.time.LocalDate;

@SpringBootApplication
public class ConferenceApplication implements CommandLineRunner {

	private final UserAppRepository users;
	private final ConferenceRepository conferences;

	public ConferenceApplication(UserAppRepository users,
								 ConferenceRepository conferences) {
		this.users = users;
		this.conferences = conferences;
	}

	public static void main(String[] args) {
		SpringApplication.run(ConferenceApplication.class, args);
	}

	@Override
	public void run(String... args) {
		UserApp editor = users.save(new UserApp(null, "Editeur"));
		conferences.save(new Conference("ICSE 2027",
				LocalDate.of(2027, 5, 10),
				LocalDate.of(2027, 5, 12),
				"Software Engineering", editor));
	}
}