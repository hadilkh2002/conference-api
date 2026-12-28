package tp.isilB.conference.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "conferences")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Conference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String thematique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConferenceStatus etat = ConferenceStatus.OPEN;

    @ManyToOne(optional = false)
    @JoinColumn(name = "created_by_id")
    private UserApp createdBy;

    public Conference(String titre, LocalDate dateDebut, LocalDate dateFin,
                      String thematique, UserApp createdBy) {
        this.titre = titre;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.thematique = thematique;
        this.createdBy = createdBy;
    }

    public Conference(String titre, UserApp createdBy) {
        this(titre, LocalDate.now(), LocalDate.now().plusDays(1),
                "General", createdBy);
    }
}