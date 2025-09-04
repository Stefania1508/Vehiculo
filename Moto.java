public class Moto extends Vehiculo {
    Integer cilindrage;

    public Moto (String marca,String modelo,Integer cilindrage){
        super(marca, modelo);
        this.cilindrage = cilindrage;
    }

    public void mostrarInfor(){
        System.out.println("El cilindrage de el veiculo es:" + cilindrage);
    }
}
