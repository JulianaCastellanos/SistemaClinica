public class Pacientevip extends Paciente{

    private int aniosFidelidad;

    public Pacientevip() {
    }

    public Pacientevip(String nombre, int documento, double costoConsulta, int aniosFidelidad) {
        super(nombre, documento, costoConsulta);
        this.aniosFidelidad = aniosFidelidad;
    }

    public int getAniosFidelidad() {
        return aniosFidelidad;
    }

    public void setAniosFidelidad(int aniosFidelidad) {
        this.aniosFidelidad = aniosFidelidad;
    }

    @Override
    public String toString() {
        return "Pacientevip{" +
                "aniosFidelidad=" + aniosFidelidad +
                '}';
    }

    //metodos

    public double calcularCostoFinal(){
        double costoFinal = 0;

        if (aniosFidelidad < 5){
            costoFinal = aplicarDescuento(20);
        } else if (aniosFidelidad >= 5 && aniosFidelidad < 10) {
            costoFinal = aplicarDescuento(30);
        } else if (aniosFidelidad >=10) {
            costoFinal = aplicarDescuento(40);
        }

        boolean costoso = esConsultaCostosa();
        if (costoso==true){
            costoFinal = 300000;
        }

        return costoFinal;
    }
}
