import java.io.IOException;

public class Mediator {

    private StateMachine stateMachine;
    private State currentState = State.UPLOAD_DONE;
    private Workflow workflow = new Workflow();
    private String filePath;

    public Mediator(StateMachine stateMachine, String filePath) {
        this.stateMachine = stateMachine;
        this.filePath = filePath;
    }

    public void handleEvent(Event event) throws InterruptedException, IOException {
        State nextState = stateMachine.getNextState(currentState, event);

        workflow.doWork(currentState, filePath);

        if(nextState == State.FAILED){
            System.out.println("FAILED for event " + event );
            currentState = State.FAILED;
            return;
        }



        System.out.println("Transition: " + currentState + " to " + nextState );
        currentState = nextState;
    }


}
