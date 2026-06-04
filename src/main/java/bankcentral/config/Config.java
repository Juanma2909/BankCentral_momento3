package bankcentral.config;

import bankcentral.repository.ClienteRepository;
import bankcentral.repository.ClienteRepositoryMySQL;
import bankcentral.service.ClienteService;
import bankcentral.service.ClienteServiceImpl;
import bankcentral.service.outputport.ClientePersistencePort;
import bankcentral.userinterface.MenuApp;
import bankcentral.view.ClienteView;

import java.sql.SQLException;

public class Config {

    public static MenuApp createMenuApp() {

        ClientePersistencePort clienteRepository;

        try {
            // ✅ Repositorio MySQL - conecta con XAMPP
            clienteRepository = new ClienteRepositoryMySQL();

        } catch (SQLException e) {
            System.err.println("⚠️ No se pudo conectar a MySQL. Usando memoria.");
            System.err.println("   Causa: " + e.getMessage());
            clienteRepository = new ClienteRepository();
        }

        ClienteService clienteService = new ClienteServiceImpl(clienteRepository);
        ClienteView    clienteView    = new ClienteView((ClienteServiceImpl) clienteService);

        return new MenuApp(clienteView, (ClienteServiceImpl) clienteService);
    }
}