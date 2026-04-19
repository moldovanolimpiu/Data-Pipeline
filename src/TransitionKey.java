import java.util.Objects;

public class TransitionKey {

    private State state;
    private Event event;

    public TransitionKey(State state, Event event) {
        this.state = state;
        this.event = event;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if(!(obj instanceof TransitionKey))
            return false;

        TransitionKey other = (TransitionKey) obj;
        return state.equals(other.state) && event.equals(other.event);
    }

    @Override
    public int hashCode() {
        return Objects.hash(state,event);
    }

}
