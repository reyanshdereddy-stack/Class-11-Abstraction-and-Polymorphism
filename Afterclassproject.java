class SevenWonders {
    void location(){
        System.out.println("Location is ");
    }
    void famousfor(){
        System.out.println("Location is famous for ");
    }
}
class GreatWallOfChina extends SevenWonders {
    void location(){
        System.out.println("China");
    }
    void famousfor(){
        System.out.println("Length");
    }
}
class Petra extends SevenWonders {
    void location(){
        System.out.println("Jordan");
    }
    void famousfor(){
        System.out.println("Carving");
    }
}
class MachuPicchu extends SevenWonders {
    void location(){
        System.out.println("Peru");
    }
    void famousfor(){
        System.out.println("Location");
    }
}
class ChristTheRedeemer extends SevenWonders {
    void location(){
        System.out.println("Brazil");
    }
    void famousfor(){
        System.out.println("Stature");
    }
}
class ChichenItza extends SevenWonders {
    void location(){
        System.out.println("Mexico");
    }
    void famousfor(){
        System.out.println("Geometry");
    }
}
class Colosseum extends SevenWonders {
    void location(){
        System.out.println("Italy");
    }
    void famousfor(){
        System.out.println("Amphitheater");
    }
}
class TajMahal extends SevenWonders {
    void location(){
        System.out.println("India");
    }
    void famousfor(){
        System.out.println("Symmetry");
    }
}
class Afterclassproject {
    public static void main(String[] args) {
        SevenWonders SW = new SevenWonders();
        SevenWonders GWOC = new GreatWallOfChina();
        SevenWonders P = new Petra();
        SevenWonders MP = new MachuPicchu();
        SevenWonders CTR = new ChristTheRedeemer();
        SevenWonders CI = new ChichenItza();
        SevenWonders C = new Colosseum();
        SevenWonders TP = new TajMahal();

        SW.location();
        SW.famousfor();
        GWOC.location();
        GWOC.famousfor();
        P.location();
        P.famousfor();
        MP.location();
        MP.famousfor();
        CTR.location();
        CTR.famousfor();
        CI.location();
        CI.famousfor();
        C.location();
        C.famousfor();
        TP.location();
        TP.famousfor();

    }
}