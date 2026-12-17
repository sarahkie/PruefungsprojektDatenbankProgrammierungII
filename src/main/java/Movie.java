import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movieId;
    private String movieTitle;
    private int rating;
    private String genre;
    private int releaseYear;
    private int durationMinutes;
    private String originalLanguage;
    private boolean isChildrensMovie;
}
