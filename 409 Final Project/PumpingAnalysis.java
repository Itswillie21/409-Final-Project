
// Role 3: Decomposition & Pumping Analysis 
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class PumpingAnalysis{

    // decomposition
    public static List<HashMap<String,String>> getDecompositionList(String w, int p){
        List <HashMap<String,String>> list = new ArrayList<>();
        for(int i = 0; i <= p; i++){
            for(int k = 0; i + k <= w.length(); k++){

                String x = w.substring(0, i);
                String y = w.substring(i, i + k);
                String z = w.substring(i + k);

                if(isValidDecomposition(x,y,p)){
                    HashMap<String,String> decomposition = new HashMap<>();
                    decomposition.put("x", x);
                    decomposition.put("y", y);
                    decomposition.put("z", z);

                    list.add(decomposition);
                }
            }
        }
        
        return list;
    }

    //  to check if the decomposition follow the pumping lemma rules : |xy| <= p and |y| > 0
    public static boolean isValidDecomposition(String x, String y, int p) {
        return x.length() + y.length() <= p && y.length() > 0;
    }

    //pumped string xy^jz 
    public static String pumpedString(String x, String y, String z, int j){
        if(j < 0){
            throw new IllegalArgumentException("pumping value j >= 0");
        }
        return x+y.repeat(j)+z;
    }

    // pump down when j = 0
    public static void pumpDown( List <HashMap<String,String>> list, String w){
       int j = 0;
       System.out.println("Pumping down:");
       for(HashMap<String,String> map : list){
            String x = map.get("x");
            String y = map.get("y");
            String z = map.get("z");

            String pumped = pumpedString(x,y,z,j);

            System.out.println(" Original string: "+ w);
            System.out.println(" Pumped string: "+ pumped);
       }
    }

    // pump up when j = 2
    public static void pumpUp(List <HashMap<String,String>> list, String w){
       int j = 2;
       System.out.println("Pumping up:");
       for(HashMap<String,String> map : list){
            String x = map.get("x");
            String y = map.get("y");
            String z = map.get("z");

            String pumped = pumpedString(x,y,z,j);

            System.out.println(" Original string: "+ w);
            System.out.println(" Pumped string: "+ pumped);
       }
    }

    // Prints the Pumping Analysis and Decomposition
    public static void printPumpingAnalysis(String w, int p) {
        // get all valid decomposition to analyze the pumpable substring(s)
        List <HashMap<String,String>> list = getDecompositionList(w,p);
        System.out.println("\nValid Decompositions:");
        for(HashMap<String, String> map : list){
            String x = map.get("x");
            String y = map.get("y");
            String z = map.get("z");

            System.out.println("x = " + x + ",y = " + y + ",z = " + z);
        }

       System.out.println("Case Analysis:");
         System.out.println("Since |xy| <= p, y must be within the first p characters of w, so the first p characters of w are all 0s.");
       System.out.println("Therefore, all legal y contains only 0s and |y| > 0");

       System.out.println("Pumping Choice:");
       pumpDown(list, w);
       pumpUp(list, w);

    }

    public static void main(String[] args) {
        for (int p : new int[] {1, 3, 7}) {
            String w = PumpingSetup.chosenString(p);
            printPumpingAnalysis(w,p);
        }


        
    }
}