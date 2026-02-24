public class mascota {
    //atributos
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private boolean vacunado;

    //constructor vacio


    public mascota() {
    }

    //constructor con parametros


    public mascota(String nombre, String especie, int edad, double peso, boolean vacunado) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.vacunado = false;
    }

    //get set


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public boolean isVacunado() {
        return vacunado;
    }

    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }

    //to string


    @Override
    public String toString() {
        return "mascota{" +
                "nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", vacunado=" + vacunado +
                '}';
    }

    public boolean vacunar ( ) {
        return true;

    }
    public void alimentar (double alimento){
        this.peso= this.peso+alimento;
    }
    public void cumple(){
        this.edad = this.edad+1;
    }


}
