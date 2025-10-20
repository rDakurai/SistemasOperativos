public interface Channel<E> {
    /** Envía un mensaje al canal. */
    void send(E item);
    /** Recibe un mensaje del canal. Puede bloquear o devolver null (según implementación). */
    E receive();
}