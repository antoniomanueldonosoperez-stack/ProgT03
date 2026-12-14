package tema03.hotel;

import java.time.LocalDate;

import java.time.LocalDateTime;

public class ReservaHotel {

	public static final Double PRECIO_BASE = 80.0;

	public static final Double TASA_TURISTICA = 2.50;

	private String localizador;

	private Huesped huesped;

	private LocalDate fechaEntrada;

	private Integer noches;

	public ReservaHotel() {

	}

	public ReservaHotel(String localizador, Huesped huesped, LocalDate fechaEntrada, Integer noches) {

		setLocalizador(localizador);

		setHuesped(huesped);

		setFechaEntrada(fechaEntrada);

		setNoches(noches);

	}

	public String getLocalizador() {

		return localizador;

	}

	public void setLocalizador(String localizador) {

		if (localizador == null || localizador.isEmpty()) {

			throw new IllegalArgumentException("El localizador no puede ser null");

		}

		if (localizador.toUpperCase().length() != 8) {

			throw new IllegalArgumentException("Debe tener 8 caracteres");

		}

		Integer numero = 0;

		try {

			numero = Integer.valueOf(localizador.substring(4, 8));

		} catch (NumberFormatException ex) {

			throw new IllegalArgumentException(

					"los 4 últimos caracteres deben corresponder a un número entero igual o superior a 2025");

		}

		if (!localizador.startsWith("RES-") || numero < 2026) {

			throw new IllegalArgumentException("Debe empezar por RES- y acabar en año superior que 2025");

		}

		this.localizador = localizador;

	}

	public Huesped getHuesped() {

		return huesped;

	}

	public void setHuesped(Huesped huesped) {

		if (huesped == null) {

			throw new IllegalArgumentException("El huesped no puede ser null");

		}

		this.huesped = huesped;

	}

	public LocalDate getFechaEntrada() {

		return fechaEntrada;

	}

	public void setFechaEntrada(LocalDate fechaEntrada) {

		if (fechaEntrada == null || fechaEntrada.isBefore(LocalDate.now())) {

			throw new IllegalArgumentException("no puede ser null ni anterior a la fecha actual ");

		}

		this.fechaEntrada = fechaEntrada;

	}

	public Integer getNoches() {

		return noches;

	}

	public void setNoches(Integer noches) {

		if (noches < 1 || noches > 30) {

			throw new IllegalArgumentException("debe estar entre 1 y 30 noches");

		}

		this.noches = noches;

	}

	public LocalDate getFechaSalida() {

		return this.fechaEntrada.plusDays(this.noches);

	}

	public Double calcularImporteTotal() {

		Double importe = this.noches * (PRECIO_BASE + TASA_TURISTICA);

		String categoria = this.huesped.getCategoria();

		if ("GOLD".equals(categoria)) {

			importe = importe - importe * 0.10;

		} else if ("PLATINUM".equals(categoria)) {

			importe = importe - importe * 0.20;

		}

		if (this.huesped.getCodigoCliente().endsWith("PT") && importe > 50.0) {

			importe = importe - 5.0;

		}

		return importe;

	}

}