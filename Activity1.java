class HillStations {
    void location(){
        System.out.println("Location is ");
    }
    void famousfor(){
        System.out.println("Location is famous for ");
    }
}
class NewYorkCity extends HillStations {
    void location(){
        System.out.println("New York");
    }
    void famousfor(){
        System.out.println("Empire State Building and city views");
    }
}
class Miami extends HillStations {
    void location(){
        System.out.println("Florida");
    }
    void famousfor(){
        System.out.println("Beaches and nice weather");
    }

}
class Chicago extends HillStations {
    void location(){
        System.out.println("Ohio");
    }
    void famousfor(){
        System.out.println("Pizza");
    }
}
class Activity1 {
    public static void main(String[] args) {
        HillStations A = new HillStations();
        HillStations NYC = new NewYorkCity();
        HillStations M = new Miami();
        HillStations C = new Chicago();

        A.location();
        A.famousfor();
        NYC.location();
        NYC.famousfor();
        M.location();
        M.famousfor();
        C.location();
        C.famousfor();

    }
}