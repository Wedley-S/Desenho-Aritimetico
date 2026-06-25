package br.com.diagram.text;

public class Text {
    private String mensagem;

    public String displayMessage() {
        this.mensagem = """
                Select the numbers to display figures:
                1- Show Triangule
                2- Show Square
                3- Show Rectangle
                4- Exit
                """;
        return this.mensagem;
    }

    public String displayMessage2() {
        this.mensagem = """
                Thank you!
        """;
        return this.mensagem;
    }

    public String getMensagem() {
        return mensagem;
    }
}
