import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {

    public static void main(String[] args) {

        LocalDateTime agora = LocalDateTime.now();

        Evento evento = new Evento(
                "Entrega do Exercício",
                agora,
                DiaDaSemana.SEGUNDA
        );

        System.out.println("===== EVENTO ORIGINAL =====");
        evento.exibirEvento();

        LocalDateTime novaData = evento.getDataHora().plusDays(5);

        System.out.println("\n===== DATA + 5 DIAS =====");
        System.out.println(novaData);

        ZonedDateTime saoPaulo =
                novaData.atZone(ZoneId.of("America/Sao_Paulo"));

        ZonedDateTime gmt =
                saoPaulo.withZoneSameInstant(ZoneId.of("GMT"));

        System.out.println("\n===== FUSO DE SÃO PAULO =====");
        System.out.println(saoPaulo);

        System.out.println("\n===== FUSO GMT =====");
        System.out.println(gmt);
    }
}