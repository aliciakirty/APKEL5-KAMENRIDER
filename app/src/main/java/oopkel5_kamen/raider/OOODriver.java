package oopkel5_kamen.raider;

import java.util.List;

class OOODriver {
    private CoreMedal head, arms, legs;

    public void insertMedal(CoreMedal medal) {
        switch (medal.getType()) {
            case HEAD -> head = medal;
            case ARMS -> arms = medal;
            case LEGS -> legs = medal;
        }
    }

    public boolean isComplete() {
        return head != null && arms != null && legs != null;
    }

    public List<String> getCurrentNames() {
        return List.of(
            head != null ? head.getName() : "-",
            arms != null ? arms.getName() : "-",
            legs != null ? legs.getName() : "-"
        );
    }
}