public class Telefones_filial {
    private String telefone;
    private String numFilial;

    public Telefones_filial(String telefone, String numFilial) {
        this.telefone = telefone;
        this.numFilial = numFilial;
    }

    // Getters e Setters
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getNumFilial() { return numFilial; }
    public void setNumFilial(String numFilial) { this.numFilial = numFilial; }
}
