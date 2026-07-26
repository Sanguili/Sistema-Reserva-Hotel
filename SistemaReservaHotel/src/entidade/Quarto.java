package entidade;

public class Quarto {
	private Integer numero;
	private String tipo_de_quarto;
	private boolean disponivel;
	public Quarto() {
	}
	public Quarto(Integer numero, String tipo_de_quarto) {
		this.numero = numero;
		this.tipo_de_quarto = tipo_de_quarto;
		this.disponivel = true;
	}
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public String getTipo_de_quarto() {
		return tipo_de_quarto;
	}
	public void setTipo_de_quarto(String tipo_de_quarto) {
		this.tipo_de_quarto = tipo_de_quarto;
	}
	public boolean isDisponivel() {
		return disponivel;
	}
	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}
	public void reservar() {
		disponivel=false;
	}
	public void liberar() {
		disponivel=true;
	}
	@Override
	public String toString() {
		return "Quarto [numero=" + numero + ", tipo_de_quarto=" + tipo_de_quarto + ", disponivel=" + disponivel + "]";
	}
	
	

}
