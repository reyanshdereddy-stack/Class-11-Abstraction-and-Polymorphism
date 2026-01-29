abstract class Object {
    abstract void showshape();
    public void shape(){
        System.out.println("I'm from abstract class.");
    };
}
class Sphere extends Object {
    void showshape(){
        System.out.println("Object type is sphere.");
    };
}
class Cuboid extends Object {
    void showshape(){
        System.out.println("Object type is cube");
    }
}
class Prism extends Object {
    void showshape(){
        System.out.println("Object type is prism.");
    }
}
class Activity2 {
    public static void main(String[] args) {
        Object s = new Sphere();
        Object c = new Cuboid();
        Object p = new Prism();
        s.showshape();
        c.showshape();
        p.showshape();
    }
}