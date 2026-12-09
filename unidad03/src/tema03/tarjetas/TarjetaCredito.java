package tema03.tarjetas;

public class TarjetaCredito {

	public static final double INTERES_MENSUAL_APLAZADO = 0.015;

	private String numeroTarjeta;
	private String cvv;
	private RedTarjeta red;
	private Double limiteCredito;
	private Double saldoDispuesto;
	private Titular titular;

	public TarjetaCredito() {

	}

	public TarjetaCredito(String numeroTarjeta, String cvv, String red, Double limiteCredito, Double saldoDispuesto,
			Titular titular) {
		setNumeroTarjeta(numeroTarjeta);
		setCvv(cvv);
		setRed(getRed());
		setLimiteCredito(limiteCredito);
		setTitular(titular);
	}

	public double getCreditoDisponible() {
		return this.limiteCredito - this.saldoDispuesto;
	}

	public Double realizarPago(Double importe, Integer cuotas) {
		if (this.getTitular().getBloqueado()) {
			throw new IllegalArgumentException("Operación denegada: el titular esta bloqueado");
		}

		if (importe == null || importe <= 0.0) {
			throw new IllegalArgumentException("El importe debe ser positivo");
		}

		if (cuotas == null || cuotas < 1 || cuotas > 24) {
			throw new IllegalArgumentException("Las cuotas deben estar entre 1 y 24");
		}

		Double total = importe;
		if (cuotas > 1) {
			for (int i = 1; i <= cuotas; i++) {
				total = total + (total * INTERES_MENSUAL_APLAZADO);
			}
		}

		if (total > this.getCreditoDisponible()) {
			throw new IllegalArgumentException("No tienes credito suficiente");
		}

		this.saldoDispuesto += total;

		int puntos = (int) (importe / 10);

		if (puntos > 0) {
			this.getTitular().sumarPuntos(puntos);
		}
		
		return total;
	}

	public void amortizarDeuda(Double cantidad) {
		if (cantidad == null || cantidad <= 0) {
			throw new IllegalArgumentException("El saldo no puede ser menor que 0.0");
		}
		if (cantidad > this.saldoDispuesto) {
			throw new IllegalArgumentException("No puedes amortizar más deuda del saldo dispuesto");
		}
		this.saldoDispuesto -= cantidad;
	}

	public String getNumeroTarjeta() {
		return numeroTarjeta;
	}

	public void setNumeroTarjeta(String numeroTarjeta) {
		if (numeroTarjeta.length() != 16) {
			throw new IllegalArgumentException("El numero de la tarjeta debe tener 16 números");
		}
		this.numeroTarjeta = numeroTarjeta;
	}

	public String getCvv() {
		return cvv;
	}

	public void setCvv(String cvv) {
		if (cvv.length() != 3) {
			throw new IllegalArgumentException("El cvv debe tener 3 digitos ");
		}
		this.cvv = cvv;
	}

	public RedTarjeta getRed() {
		return red;
	}

	public void setRed(RedTarjeta red) {
		this.red = red;
	}

	public Double getLimiteCredito() {
		return limiteCredito;
	}

	public void setLimiteCredito(Double limiteCredito) {
		if (limiteCredito < 500 || limiteCredito > 10000) {
			throw new IllegalArgumentException("El limite de crédito debe estar entre 500 y 10.000");
		}
		this.limiteCredito = limiteCredito;
	}

	public Double getSaldoDispuesto() {
		return saldoDispuesto;
	}

	public void setSaldoDispuesto(Double saldoDispuesto) {
		this.saldoDispuesto = saldoDispuesto;
	}

	public Titular getTitular() {
		return titular;
	}

	public void setTitular(Titular titular) {
		if (titular == null) {
			throw new IllegalArgumentException("El titular no puede ser nulo");
		}
		this.titular = titular;
	}

}
