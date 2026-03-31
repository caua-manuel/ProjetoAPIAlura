import com.google.gson.annotations.SerializedName;

public class Titulo {
    @SerializedName("Title")
    private String titulo;
    @SerializedName("Year")
    private int anoLancamento;
    @SerializedName("Actors")
    private String atores;

    public Titulo() {

    }

    public Titulo(String titulo, String atores, int anoLancamento) {
        this.titulo = titulo;
        this.atores = atores;
        this.anoLancamento = anoLancamento;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }



    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAtores() {
        return atores;
    }
    public void setAtores(String atores) {
        this.atores = atores;
    }

    @Override
    public String toString() {
        return "{Titulo = " + titulo + ", ano de lançamento = " + anoLancamento + ",  Atores=" + atores + '}';
    }


}
