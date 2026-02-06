import java.util.*;
/*A class that models DFAs. States are just strings while labels
 * are characters. 
 */
public class DFA {
    private Set<String> states; 
    private String initialState;
    private Set<String> finalStates; 
    private Map<String, Map<Character, String>> transitions; 
    // Per les transicions utilitzarem un Map on per cada estat actual guardarem 
    // un altre map amb la clau sent l'input i el valor l'estat al que ens movem 
    
    /*A constructor that builds a DFA with the set of state names 
     * given as arguments. 
     */
    public DFA(String[] states) {
        // Utilitzarem Sets en lloc de llistes ja que aquests no permetes elements (estats) repetits
        this.states = new HashSet<String>(Arrays.asList(states));
        this.finalStates = new HashSet<>();
        this.transitions = new HashMap<>();
    }

    /*Establish the initial state  */
    public void setInitialState(String state) {
        if (states.contains(state)) {
            this.initialState = state;
        } else {
            throw new IllegalArgumentException("L'estat no es troba entre els possibles del DFA");
        }
    }

    /*Mark a state in the DFA as final*/
    public void addFinalState(String state) {
        if (states.contains(state)) {
            this.finalStates.add(state);
        } else {
            throw new IllegalArgumentException("L'estat no es troba entre els possibles del DFA");
        }
    }

    // Method that adds a transition. 
    public void addTransition(String state, Character input, String nextState) {
        if (states.contains(state) && states.contains(nextState)) {
            // Si no tenim transició per aquest estat, creem un nou map amb la transició
            if (!transitions.containsKey(state)) {
                Map<Character, String> newTransition = new HashMap<>();
                newTransition.put(input, nextState);
                transitions.put(state, newTransition);
            } else {
                // Si ja existeix no cal crear un nou map, simplement afegim la transició
                // per exemple podem tenir (q1, '1') -> q2 i després (q1, '0') -> q3 sent q1 clau repetida al map
                transitions.get(state).put(input, nextState);
            }
        } else {
            throw new IllegalArgumentException("L'estat no es troba entre els possibles del DFA");
        }
    }

    /*Given an input string, this method outputs tru if the DFA accepts it.
     * Otherwise it outputs false. 
     */
    public boolean accept(String input) {
        // If no final states defined DFA evaluation will always fail
        if (finalStates.size() < 1) return false;

        String currentState = initialState;
        for(int trans : input.chars().toArray()) {
            // Set the new current state to be the one linked to the transition of the actual current state
            currentState = transitions.get(currentState).get((char)trans);
            // If the given transition is not defined DFA avaluation will fail, no need to proceed
            if (currentState == null) return false;
        }

        return finalStates.contains(currentState);
    }

}
