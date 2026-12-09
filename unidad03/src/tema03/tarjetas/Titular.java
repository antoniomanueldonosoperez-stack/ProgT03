package tema03.tarjetas;

public class Titular {

	private String dni;
	private String nombreCompleto;
	private Integer puntosFidelidad = 0;
	private boolean bloqueado = false;

	public Titular() {

	}

	public Titular(String dni, String nombreCompleto, Integer puntosFidelidad, boolean bloqueado) {

		setDni(dni);
		setNombreCompleto(nombreCompleto);
	}

	private boolean validarDni(String dni) {

		if (dni == null) {
			return false;
		}
		if (dni.length() != 9) {
			return false;
		}
		for (int i = 0; i < 8; i++) {
			if (!Character.isDigit(dni.charAt(i))) {
				return false;
			}
		}

		int numero = Integer.parseInt(dni.substring(0, 8));
		int resto = numero % 23;

		char letra = switch (resto) {
		case 0 -> 'T';
		case 1 -> 'R';
		case 2 -> 'W';
		case 3 -> 'A';
		case 4 -> 'G';
		case 5 -> 'M';
		case 6 -> 'Y';
		case 7 -> 'F';
		case 8 -> 'P';
		case 9 -> 'D';
		case 10 -> 'X';
		case 11 -> 'B';
		case 12 -> 'N';
		case 13 -> 'J';
		case 14 -> 'Z';
		case 15 -> 'S';
		case 16 -> 'Q';
		case 17 -> 'V';
		case 18 -> 'H';
		case 19 -> 'L';
		case 20 -> 'C';
		case 21 -> 'K';
		case 22 -> 'E';
		default -> '?';
		};

		return letra == dni.charAt(8);
	}

	public void sumarPuntos(Integer puntos) {
		if (puntos != null && puntos > 0 && !bloqueado) {
			puntosFidelidad += puntos;
		}

	}

	public void canjearPuntos(Integer puntos) {
		if (puntos == null || puntos <= 0) {
			throw new IllegalArgumentException("Los puntos a canjear deben ser mayores que 0");
		}
		if (puntos > puntosFidelidad) {
			throw new IllegalArgumentException("Puntos insuficientes");
		}
		puntosFidelidad -= puntos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		if (!validarDni(dni)) {
			throw new IllegalArgumentException("DNI no válido");
		}
		this.dni = dni;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		if (nombreCompleto == null || nombreCompleto.length() < 5 || !nombreCompleto.contains(" ")) {
			throw new IllegalArgumentException("El nombre debe tener al menos 5 caracteres y contener un espacio");
		}
		this.nombreCompleto = nombreCompleto;
	}

	public Integer getPuntosFidelidad() {
		return puntosFidelidad;
	}

	public void setPuntosFidelidad(Integer puntosFidelidad) {
		this.puntosFidelidad = puntosFidelidad;
	}

	public boolean getBloqueado() {
		return bloqueado;
	}

	public void setBloqueado(boolean bloqueado) {
		this.bloqueado = bloqueado;
	}

	@Override
	public String toString() {
		return "Titular [dni=" + dni + ", nombreCompleto=" + nombreCompleto + ", puntosFidelidad=" + puntosFidelidad
				+ ", bloqueado=" + bloqueado + "]";
	}

}
