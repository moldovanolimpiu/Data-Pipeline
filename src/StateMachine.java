import java.util.HashMap;
import java.util.Map;

public class StateMachine {
    private Map<TransitionKey, State> transitions = new HashMap<TransitionKey, State>();

    public void insertState(State current, Event event, State next) {
        transitions.put(new TransitionKey(current, event), next);
    }

    public State getNextState(State current, Event event) {

        return transitions.getOrDefault(new TransitionKey(current, event) ,State.FAILED);

    }


}
