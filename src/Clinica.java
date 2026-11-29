/*
 * Archivo Clinica.java
 * Práctica 2. Gestión de una clínica veterinaria
 */

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 * Gestiona los veterinarios, las mascotas, las citas pendientes y el historial
 * clínico de una clínica veterinaria.
 */
public class Clinica {

    public static final LocalTime APERTURA = LocalTime.of(9, 0);
    public static final LocalTime CIERRE = LocalTime.of(20, 0);

    private String nombre;
    private ArrayList<Veterinario> veterinarios;
    private ArrayList<Mascota> mascotas;
    private ArrayList<CitaVeterinaria> historial;

    /**
     * Crea una clínica sin veterinarios, mascotas ni historial.
     *
     * @param nombre Nombre de la clínica.
     * @throws ArgumentoException Si el nombre es nulo o vacío.
     */
    public Clinica(String nombre) throws ArgumentoException {
        if (nombre == null || nombre.isBlank()) {
            throw new ArgumentoException(
                    "El nombre de la clínica no puede ser nulo ni vacío.");
        }

        this.nombre = nombre;
        this.veterinarios = new ArrayList<>();
        this.mascotas = new ArrayList<>();
        this.historial = new ArrayList<>();
    }

    /**
     * Devuelve el nombre de la clínica.
     *
     * @return Nombre de la clínica.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Indica si la clínica abre en la fecha indicada (de lunes a sábado).
     *
     * @param fecha Fecha consultada.
     * @return false si es domingo, true de lunes a sábado.
     * @throws ArgumentoException Si la fecha es nula.
     */
    public static boolean abre(LocalDate fecha) throws ArgumentoException {
        if (fecha == null) {
            throw new ArgumentoException("La fecha no puede ser nula.");
        }
        int dia = Integer.parseInt(String.format("%1$td", fecha));
        int mes = Integer.parseInt(String.format("%1$tm", fecha));
        int anno = Integer.parseInt(String.format("%1$tY", fecha));

        int dias = 0;
        for (int a = 1; a < anno; a++) {
            if ((a % 4 == 0 && a % 100 != 0) || (a % 400 == 0)) {
                dias += 366;
            } else {
                dias += 365;
            }
        }
        for (int m = 1; m < mes; m++) {
            dias += diasDelMes(m, anno);
        }
        dias += dia - 1;
        return dias % 7 != 6;
    }

