class Sport {

    void play() {
        System.out.println("Playing a sport");
    }
}

class OutdoorSport extends Sport {

    void place() {
        System.out.println("Outdoor sports are played outside.");
    }
}

class Tennis extends OutdoorSport {

    void rules() {
        System.out.println("Tennis is played with a racket and ball.");
    }
}
public class mlinherit {

    public static void main(String[] args) {

        Tennis t = new Tennis();

        
        t.play();
        t.place();
        t.rules();