package br.com.diagram.module;

public class Triangle {
    private String triangle;

    public String showTriangle(){
        this.triangle = """
                    1
                  1   1
                1       1
              1           1
            1               1
          1                   1
        1  1  1  1  1  1  1  1  1
        """;
        return this.triangle;
    }

    public String getTriangle() {
        return triangle;
    }
}
