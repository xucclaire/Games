public class AdveseralSearch {
    interface State{
        int utility();//score
        State next(Action action);
        Iterable<Action>actions();
      //  double heuristic(); dont need
     //   boolean min = false; - these three could be in search but not state
     //   int countWins();
     //   int countLoss();
        boolean isTerminal();
        public Player turn();=
    }
    interface Action{
    }


    public int maxValue(State s){
        if (s.isTerminal()){
            return s.utility();
        }
        int v = Integer.MIN_VALUE;
        for(Action a : s.actions()){
            v = Math.max(v, minValue(s.next(a)));
        }
        return v;
    }

    public int minValue(State s){
        if(s.isTerminal()) return s.utility();
        int v = Integer.MAX_VALUE;
        for (Action a : s.actions()){
            v = Math.min(v,maxValue(s.next(a)));
        }
        return v;
    }

    public Action MiniMaxDecision(State s){
        // for every possible action, return the action for this state that minimizes (or maximizes) utility
        Action minaction = null;
        int minv = Integer.MAX_VALUE;
        for(Action a: s.actions()){
            if(minv > minValue(s.next(a))){
                minv = minValue(s.next(a));
                minaction = a;
            }
        }
        return minaction;
    }
}
