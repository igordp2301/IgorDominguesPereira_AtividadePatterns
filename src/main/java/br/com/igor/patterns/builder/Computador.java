package br.com.igor.patterns.builder;

public class Computador {
    private final String processador;
    private final String memoriaRam;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    Computador(ComputadorBuilder builder) {
        this.processador = builder.getProcessador();
        this.memoriaRam = builder.getMemoriaRam();
        this.armazenamento = builder.getArmazenamento();
        this.placaDeVideo = builder.getPlacaDeVideo();
        this.sistemaOperacional = builder.getSistemaOperacional();
    }

    public String getProcessador() {
        return processador;
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public String getArmazenamento() {
        return armazenamento;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    @Override
    public String toString() {
        return "Processador: " + processador + System.lineSeparator()
                + "RAM: " + memoriaRam + System.lineSeparator()
                + "Armazenamento: " + armazenamento + System.lineSeparator()
                + "Placa de vídeo: " + valorOuNaoDisponivel(placaDeVideo) + System.lineSeparator()
                + "Sistema operacional: " + valorOuNaoDisponivel(sistemaOperacional);
    }

    private String valorOuNaoDisponivel(String valor) {
        if (valor == null || valor.isBlank()) {
            return "N/A";
        }

        return valor;
    }
}
