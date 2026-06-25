package br.com.diagram.module;

public class Rectangle {
    private String rectangle;

    public String showRectangle(){
        this.rectangle = """
                3  3  3  3  3  3  3  3  3
                3                       3
                3                       3
                3                       3
                3  3  3  3  3  3  3  3  3
                """;
        return this.rectangle;
    }

    public String getRectangle() {
        return rectangle;
    }
}
