import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

public class State implements Comparable<State>{//so that I can make a comparator to compare States based on their f value(it is needed for SpaceSearcher)

    private int cannibalsLeft;
    private int cannibalsRight;
    private int missionariesLeft;
    private int missionariesRight;
    private char boat;
    private int mCapacity;//boat capacity
    private int nNumber;//number of missionaries, the same number is used for the number of cannibal

    private State father = null;
    private int h = 0;
    private int g = 0;
    private int f = 0; //f=h+g

    //constructor
    State(int missionariesLeft, int cannibalsLeft, int missionariesRight, int cannibalsRight, char boat, int mCapacity, int nNumber){
        this.missionariesLeft = missionariesLeft;
        this.cannibalsLeft = cannibalsLeft;
        this.missionariesRight = missionariesRight;
        this.cannibalsRight = cannibalsRight;
        this.boat = boat;
        this.mCapacity = mCapacity;
        this.nNumber = nNumber;
    }

    //copy constructor
    State(State state){
        this.missionariesLeft = state.missionariesLeft;
        this.cannibalsLeft = state.cannibalsLeft;
        this.missionariesRight = state.missionariesRight;
        this.cannibalsRight = state.cannibalsRight;
        this.boat = state.boat;
        this.mCapacity = state.mCapacity;
        this.nNumber = state.nNumber;
        this.father = state.father;
        this.h = state.h;
        this.g = state.g;
        this.f = state.f;
    }

    //setters & getters

    public void setFather(State father){
        this.father = father;
    }

    public void setH(int h){
        this.h = h;
    }

    public void setG(int g){
        this.g = g;
    }

    public void setF(int f){
        this.f = f;
    }

    public void setcannibalsRight(int cannibalsRight){
        this.cannibalsRight = cannibalsRight;
    }

    public void setcannibalsLeft(int cannibalsLeft){
        this.cannibalsLeft = cannibalsLeft;
    }

    public void setmissionariesLeft(int missionariesLeft){
        this.missionariesLeft=missionariesLeft;
    }

    public void setmissionariesRight(int missionariesRight){
        this.missionariesRight=missionariesRight;
    }

    public void setBoatSide(char boat){
        this.boat=boat;
    }

    public void setMCapacity(int mCapacity){
        this.mCapacity = mCapacity;
    }

    public void setNNumber(int nNumber){
        this.nNumber = nNumber;
    }

    State getFather(){
        return this.father;
    }

    public int getH(){
        return h;
    }

    public int getG(){
        return g;
    }

    public int getF(){
        return f;
    }

    public int getcannibalsLeft(){
        return cannibalsLeft;
    }

    public int getcannibalsRight(){
        return cannibalsRight;
    }

    public int getmissionariesLeft(){
        return missionariesLeft;
    }

    public int getmissionariesRight(){
        return missionariesRight;
    }

    public char getBoatSide(){
        return boat;
    }

    public int getMCapacity(){
        return mCapacity;
    }

    public int getNNumber(){
        return nNumber;
    }

    //methods

    public boolean isValid() { 
        // Check if the number of Missionaries and Cannibals on both sides is >=0
        if ((this.missionariesLeft >= 0 && this.missionariesRight >= 0 && this.cannibalsLeft >= 0 && this.cannibalsRight >= 0)
            // Check whether the number of Missionaries on the Left and Right side equals N(nNumber)
            && (this.missionariesLeft + this.missionariesRight == nNumber)
            // Check whether the number of Cannibals on the Left and Right side equals N(nNumber)
            && (this.cannibalsLeft + this.cannibalsRight == nNumber)
            //Check if the cannibals do not outnumber the missionaries on the left side, if the missionaries are more than zero
            && ((missionariesLeft==0) || (missionariesLeft >= cannibalsLeft))
            //Check if the cannibals do not outnumber the missionaries on the right side, if the missionaries are more than zero
            && ((missionariesRight==0) || (missionariesRight >= cannibalsRight))){
            
                return true;        
        }
        return false;
    }

