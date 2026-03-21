public class PacienteParticular extends Paciente{

    public PacienteParticular() {
    }

    public PacienteParticular(String nombre, int documento, double costoConsulta) {
        super(nombre, documento, costoConsulta);
    }

    // metodos

    public double calcularCostoFinal(){
        double costoFinal=0;

        if (costoConsulta < 50000){
            costoFinal = aplicarRecargo(5);
        } else if (costoConsulta >= 50000 && costoConsulta < 200000) {
            costoFinal = aplicarDescuento(10);
        } else if (costoConsulta >=200000 && costoConsulta < 400000) {
            costoFinal = aplicarDescuento(15);
        } else {
            costoFinal = costoConsulta;
        }
        return costoFinal;
    }


}
