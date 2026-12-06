package dto;

import enums.DiscColor;

public class Player {
    private String name;
    private DiscColor color;

    public Player(String name, DiscColor color) {
      this.name = name;
      this.color = color;
    }

    public String getName() {
        return this.name;
    }

    public DiscColor getColor() {
        return this.color;
    }

//    public void setName(String name) {
//        this.name = name;
//    }
}
