public class MilitaryDictator extends Leader implements PowerActions {
    private String militaryRank;

    public MilitaryDictator(String name, String country, int yearsInPower, String militaryRank) {
        super(name, country, yearsInPower);
        this.militaryRank = militaryRank;
    }

    @Override
    public void giveSpeech() {
        System.out.println("[Speech]              ▪ \"For order and security!\"");
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("[Military rank]       ▪ " + militaryRank);
    }

    @Override
    public void implementPolicy() {
        System.out.println("[Implementation]      ▪ implements a strict military policy.");
    }

    @Override
    public void repressOpposition() {
        System.out.println("[Repression]          ▪ deploys troops to suppress opposition.");
    }

    @Override
    public void holdParade() {
        System.out.println("[Parade]              ▪ holds a large military parade.");
    }



}