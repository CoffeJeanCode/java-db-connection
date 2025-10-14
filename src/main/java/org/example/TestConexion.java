package org.example;

public class TestConexion {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("    PRUEBA DE CONEXIÓN A SQL SERVER");
        System.out.println("===========================================");
        System.out.println("Host: localhost:1433");
        System.out.println("Usuario: sa");
        System.out.println("Base de datos: master");
        System.out.println("-------------------------------------------\n");
        
        if (ConfiguracionDB.probarConexion()) {
            System.out.println("\n✓✓✓ ¡CONEXIÓN EXITOSA! ✓✓✓");
            System.out.println("La base de datos está lista para usar.");
        } else {
            System.out.println("\n✗✗✗ ERROR DE CONEXIÓN ✗✗✗");
            System.out.println("\nVerifica que:");
            System.out.println("1. El contenedor Docker esté corriendo: docker ps");
            System.out.println("2. La contraseña sea correcta: Password12345!");
            System.out.println("3. Si el problema persiste, limpia los volúmenes:");
            System.out.println("   docker-compose down");
            System.out.println("   docker volume rm java-db-connection_sql-server-data");
            System.out.println("   docker-compose up -d");
        }
    }
}

