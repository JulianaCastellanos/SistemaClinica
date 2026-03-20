public class PacienteEps extends Paciente{

    private String nombreEps;

    public PacienteEps() {
    }

    public PacienteEps(String nombre, int documento, double costoConsulta, String nombreEps) {
        super(nombre, documento, costoConsulta);
        this.nombreEps = nombreEps;
    }

    public String getNombreEps() {
        return nombreEps;
    }

    public void setNombreEps(String nombreEps) {
        this.nombreEps = nombreEps;
    }

    @Override
    public String toString() {
        return "PacienteEps{" +
                "nombreEps='" + nombreEps + '\'' +
                '}';
    }

    public double calcularCostoFinal(){
        double costoFinal=0;

        if (costoConsulta < 80000){
            costoFinal = costoConsulta*(20/100);
        } else if (costoConsulta >= 80000 && costoConsulta < 300000) {
            costoFinal = costoConsulta*(25/100);
        } else {
            costoFinal = costoConsulta*(30/100);
        }

        boolean costosa = esConsultaCostosa();
        if (costosa == true){
            costoConsulta = aplicarDescuento(5);
        }
        return costoFinal;
    }

}
