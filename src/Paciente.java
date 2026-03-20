public class Paciente {

    protected String nombre;
    protected int documento;
    protected double costoConsulta;

    public Paciente() {
    }

    public Paciente(String nombre, int documento, double costoConsulta) {
        this.nombre = nombre;
        this.documento = documento;
        this.costoConsulta = costoConsulta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDocumento() {
        return documento;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }

    public double getCostoConsulta() {
        return costoConsulta;
    }

    public void setCostoConsulta(double costoConsulta) {
        this.costoConsulta = costoConsulta;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", documento=" + documento +
                ", costoConsulta=" + costoConsulta +
                '}';
    }

    //Metodos

    public double calcularCostoFinal(){
        return costoConsulta;
    }

    public double aplicarDescuento(double porcentaje){
        double calcularDescuento = costoConsulta*(porcentaje/100);
        costoConsulta -= calcularDescuento;
        return costoConsulta;
    }

    public double aplicarRecargo(double porcentaje){
        double calcularRecargo = costoConsulta*(porcentaje/100);
        costoConsulta += calcularRecargo;
        return costoConsulta;
    }

    public boolean esConsultaCostosa(){
        return costoConsulta > 300000;
    }

    public String mostrarDatos(){
        return "\nnombre: " + nombre +
                "\nNúmero de documento: " + documento +
                "\nCosto de la consulta: " + costoConsulta;
    }

}