    public boolean isFinal(){//check if a state is the final state
        return (this.getcannibalsLeft()==0 && this.getmissionariesLeft()==0 && this.getBoatSide()=='R'); 
    }

    public boolean moveRight(int missionaries, int cannibals) {
        
        if((missionariesLeft == 0 && cannibalsLeft == 0)||(boat == 'R')|| (missionaries + cannibals > mCapacity) || (missionariesLeft < missionaries) || (cannibalsLeft < cannibals)){
            return false;
        }

        // boat on the left side
        //rearrange missionaries, cannibals and the boat
        missionariesLeft -= missionaries;
        cannibalsLeft -= cannibals;

        missionariesRight += missionaries;
        cannibalsRight += cannibals;

        boat = 'R';

        return true;
    }

    public boolean moveLeft(int missionaries, int cannibals) {
        
        if((missionariesRight == 0 && cannibalsRight == 0)||(boat == 'L')|| (missionaries + cannibals > mCapacity) || (missionariesRight < missionaries) || (cannibalsRight < cannibals)){
            return false;
        }

        // boat on the right side
        //rearrange missionaries, cannibals and the boat
        missionariesRight -= missionaries;
        cannibalsRight -= cannibals;
   
        missionariesLeft += missionaries;
        cannibalsLeft += cannibals;
        
        boat = 'L';

        return true;
    }

    public void printState() {
    
        String boatie = " \\____/ ";

        if(getBoatSide()=='R'){
            boatie = " \\__R__/ ";
        }
        else if(getBoatSide()=='L'){
            boatie = " \\__L__/ ";
        }

        System.out.println("| " + missionariesLeft + "M, " + cannibalsLeft + "C |" + boatie + "| " + missionariesRight + "M, " + cannibalsRight + "C |");
    }

    public int heuristic() { //4.3 h1
        int n = missionariesLeft + cannibalsLeft; //total number of people on the left side

        if (n == 0) {
            return 0;//final state
        } else if (boat == 'R') { 
            return 2 * n; 
        } else if (n == 1 && boat == 'L') { 
            return 1; 
        } else {
            return 2 * n - 3;
        }

    }

    public ArrayList<State> getChildren(){
        ArrayList<State> children = new ArrayList<>();

        //get all the possible combinations
        for(int m = 0;m<=mCapacity;m++){
            for(int c=0;c<=mCapacity;c++){
                
                if(m+c==0 || m+c>mCapacity){
                    continue;
                }

                // very important to create a copy of current state before each move.
                State child = new State(this);
                if(child.moveLeft(m, c) && child.isValid())
                {
                    child.setFather(this);
                    child.setG(this.g + 1);
                    child.setH(child.heuristic());
                    child.setF(child.getG() + child.getH());
                    children.add(child);
                }

                // very important to create a copy of current state after each move.
                child = new State(this); 
                if(child.moveRight(m, c) && child.isValid())
                {
                    child.setFather(this);
                    child.setG(this.g + 1);
                    child.setH(child.heuristic());
                    child.setF(child.getG() + child.getH());
                    children.add(child);
                }
            }
        }
        return children;
    }

    @Override
    public int compareTo(State other){ //State objects can be directly compared based on their f values
        return Integer.compare(this.getF(), other.getF()); //compare based on the f value
    }

    @Override
    public boolean equals(Object obj) { //Two states are equal if their attributes are the same, meaning all properties (missionariesLeft, cannibalsLeft, etc.) should be equal
        
        //check if it is the same object
        if (this == obj){
            return true;
        } 
        
        //check if they have the same class
        if (obj == null || getClass() != obj.getClass()){
            return false;
        } 
        
        State other = (State) obj;
        return this.missionariesLeft == other.missionariesLeft &&
            this.cannibalsLeft == other.cannibalsLeft &&
            this.missionariesRight == other.missionariesRight &&
            this.cannibalsRight == other.cannibalsRight &&
            this.boat == other.boat;
        
    }

    @Override
    public int hashCode() { //generates a hash code based on all fields used in equals
        return Objects.hash(missionariesLeft, cannibalsLeft, missionariesRight, cannibalsRight, boat);
    }

}