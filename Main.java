public class Main{
    public static void main(String[] args){
    Carros Genesis = new Carros();
        Genesis.setMarca("Genesis G70");
        Genesis.setVelocidad("224 KM/H");
        Genesis.setTiempo("2021");
        Genesis.setEstandar(true);

        System.out.println(Genesis.getMarca());
        System.out.println(Genesis.getVelocidad());
        System.out.println(Genesis.getTiempo());
        System.out.println(Genesis.getEstandar());



         System.out.println("----------------------");



         Carros Ferrari = new Carros();
        Ferrari.setMarca("Ferrari 812 ");
        Ferrari.setVelocidad("340 km/h");
        Ferrari.setTiempo("2017-2024");
        Ferrari.setEstandar(false);

        System.out.println(Ferrari.getMarca());
        System.out.println(Ferrari.getVelocidad());
        System.out.println(Ferrari.getTiempo());
        System.out.println(Ferrari.getEstandar());



         System.out.println("----------------------");


         Carros Porsche  = new Carros();
        Porsche.setMarca("Porsche 911 S/T");
        Porsche.setVelocidad("300 km/h");
        Porsche.setTiempo("2024 - 2025");
        Porsche.setEstandar(true);

        System.out.println(Genesis.getMarca());
        System.out.println(Genesis.getVelocidad());
        System.out.println(Genesis.getTiempo());
        System.out.println(Genesis.getEstandar());



         System.out.println("----------------------");

 
        }
} 
