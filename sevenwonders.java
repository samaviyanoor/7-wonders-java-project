
class SevenWonders {
    void displayLocation() {
        System.out.println("this is a wonder of the world.");
    }
}


class GreatWall extends SevenWonders {
    void displayLocation() {
        System.out.println("great wall of chcina: china");
    }
}

class Petra extends SevenWonders {
    void displayLocation() {
        System.out.println("petra: juordan");
    }
}

class Colosseum extends SevenWonders {
    void displayLocation() {
        System.out.println("colosseum: italy");
    }
}

class ChichenItza extends SevenWonders {
    void displayLocation() {
        System.out.println("chichen: mexico");
    }
}

class MachuPicchu extends SevenWonders {
    void displayLocation() {
        System.out.println("machu:peru");
    }
}

class TajMahal extends SevenWonders {
    void displayLocation() {
        System.out.println("taj mahal: india");
    }
}

class ChristTheRedeemer extends SevenWonders {
    void displayLocation() {
        System.out.println("christ the redeemer: bbrazil");
    }
}

// Step 5: Main class to run polymorphism
public class SevenWonders {
    public static void main(String[] args) {
        // We create an array of the PARENT type
        SevenWonders[] wonders = {
            new GreatWall(),
            new Petra(),
            new Colosseum(),
            new ChichenItza(),
            new MachuPicchu(),
            new TajMahal(),
            new ChristTheRedeemer()
        };

        System.out.println("the 7 wonders of the world:");
        
        for (SevenWonders w : wonders) {
            w.displayLocation();
        }
    }
}