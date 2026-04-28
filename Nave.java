
    import java.util.ArrayList;

    public class Nave {
        private String nome;
        private int capacidadeCarga;
        private ArrayList<Tripulante> tripulacao;
    
        // Construtor
        public Nave(String nome, int capacidadeCarga) {
            this.nome = nome;
            this.capacidadeCarga = capacidadeCarga;
            this.tripulacao = new ArrayList<>();
        }
    
        // Método viajar
        public void viajar(int anosLuz) {
            System.out.println("A nave " + nome + " está viajando " + anosLuz + " anos-luz.");
        }
    
        // Adicionar tripulante
        public void adicionarTripulante(Tripulante t) {
            tripulacao.add(t);
        }
    
        // Exibir status
        public void exibirStatus() {
            System.out.println("Nave: " + nome);
            System.out.println("Capacidade de carga: " + capacidadeCarga + " toneladas");
            System.out.println("Total de tripulantes: " + tripulacao.size());
        }
    }

