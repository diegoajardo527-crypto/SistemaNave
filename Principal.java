
    public class Principal {
        public static void main(String[] args) {
    
            // Criando nave
            Nave nave = new Nave("Millennium Falcon", 100);
    
            // Criando tripulantes
            Tripulante t1 = new Tripulante("Han Solo", "Piloto");
            Tripulante t2 = new Tripulante("Chewbacca", "Co-piloto");
    
            // Adicionando tripulantes
            nave.adicionarTripulante(t1);
            nave.adicionarTripulante(t2);
    
            // Viajando
            nave.viajar(50);
    
            // Exibindo status
            nave.exibirStatus();
        }
    }