    private static int diasDelMes(int mes, int anno) {
        if (mes == 2) {
            if ((anno % 4 == 0 && anno % 100 != 0) || (anno % 400 == 0)) {
                return 29;
            }
            return 28;
        }
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            return 30;
        }
        return 31;
    }

    /**
     * Registra un nuevo veterinario en la clínica.
     *
     * @param v Veterinario que se añade.
     * @throws ArgumentoException Si el veterinario es nulo.
     * @throws ClinicaException Si su código ya existe.
     */
    public void addVeterinario(Veterinario v)
            throws ArgumentoException, ClinicaException {
        if (v == null) {
            throw new ArgumentoException("El veterinario no puede ser nulo.");
        }
        if (buscarVeterinario(v.getCodigo()) != null) {
            throw new ClinicaException(
                    "Ya existe un veterinario con el código "
                            + v.getCodigo() + ".");
        }
        veterinarios.add(v);
    }

    /**
     * Da de alta una nueva mascota en la clínica.
     *
     * @param m Mascota que se añade.
     * @throws ArgumentoException Si la mascota es nula.
     * @throws ClinicaException Si su identificador ya existe.
     */
    public void addMascota(Mascota m)
            throws ArgumentoException, ClinicaException {
        if (m == null) {
            throw new ArgumentoException("La mascota no puede ser nula.");
        }
        if (buscarMascota(m.getId()) != null) {
            throw new ClinicaException(
                    "Ya existe una mascota con el identificador "
                            + m.getId() + ".");
        }
        mascotas.add(m);
    }

    /**
     * Añade directamente al historial una cita ya terminada, sin comprobar nada.
     * Se emplea en la carga de datos y en escenarios de prueba.
     *
     * @param c Cita terminada que se incorpora al historial.
     * @throws ArgumentoException Si la cita es nula.
     */
    public void addHistorial(CitaVeterinaria c) throws ArgumentoException {
        if (c == null) {
            throw new ArgumentoException("La cita no puede ser nula.");
        }
        historial.add(c);
    }

    /**
     * Busca un veterinario por su código sin distinguir mayúsculas.
     *
     * @param codigo Código buscado.
     * @return Veterinario encontrado, o null si no existe.
     * @throws ArgumentoException Si el código es nulo o vacío.
     */
    public Veterinario buscarVeterinario(String codigo)
            throws ArgumentoException {
        if (codigo == null || codigo.isBlank()) {
            throw new ArgumentoException(
                    "El código del veterinario no puede ser nulo ni vacío.");
        }
        for (Veterinario v : veterinarios) {
            if (v.getCodigo().equalsIgnoreCase(codigo)) {
                return v;
            }
        }
        return null;
    }

    /**
     * Busca una mascota por su identificador sin distinguir mayúsculas.
     *
     * @param id Identificador buscado.
     * @return Mascota encontrada, o null si no existe.
     * @throws ArgumentoException Si el identificador es nulo o vacío.
     */
    public Mascota buscarMascota(String id) throws ArgumentoException {
        if (id == null || id.isBlank()) {
            throw new ArgumentoException(
                    "El identificador de la mascota no puede ser nulo ni vacío.");
        }
        for (Mascota m : mascotas) {
            if (m.getId().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Devuelve una copia de la lista de veterinarios.
     *
     * @return Copia de los veterinarios registrados.
     */
    public ArrayList<Veterinario> getVeterinarios() {
        ArrayList<Veterinario> copia = new ArrayList<>();
        for (Veterinario v : veterinarios) {
            copia.add(v);
        }
        return copia;
    }

    /**
     * Devuelve una copia de la lista de mascotas.
     *
     * @return Copia de las mascotas registradas.
     */
    public ArrayList<Mascota> getMascotas() {
        ArrayList<Mascota> copia = new ArrayList<>();
        for (Mascota m : mascotas) {
            copia.add(m);
        }
        return copia;
    }

    /**
     * Devuelve una copia del historial de citas terminadas.
     *
     * @return Copia del historial.
     */
    public ArrayList<CitaVeterinaria> getHistorial() {
        ArrayList<CitaVeterinaria> copia = new ArrayList<>();
        for (CitaVeterinaria c : historial) {
            copia.add(c);
        }
        return copia;
    }

    /**
     * Programa una cita veterinaria verificando pertenencia a la clínica,
     * normas de programación y disponibilidad en la agenda del veterinario.
     * Si algo falla, lanza ClinicaException (o ArgumentoException si un argumento
     * es nulo) y la clínica no cambia.
     *
     * @param cita Cita que se desea programar.
     * @param ahora Fecha y hora actuales.
     * @throws ArgumentoException Si cita o ahora son nulos.
     * @throws ClinicaException Si incumple alguna norma o no hay disponibilidad.
     */
    public void programar(CitaVeterinaria cita, LocalDateTime ahora)
            throws ArgumentoException, ClinicaException {
        if (cita == null) {
            throw new ArgumentoException("La cita no puede ser nula.");
        }
        if (ahora == null) {
            throw new ArgumentoException(
                    "La fecha y hora actuales no pueden ser nulas.");
        }
        if (cita.getResultado() != null) {
            throw new ClinicaException("La cita ya está terminada.");
        }

        Veterinario vet = buscarVeterinario(cita.getVeterinario().getCodigo());
        if (vet != cita.getVeterinario()) {
            throw new ClinicaException(
                    "El veterinario no pertenece a la clínica.");
        }
        Mascota mascota = buscarMascota(cita.getMascota().getId());
        if (mascota != cita.getMascota()) {
            throw new ClinicaException(
                    "La mascota no está dada de alta en la clínica.");
        }

        cita.comprobarNormas(ahora);
        try {
            vet.getAgenda().reservar(cita);
        } catch (ArgumentoException e) {
            throw new ClinicaException(e.getMessage());
        }
    }

    /**
     * Cancela una cita pendiente antes de que empiece, pasándola al historial.
     *
     * @param codigoVet Código del veterinario.
     * @param idMascota Identificador de la mascota.
     * @param fecha Fecha de la cita.
     * @param ahora Fecha y hora actuales.
     * @return La cita cancelada.
     * @throws ArgumentoException Si algún argumento es nulo o vacío.
     * @throws ClinicaException Si no existe la cita o ya ha empezado.
     */
    public CitaVeterinaria cancelar(String codigoVet, String idMascota,
                                    LocalDate fecha, LocalDateTime ahora)
            throws ArgumentoException, ClinicaException {
        CitaVeterinaria cv = obtenerCitaPendiente(
                codigoVet, idMascota, fecha, ahora);

        if (!ahoraEsAnteriorACita(ahora, cv)) {
            throw new ClinicaException(
                    "No se puede cancelar una cita que ya ha empezado.");
        }

        cv.terminar(Resultado.CANCELADA, "");
        cv.getVeterinario().getAgenda().cancelar(idMascota, fecha);
        historial.add(cv);
        return cv;
    }

    /**
     * Marca una cita como atendida una vez iniciada, guarda sus notas y la pasa
     * al historial.
     *
     * @param codigoVet Código del veterinario.
     * @param idMascota Identificador de la mascota.
     * @param fecha Fecha de la cita.
     * @param notas Notas clínicas (pueden estar vacías).
     * @param ahora Fecha y hora actuales.
     * @return La cita atendida.
     * @throws ArgumentoException Si algún argumento es nulo o vacío.
     * @throws ClinicaException Si no existe la cita o aún no ha empezado.
     */
    public CitaVeterinaria atender(String codigoVet, String idMascota,
                                   LocalDate fecha, String notas,
                                   LocalDateTime ahora)
            throws ArgumentoException, ClinicaException {
        if (notas == null) {
            throw new ArgumentoException("Las notas no pueden ser nulas.");
        }
        CitaVeterinaria cv = obtenerCitaPendiente(
                codigoVet, idMascota, fecha, ahora);

        if (ahoraEsAnteriorACita(ahora, cv)) {
            throw new ClinicaException(
                    "Solo se puede atender una cita que ya ha empezado.");
        }

        cv.terminar(Resultado.ATENDIDA, notas);
        cv.getVeterinario().getAgenda().cancelar(idMascota, fecha);
        historial.add(cv);
        return cv;
    }

    /**
     * Marca una cita como no presentada una vez llegada su hora de inicio.
     *
     * @param codigoVet Código del veterinario.
     * @param idMascota Identificador de la mascota.
     * @param fecha Fecha de la cita.
     * @param ahora Fecha y hora actuales.
     * @return La cita marcada como no presentada.
     * @throws ArgumentoException Si algún argumento es nulo o vacío.
     * @throws ClinicaException Si no existe la cita o aún no ha empezado.
     */
    public CitaVeterinaria noPresentado(String codigoVet, String idMascota,
                                        LocalDate fecha, LocalDateTime ahora)
            throws ArgumentoException, ClinicaException {
        CitaVeterinaria cv = obtenerCitaPendiente(
                codigoVet, idMascota, fecha, ahora);

        if (ahoraEsAnteriorACita(ahora, cv)) {
            throw new ClinicaException(
                    "Solo se puede marcar no presentada cuando la cita ya ha empezado.");
        }

        cv.terminar(Resultado.NO_PRESENTADO, "");
        cv.getVeterinario().getAgenda().cancelar(idMascota, fecha);
        historial.add(cv);
        return cv;
    }

    private CitaVeterinaria obtenerCitaPendiente(String codigoVet,
                                                 String idMascota,
                                                 LocalDate fecha,
                                                 LocalDateTime ahora)
            throws ArgumentoException, ClinicaException {
        if (codigoVet == null || codigoVet.isBlank()) {
            throw new ArgumentoException(
                    "El código del veterinario no puede ser nulo ni vacío.");
        }
        if (idMascota == null || idMascota.isBlank()) {
            throw new ArgumentoException(
                    "El identificador de la mascota no puede ser nulo ni vacío.");
        }
        if (fecha == null) {
            throw new ArgumentoException("La fecha no puede ser nula.");
        }
        if (ahora == null) {
            throw new ArgumentoException(
                    "La fecha y hora actuales no pueden ser nulas.");
        }

        Veterinario vet = buscarVeterinario(codigoVet);
        if (vet == null) {
            throw new ClinicaException(
                    "No existe un veterinario con código " + codigoVet + ".");
        }
        if (!vet.getAgenda().tieneCita(idMascota, fecha)) {
            throw new ClinicaException(
                    "No existe esa cita pendiente para el veterinario y mascota indicados.");
        }
        Cita c = vet.getAgenda().getCitaDe(idMascota, fecha);
        if (!(c instanceof CitaVeterinaria)) {
            throw new ClinicaException("La cita encontrada no es veterinaria.");
        }
        return (CitaVeterinaria) c;
    }

    /**
     * Busca el veterinario capacitado que ofrece el hueco más temprano en una fecha.
     *
     * @param e Especialidad exigida.
     * @param fecha Fecha deseada.
     * @param duracion Duración requerida en minutos.
     * @return Veterinario con el hueco más temprano, o null si es domingo o no hay hueco.
     * @throws ArgumentoException Si algún argumento es nulo o la duración no es positiva.
     */
    public Veterinario veterinarioConPrimerHueco(Especialidad e,
                                                 LocalDate fecha, int duracion)
            throws ArgumentoException {
        if (e == null) {
            throw new ArgumentoException("La especialidad no puede ser nula.");
        }
        if (fecha == null) {
            throw new ArgumentoException("La fecha no puede ser nula.");
        }
        if (duracion <= 0) {
            throw new ArgumentoException("La duración debe ser positiva.");
        }
        if (!abre(fecha)) {
            return null;
        }

        Veterinario elegido = null;
        int mejorMinuto = -1;
        for (Veterinario v : veterinarios) {
            if (v.puedeAtender(e) && v.getAgenda().hayHueco(fecha, duracion)) {
                LocalTime hora = v.getAgenda().primerHueco(fecha, duracion);
                int minHora = minutosHora(hora);
                if (elegido == null || minHora < mejorMinuto) {
                    mejorMinuto = minHora;
                    elegido = v;
                }
            }
        }
        return elegido;
    }

    /**
     * Devuelve todas las citas pendientes de todos los veterinarios entre dos fechas.
     *
     * @param desde Fecha inicial (incluida).
     * @param hasta Fecha final (incluida).
     * @return Lista nueva ordenada con las citas pendientes del periodo.
     * @throws ArgumentoException Si las fechas son nulas o desde es posterior a hasta.
     */
    public ArrayList<CitaVeterinaria> citasEntre(LocalDate desde, LocalDate hasta)
            throws ArgumentoException {
        if (desde == null || hasta == null) {
            throw new ArgumentoException("Las fechas no pueden ser nulas.");
        }
        if (numeroFecha(desde) > numeroFecha(hasta)) {
            throw new ArgumentoException(
                    "La fecha inicial no puede ser posterior a la final.");
        }

        ArrayList<CitaVeterinaria> resultado = new ArrayList<>();
        for (Veterinario v : veterinarios) {
            ArrayList<Cita> deVet = v.getAgenda().getCitasEntre(desde, hasta);
            for (Cita c : deVet) {
                if (c instanceof CitaVeterinaria) {
                    insertarOrdenada(resultado, (CitaVeterinaria) c);
                }
            }
        }
        return resultado;
    }

    /**
     * Devuelve todas las citas pendientes de una mascota en la clínica.
     *
     * @param idMascota Identificador de la mascota.
     * @return Lista nueva ordenada con sus citas pendientes.
     * @throws ArgumentoException Si el identificador es nulo o vacío.
     */
    public ArrayList<CitaVeterinaria> citasDe(String idMascota)
            throws ArgumentoException {
        if (idMascota == null || idMascota.isBlank()) {
            throw new ArgumentoException(
                    "El identificador de la mascota no puede ser nulo ni vacío.");
        }

        ArrayList<CitaVeterinaria> resultado = new ArrayList<>();
        for (Veterinario v : veterinarios) {
            Agenda ag = v.getAgenda();
            for (int i = 0; i < ag.getNumCitas(); i++) {
                Cita c = ag.getCitaEn(i);
                if (c.getCliente().equalsIgnoreCase(idMascota)
                        && c instanceof CitaVeterinaria) {
                    insertarOrdenada(resultado, (CitaVeterinaria) c);
                }
            }
        }
        return resultado;
    }

    /**
     * Devuelve las citas del historial cuya fecha está en el periodo indicado,
     * ambas fechas incluidas.
     *
     * @param desde Fecha inicial.
     * @param hasta Fecha final.
     * @return Lista nueva con las citas del historial en ese periodo.
     * @throws ArgumentoException Si alguna fecha es nula o desde es posterior a hasta.
     */
    public ArrayList<CitaVeterinaria> historialEntre(LocalDate desde,
                                                     LocalDate hasta)
            throws ArgumentoException {
        if (desde == null || hasta == null) {
            throw new ArgumentoException("Las fechas no pueden ser nulas.");
        }
        int numDesde = numeroFecha(desde);
        int numHasta = numeroFecha(hasta);
        if (numDesde > numHasta) {
            throw new ArgumentoException(
                    "La fecha inicial no puede ser posterior a la final.");
        }

        ArrayList<CitaVeterinaria> resultado = new ArrayList<>();
        for (CitaVeterinaria c : historial) {
            int numCita = numeroFecha(c.getFecha());
            if (numCita >= numDesde && numCita <= numHasta) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    /**
     * Da formato en euros a una cantidad expresada en céntimos (1250 -> "12,50 €").
     *
     * @param centimos Importe en céntimos.
     * @return Cadena formateada en euros.
     */
    public static String euros(int centimos) {
        if (centimos < 0) {
            int positivo = -centimos;
            return String.format("-%d,%02d €", positivo / 100, positivo % 100);
        }
        return String.format("%d,%02d €", centimos / 100, centimos % 100);
    }

    private int numeroFecha(LocalDate fecha) {
        int dia = Integer.parseInt(String.format("%1$td", fecha));
        int mes = Integer.parseInt(String.format("%1$tm", fecha));
        int anno = Integer.parseInt(String.format("%1$tY", fecha));
        return anno * 10000 + mes * 100 + dia;
    }

    private int minutosHora(LocalTime hora) {
        String texto = hora.toString();
        int h = Integer.parseInt(texto.substring(0, 2));
        int m = Integer.parseInt(texto.substring(3, 5));
        return h * 60 + m;
    }

    private boolean ahoraEsAnteriorACita(LocalDateTime ahora,
                                         CitaVeterinaria cita) {
        String textoAhora = ahora.toString();
        int annoA = Integer.parseInt(textoAhora.substring(0, 4));
        int mesA = Integer.parseInt(textoAhora.substring(5, 7));
        int diaA = Integer.parseInt(textoAhora.substring(8, 10));
        int horaA = Integer.parseInt(textoAhora.substring(11, 13));
        int minA = Integer.parseInt(textoAhora.substring(14, 16));

        int fechaAhora = annoA * 10000 + mesA * 100 + diaA;
        int minutosAhora = horaA * 60 + minA;

        int fechaCita = numeroFecha(cita.getFecha());
        int minutosCita = minutosHora(cita.getInicio());

        if (fechaAhora < fechaCita) {
            return true;
        }
        if (fechaAhora > fechaCita) {
            return false;
        }
        return minutosAhora < minutosCita;
    }

    private void insertarOrdenada(ArrayList<CitaVeterinaria> lista,
                                  CitaVeterinaria nueva) {
        int fechaNueva = numeroFecha(nueva.getFecha());
        int inicioNuevo = minutosHora(nueva.getInicio());

        int pos = 0;
        while (pos < lista.size()) {
            CitaVeterinaria actual = lista.get(pos);
            int fechaActual = numeroFecha(actual.getFecha());
            if (fechaActual > fechaNueva) {
                break;
            }
            if (fechaActual == fechaNueva
                    && minutosHora(actual.getInicio()) > inicioNuevo) {
                break;
            }
            pos++;
        }
        lista.add(pos, nueva);
    }
}
