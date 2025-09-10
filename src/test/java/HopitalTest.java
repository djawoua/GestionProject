import org.example.Patient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HopitalTest {
    private PriorityQueue<Patient> fileAttente;

    @BeforeEach
    void setUp(){
        fileAttente = new PriorityQueue<>(
                (p1, p2) -> Integer.compare(p2.gravite, p1.gravite)
        );

        fileAttente.add(new Patient("Alice", 30, 1));
        fileAttente.add(new Patient("Bob", 65, 3));
        fileAttente.add(new Patient("Charlie", 40, 2));

    }

    @Test
    void testOrdrePriorite(){
        Patient premier = fileAttente.poll();
        assertEquals("Bob", premier.nom, "Bob doit être traité en premier cas gravite=3");
    }

    @Test
    void testDeuxiemePatient(){
        fileAttente.poll(); // Bob Sort
        Patient Deuxieme = fileAttente.poll();
        assertEquals("Charlie", Deuxieme.nom, "Charlie doit être traité aprés Bob (gravite=2");
    }

    @Test
    void testDernierPatient(){
        fileAttente.poll();//Bob
        fileAttente.poll();//Charlie
        Patient Dernier = fileAttente.poll();
        assertEquals("Alice", Dernier.nom, "Alice doit être traité en dernier(gravite=1)");

    }

    @Test
    void testVideApresTraitement(){
        fileAttente.poll();
        fileAttente.poll();
        fileAttente.poll();
        assertTrue(fileAttente.isEmpty(), "la file doit être vide aprés avoir traité tout les patients");
    }


}
