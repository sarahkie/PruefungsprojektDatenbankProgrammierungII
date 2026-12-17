import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long actorId;
    private String firstName;
    private String lastName;
    private int rating;
    private int age;
    private boolean isOscarWinner;
}

