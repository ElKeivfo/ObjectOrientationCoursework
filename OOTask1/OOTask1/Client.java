public class Client {
  public static void main(String[] args) {
    Chinchilla c = new Chinchilla();
    c.setName("Killa Chinchilla");
    System.out.print("The " + c.classOfAnimal() + "'s name is " + c.getName());


    ZebraFinch z = new ZebraFinch();
    z.setName("Cheep and Cheerful");
    System.out.print("The " + z.classOfAnimal() + "'s name is " + z.getName());


    Rabbit r = new Rabbit();
    r.setName("Bugs Bunny");
    System.out.print("The " + r.classOfAnimal() + "'s name is " + r.getName());
    i

    Canary ca = new Canary();
    ca.setName("Cheep and Tuneful");
    System.out.print("The " + ca.classOfAnimal() + "'s name is " + ca.getName());
    
  }

}
