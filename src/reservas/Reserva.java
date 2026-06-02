package reservas;

public class Reserva {
    String nomeHospede;
    String tipoQuarto;
    int diarias;
    double valorDiaria;

    //Construtor Padrao
    public Reserva(String nomeHospede, String tipoQuarto, int diarias, double valorDiaria){
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        this.diarias = diarias;
        this.valorDiaria = valorDiaria;
    }

    //Sobrecarga para apenas Nome e Tipo
    public Reserva(String nomeHospede, String tipoQuarto){
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        this.diarias = 1;
        this.valorDiaria = 500.00;
    }

    //Getters e Setters
    public String getNomeHospede() {
        return nomeHospede;
    }
    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }
    public String getTipoQuarto() {
        return tipoQuarto;
    }
    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }
    public int getDiarias() {
        return diarias;
    }
    public void setDiarias(int diarias) {
        this.diarias = diarias;
    }
    public double getValorDiaria() {
        return valorDiaria;
    }
    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    //Metodo para calcular valor total da reserva
    public double calcularTotalDiaria(){
        return this.diarias * this.valorDiaria;
    }

    //Metodo toString para retorno resumido da reserva
    @Override
    public String toString() {
        return "Reserva\n{\nNome Hospede: " + this.nomeHospede +
                "\nTipo Quarto: " + this.tipoQuarto +
                "\nDiarias: " + this.diarias +
                "\nValor da Diaria: " + this.valorDiaria +
                "\nValor total: " + this.calcularTotalDiaria() + "\n}";
    }
}
