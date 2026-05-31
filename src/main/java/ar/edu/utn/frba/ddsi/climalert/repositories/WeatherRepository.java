package ar.edu.utn.frba.ddsi.climalert.repositories;

import ar.edu.utn.frba.ddsi.climalert.models.WeatherDTO;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class WeatherRepository {

    private WeatherDTO ultimoClima;

    public void guardar(WeatherDTO clima) {
        this.ultimoClima = clima;
    }

    public Optional<WeatherDTO> obtenerUltimo() {
        return Optional.ofNullable(ultimoClima);
    }
}
