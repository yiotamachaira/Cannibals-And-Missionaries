import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("Give the number of missionaries: ");
        final int n = scanner.nextInt();
        System.out.println("The number of cannibals is the same as the number of missionaries: " + n);

        System.out.print("Give the number of the maximum passengers on the boat: " );
        final int m = scanner.nextInt();

        System.out.print("Give the number of the maximum river crossings: ");
        final int k = scanner.nextInt();
    
        //creating the initial State:
        State state = new State(n, n, 0, 0, 'L', m, n);
        state.setFather(null);
        state.setG(0);
        state.setH(state.heuristic());
        state.setF(state.getH() + state.getG());

        //run the A* algorithm with closed set and get the final state:
        SpaceSearcher searcher = new SpaceSearcher();
        long start = System.currentTimeMillis();
        State finalState = searcher.AStarClosedSet(state, k); //the AStarClosedSet returns the final State of the best path
        long end = System.currentTimeMillis();

        //if no solution is found:
        if(finalState == null){
            System.out.println("\nThere is no solution for the given data!");
        }
        else{ //if a solution is found

            //trace the path from the final state to the initial state 
            ArrayList<State> path = new ArrayList<>();
            State currentState = finalState; //useless, just for no name mistakes

            //continue adding the current state to the path and then changing it to its father until you find the initial state:
            while(currentState!=null){
                path.add(currentState);//the states are being added to path in reverse order
                currentState = currentState.getFather();
            }

            //the path is found and it is in the path Arraylist that includes the States from last to first, so now we just have to print the path in a reverse order:
            System.out.println("\nThis is the best path for the given data:\n ---------------------------");
            for(int i = path.size()-1; i>=0; i--){
                path.get(i).printState();
            }
            System.out.println(" ---------------------------\nTotal of " + (path.size()-1) + " river crossings are required!\nSearch Time: " + (double)(end - start) / 1000 + " sec.");
        }

        scanner.close();
    }
    
}
