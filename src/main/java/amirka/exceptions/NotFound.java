package amirka.exceptions;

public class NotFound extends RuntimeException {
    public NotFound(long id) {
        super("Event with the id" + id + "couldn't be found!");
    }
}
