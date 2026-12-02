public class Main {
    public static void main(String[] args) {
        System.out.println("Language Description: " + Language.getDescription());

        for (int p : new int[] {1, 3, 7}) {
            System.out.println("\n Pumping Setup for p = " + p + " ");
            PumpingSetup.printSetup(p);
            System.out.println();
            
            String w = PumpingSetup.chosenString(p);
            PumpingAnalysis.printPumpingAnalysis(w, p);
            boolean rejectAll = true;
            for (var map : PumpingAnalysis.getDecompositionList(w, p)) {
                String x = map.get("x");
                String y = map.get("y");
                String z = map.get("z");
                String pumped = PumpingAnalysis.pumpedString(x, y, z, 0);
                boolean isMember = Language.isMember(pumped);
                System.out.println( "\nx = \"" + x + "\", y = \"" + y + "\", z = \"" + z + "\"");
                System.out.println("With j = 0, pumped string = \"" + pumped + "\"");
                System.out.println("In L: " + isMember);
                if (isMember) {
                    rejectAll = false;
                    System.out.println("this decomposition does not lead to a contradiction.");
                }
                else {
                     System.out.println("Removing y removes " + y.length() + " zeros, leaving " + (p - y.length()) + " zeros and " + p + " ones. These counts differ.");
                }
            }
            System.out.println("all decompositions rejected for p = " + p+ ": " + rejectAll);
        }
        System.out.println("\nfor any p >= 1, every valid y contains k zeros, "+ "where 1 <= k <= p.");
        System.out.println("Pumping with j = 0 produces 0^(p-k)1^p, "+ "which is outside L because the counts differ.");
        System.out.println("this contradicts the Pumping Lemma requirement "+ "that some valid decomposition works for every j >= 0.");
        System.out.println("therefore, L is not regular.");

    }
}
