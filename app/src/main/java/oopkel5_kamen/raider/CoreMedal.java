package oopkel5_kamen.raider;

class CoreMedal {
    private int id; 
    private String name;
    private SlotType type;

    public CoreMedal(int id, String name, SlotType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public SlotType getType() { return type; }
}