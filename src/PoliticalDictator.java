public class PoliticalDictator extends Leader implements PowerActions {
    private String partyName;

    public PoliticalDictator(String name, String country, int yearsInPower, String partyName) {
        super(name, country, yearsInPower);
        this.partyName = partyName;
    }
    public void printDetails() {
        super.printDetails();
        System.out.println("[Party name]          ▪ " + partyName);
    }


    @Override
    public void giveSpeech() {
        System.out.println("[Speech]              ▪ \"Our party leads the nation to greatness!\"");
    }

    @Override
    public void implementPolicy() {
        System.out.println("[Implementation]      ▪ Implements party-centered policies.");
    }

    @Override
    public void repressOpposition() {
        System.out.println("[Repression]          ▪ Uses political purges to silence rivals.");
    }

    @Override
    public void holdParade() {
        System.out.println("[Parade]              ▪ Organizes a party rally and parade.");
    }



}
