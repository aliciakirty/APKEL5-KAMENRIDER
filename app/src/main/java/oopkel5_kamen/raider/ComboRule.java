package oopkel5_kamen.raider;

class ComboRule {
    private String name, head, arms, legs;

    public ComboRule(String name, String head, String arms, String legs) {
        this.name = name;
        this.head = head;
        this.arms = arms;
        this.legs = legs;
    }

    public boolean matches(String h, String a, String l) {
        return head.equals(h) && arms.equals(a) && legs.equals(l);
    }

    public String getName() {
        return name;
    }
}