# Cannibals and Missionaries using A* Search

## Overview

This project solves the **Missionaries and Cannibals problem** using the **A*** search algorithm with a closed set.

The objective is to transfer all individuals from the left bank to the right bank without violating constraints, while minimizing the number of river crossings.

---

## Implementation

The program is structured around three main components:

* **Main.java**
  Handles user interaction and execution. It reads input parameters (number of missionaries, boat capacity, maximum crossings), initializes the starting state, runs the A* search, and prints the optimal path along with execution time. 

* **State.java**
  Represents a configuration of the problem. It stores the number of missionaries and cannibals on each side and the boat position.
  It is responsible for:

  * validating states based on constraints
  * generating all possible valid next states
  * computing the heuristic value
  * tracking the path (parent state and cost values g, h, f) 

* **SpaceSearcher.java**
  Implements the A* search algorithm. It maintains a frontier of states sorted by their cost (f = g + h) and a closed set to avoid revisiting states.
  It expands states, applies constraints such as maximum crossings, and returns the optimal solution if one exists. 

---

## How to Run

```bash
javac *.java
java Main
```

Then provide:

* number of missionaries (same as cannibals)
* boat capacity
* maximum number of crossings

---

## Output

* Displays the optimal sequence of moves
* Prints total crossings and execution time
* If no solution exists, prints an appropriate message

---

## Author

Panagiota Machaira, Student ID: 3210119
