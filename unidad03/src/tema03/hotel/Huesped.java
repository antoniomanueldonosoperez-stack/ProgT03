package tema03.hotel;

public class Huesped {

	private String codigoCliente;
	private String nombreCompleto;
	private String email;
	private String categoria;

	public Huesped() {

	}

	public Huesped(String codigoCliente, String nombreCompleto, String email, String categoria) {
		setCodigoCliente(codigoCliente);
		setNombreCompleto(nombreCompleto);
		setEmail(email);
		setCategoria(categoria);
	}

	public String getCodigoCliente() {
		return codigoCliente;
	}

	public void setCodigoCliente(String codigoCliente) {
		if (codigoCliente == null) {
			throw new IllegalArgumentException("El código de cliente no puede ser null");
		}

		String codigo = codigoCliente.trim().toUpperCase();

		if (codigo.length() != 8 || !codigo.startsWith("CLI-")
				|| !(codigo.endsWith("ES") || codigo.endsWith("PT"))) {
			throw new IllegalArgumentException("Código de cliente no válido (ejemplo: CLI-01ES)");
		}

		this.codigoCliente = codigo;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		if (nombreCompleto == null || nombreCompleto.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede ser null ni estar en blanco");
		}

		String nombre = nombreCompleto.trim();

		if (!nombre.contains(" ")) {
			throw new IllegalArgumentException("Debes indicar nombre y apellido");
		}

		this.nombreCompleto = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (email == null) {
			throw new IllegalArgumentException("El email no puede ser null");
		}

		String correo = email.trim().toLowerCase();

		if (!correo.contains("@") || !(correo.endsWith(".es") || correo.endsWith(".com"))) {
			throw new IllegalArgumentException("El email debe contener @ y terminar en .es o .com");
		}

		this.email = correo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		if (categoria == null) {
			throw new IllegalArgumentException("La categoría no puede ser null");
		}

		String cat = categoria.trim().toUpperCase();

		if (!cat.equals("ESTANDAR") && !cat.equals("GOLD") && !cat.equals("PLATINUM")) {
			throw new IllegalArgumentException("La categoría debe ser ESTANDAR, GOLD o PLATINUM");
		}

		this.categoria = cat;
	}
}