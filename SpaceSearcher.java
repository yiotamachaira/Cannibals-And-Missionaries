import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

//frontier == metwpo anazhthshs
public class SpaceSearcher
{
    private ArrayList<State> frontier; //this is sorted based on the f value
    private HashSet<State> closedSet;

    SpaceSearcher()
    {
        this.frontier = new ArrayList<>();
        this.closedSet = new HashSet<>();
    }

    State AStarClosedSet(State initialState, int k)
    {
        if(initialState.isFinal()){
            return initialState;
        } 

        // the frontier is empty at first
        // step 1: put initial state in the frontier
        this.frontier.add(initialState); //now the frontier only has the initial state

        // step 2: check for empty frontier. 
        while(!this.frontier.isEmpty()) //start the A* loop
        {
            // step 3: get the first node out of the frontier.
            State currentState = this.frontier.remove(0); //this is the State I want to start from and find its children

            //step 4: if the current state's g exceeds the maximum crossings k, continue to the next state of the frontier
            if(currentState.getG() > k){
                continue;//skip this state and go to step 2
            }

            // step 5: if final state, return.
            if(currentState.isFinal()){
                return currentState;
            } 

            // step 6: if the State is not in the closed set, put the children at the frontier and the State in the closed set
            // else go to step 2.
            if(!(this.closedSet.contains(currentState)))
            {
                this.closedSet.add(currentState);
                this.frontier.addAll(currentState.getChildren());//children of the initial state
                
                // step 7: sort the frontier based on the f score to get the lowest f as first
                Collections.sort(this.frontier); //this is needed for step 3, when we pick the first element of the frontier it has to be the one with the lowest f
            }

        }
        return null;//returns null if the frontier is empty which means no solution was found
    }

}