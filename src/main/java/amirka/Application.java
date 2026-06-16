package amirka;

import amirka.dao.EventsDAO;
import amirka.entities.Events;
import amirka.entities.EventsType;
import amirka.exceptions.NotFound;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4w3d2pu");

    public static void main(String[] args) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EventsDAO eventsDAO = new EventsDAO(entityManager);

        Events tomorrowland = new Events("Tomorrowland", LocalDate.of(2026, 7, 17),
                "Tomorrowland is one of the world's largest and most iconic electronic dance music (EDM) festivals.",
                EventsType.PRIVATE, 80000);
        Events coachella = new Events("Coachella 2027", LocalDate.of(2027, 4, 9),
                "Coachella is an iconic annual music and arts festival held in Indio, California.",
                EventsType.PRIVATE, 125000);

        Events rio = new Events("Rio Carnival", LocalDate.of(2027, 2, 5),
                "Rio Carnival is a vibrant festival that showcases Brazil's music, dance, and culture.",
                EventsType.PUBLIC, 80000);

        Events testToDelete = new Events("title", LocalDate.now(), "test", EventsType.PUBLIC, 4324);

        eventsDAO.save(tomorrowland);
        eventsDAO.save(coachella);
        eventsDAO.save(rio);
        eventsDAO.save(testToDelete);

        try {
            Events find = eventsDAO.getById(2);
            System.out.println(find);
        } catch (NotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            eventsDAO.deleteById(4);
        } catch (NotFound e) {
            System.out.println(e.getMessage());
        }

    }
}
