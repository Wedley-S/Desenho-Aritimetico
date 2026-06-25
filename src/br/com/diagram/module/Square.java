package br.com.diagram.module;

public class Square {
    private String Square;

    public String showSquare(){
        this.Square = """
                2  2  2  2  2  2  2
                2                 2
                2                 2
                2                 2
                2                 2
                2  2  2  2  2  2  2
                """;
        return this.Square;
    }

    public String getSquare() {
        return Square;
    }
}
