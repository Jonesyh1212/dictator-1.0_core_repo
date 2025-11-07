import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Leader m1 = new MilitaryDictator("General Zod", "Krypton", 15, "General");
        Leader p1 = new PoliticalDictator("Chancellor Palpatine", "Naboo", 20, "The Empire");


        List<Leader> leaders = new ArrayList<>();
        leaders.add(m1);
        leaders.add(p1);



        for (Leader l : leaders) {
            l.printDetails();
            l.giveSpeech();
            System.out.println();
        }


        for (Leader l : leaders) {
            if (l instanceof PowerActions) {
                PowerActions pa = (PowerActions) l;
                System.out.println("            - " + l.name + " -" );
                System.out.println();
                pa.implementPolicy();
                pa.repressOpposition();
                pa.holdParade();
                System.out.println();
            }
        }
    }
}

