public class Vehiculo{
    String marca;
    String modelo;

    public Vehiculo(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarInfo(){
        System.out.println("La marca del vehiculo es:" + marca);
        System.out.println("El modelo del vehiculo es:" + modelo);
    }

}

 