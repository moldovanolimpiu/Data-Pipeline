import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException, IOException {

        StateMachine sm = new StateMachine();
        sm.insertState(State.UPLOAD_DONE, Event.INGEST, State.INGEST_DONE);
        sm.insertState(State.INGEST_DONE, Event.ANALYSE, State.ANALYSE_DONE);
        sm.insertState(State.ANALYSE_DONE, Event.DO_VISUALS, State.VISUALS_DONE);
        sm.insertState(State.VISUALS_DONE, Event.DO_AUDIOTEXT, State.AUDIOTEXT_DONE);
        sm.insertState(State.AUDIOTEXT_DONE, Event.DO_COMPLIANCE, State.COMPLIANCE_DONE);
        sm.insertState(State.COMPLIANCE_DONE, Event.DO_PACKAGING, State.PACKAGING_DONE);
        sm.insertState(State.PACKAGING_DONE, Event.DO_COMPLETION, State.COMPLETED);
        String filePath = "./movie/Escape_From_Tarkov_Story_Trailer.mp4";
        //sm.insertState(State.VALIDATED,Event.PAY, State.PAID);

        Mediator mediator = new Mediator(sm, filePath);

        mediator.handleEvent(Event.INGEST);
        mediator.handleEvent(Event.ANALYSE);
        mediator.handleEvent(Event.DO_VISUALS);
        mediator.handleEvent(Event.DO_AUDIOTEXT);
        mediator.handleEvent(Event.DO_COMPLIANCE);
        mediator.handleEvent(Event.DO_PACKAGING);
        mediator.handleEvent(Event.DO_COMPLETION);
        //mediator.handleEvent(Event.PAY);

    }
}