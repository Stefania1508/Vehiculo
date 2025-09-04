public class Carro extends Vehiculo{
    Integer numPuertas;

    public Carro (String marca,String modelo,Integer numPuertas){
        super(marca, modelo);
        this.numPuertas = numPuertas;
    }  

    public void mostrarInfor(){
        System.out.println("El numero de puertas del veiculo es:" + numPuertas);
    }

}
