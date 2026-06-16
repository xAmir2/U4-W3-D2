package amirka.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
// Creating table
@Table(name = "events")
public class Events {
    //Creating the various column of the table
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id")
    private long id;
    @Column(name = "event_title", nullable = false, length = 40)
    private String title;
    @Column(name = "event_date")
    private LocalDate date;
    @Column(name = "event_description", nullable = false, length = 100)
    private String description;
    @Column(name = "event_type", nullable = false)
    // Display events type as string
    @Enumerated(EnumType.STRING)
    private EventsType eventsType;
    @Column(name = "event_max_participants")
    private int maxParticipants;

    // Creating empty constructor
    public Events() {
    }

    public Events(String title, LocalDate date, String description, EventsType eventsType, int maxParticipants) {
        this.title = title;
        this.date = date;
        this.description = description;
        this.eventsType = eventsType;
        this.maxParticipants = maxParticipants;
    }

    //Creating the various getters and setters
    public String getTitle() {
        return title;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public EventsType getEventsType() {
        return eventsType;
    }

    public void setEventsType(EventsType eventsType) {
        this.eventsType = eventsType;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    @Override
    public String toString() {
        return "Events{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", date=" + date +
                ", description='" + description + '\'' +
                ", eventsType=" + eventsType +
                ", maxParticipants=" + maxParticipants +
                '}';
    }
}
