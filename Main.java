package edu.ups.buscaminas;

import edu.ups.buscaminas.controller.ControladorJuego;
import edu.ups.buscaminas.persistence.PartidaRepositorio;
import edu.ups.buscaminas.persistence.PartidaRepositorioArchivo;
import edu.ups.buscaminas.view.VistaConsola;
import edu.ups.buscaminas.view.VistaJuego;

public class Main {
    public static void main(String[] args) {

        // Vista
        VistaJuego vista = new VistaConsola();

        // Repositorio
        PartidaRepositorio repo = new PartidaRepositorioArchivo("partidas");

        // Controlador
        ControladorJuego controlador = new ControladorJuego(vista, repo);

        controlador.iniciar();
    }
}



