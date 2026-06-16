package amirka.dao;

import amirka.entities.Events;
import amirka.exceptions.NotFound;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventsDAO {
    private final EntityManager entityManager;

    public EventsDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Events newEvents) {

        // We create a transaction to be able to edit DB
        EntityTransaction transaction = this.entityManager.getTransaction();
        // We start the transaction
        transaction.begin();
        // As newEvents isn't MANAGED we use persist
        this.entityManager.persist(newEvents);
        // Commit syncs with PersistenceContext with DB
        transaction.commit();

        System.out.println("Event " + newEvents + " was saved!");
    }

    public Events getById(long id) {
        Events event = this.entityManager.find(Events.class, id);
        if (event == null) throw new NotFound(id);
        return event;
    }

    public void deleteById(long id) {
        // We look for the even using ID
        Events event = this.getById(id);
        // We create a transaction
        EntityTransaction transaction = this.entityManager.getTransaction();
        // We start the transaction
        transaction.begin();
        // We let EntityManager know to delete the event from DB
        this.entityManager.remove(event);
        // Commit syncs with PersistenceContext with DB
        transaction.commit();
        System.out.println("Event " + event + " has been deleted from DB!");
    }
}
