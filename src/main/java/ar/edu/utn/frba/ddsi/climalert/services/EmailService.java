package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.WeatherDTO;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final String[] DESTINATARIOS = {
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com"
    };

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarAlerta(WeatherDTO clima) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(DESTINATARIOS);
        mensaje.setSubject("⚠️ Alerta climática: condiciones críticas detectadas");
        mensaje.setText(construirCuerpo(clima));
        mailSender.send(mensaje);
    }

    private String construirCuerpo(WeatherDTO clima) {
        return """
                Se han detectado condiciones climáticas críticas.

                Detalle del clima actual:
                  Ubicación:          %s
                  Temperatura:        %.1f °C
                  Humedad:            %.0f%%
                  Condición:          %s
                  Velocidad del viento: %.1f km/h

                Por favor, tome las medidas necesarias.
                """.formatted(
                clima.ubicacion(),
                clima.temperaturaCelcius(),
                clima.humedad(),
                clima.condicion(),
                clima.velocidadViento()
        );
    }
}
