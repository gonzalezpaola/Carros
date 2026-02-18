public class Carros {
    private String marca;
    private String velocidad;
     private String tiempo;
    private boolean estandar;

    public void setMarca(String marca){
        this.marca = marca;
    }

    public void setVelocidad(String velocidad){
        this.velocidad = velocidad;
    }


    public void setTiempo(String tiempo){
        this.tiempo = tiempo;
    }

    public void setEstandar(Boolean estandar){
        this.estandar= estandar;
    }


     public String getMarca(){
        return this.marca;
    }

     public String getVelocidad(){
        return this.velocidad;
    }


     public String getTiempo(){
        return this.tiempo;
    }

     public Boolean getEstandar(){
        return this.estandar;
    }




}
