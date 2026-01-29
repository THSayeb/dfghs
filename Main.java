// Main class
public class Main {
    public static void main(String[] args) {
        Wonder[] wonders = {
            new GreatWall(), new Petra(), new ChristRedeemer(),
            new MachuPicchu(), new ChichenItza(), new Colosseum(),
            new TajMahal()
        };
        
        System.out.println("Seven Wonders of the World:");
        System.out.println("===========================");
        for (Wonder w : wonders) {
            w.displayInfo();
        }
    }
}

// Abstract base class
abstract class Wonder {
    abstract void displayInfo();
}

// Concrete subclasses
class GreatWall extends Wonder {
    void displayInfo() { System.out.println("Great Wall of China - China"); }
}

class Petra extends Wonder {
    void displayInfo() { System.out.println("Petra - Jordan"); }
}

class ChristRedeemer extends Wonder {
    void displayInfo() { System.out.println("Christ the Redeemer - Brazil"); }
}

class MachuPicchu extends Wonder {
    void displayInfo() { System.out.println("Machu Picchu - Peru"); }
}

class ChichenItza extends Wonder {
    void displayInfo() { System.out.println("Chichen Itza - Mexico"); }
}

class Colosseum extends Wonder {
    void displayInfo() { System.out.println("Roman Colosseum - Italy"); }
}

class TajMahal extends Wonder {
    void displayInfo() { System.out.println("Taj Mahal - India"); }
}