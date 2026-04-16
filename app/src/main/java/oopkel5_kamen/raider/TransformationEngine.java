package oopkel5_kamen.raider;

import java.util.ArrayList;
import java.util.List;

class TransformationEngine {
    private List<ComboRule> rules = new ArrayList<>();
    private List<String> lastScan = null;

    public String evaluate(OOODriver driver) {

        List<String> current = driver.getCurrentNames();

        if (lastScan != null && lastScan.equals(current)) {
            return "Scanning Charge!";
        }

        lastScan = new ArrayList<>(current);

        if (!driver.isComplete()) {
            return current + " → INVALID (Incomplete)";
        }

        for (ComboRule r : rules) {
            if (r.matches(current.get(0), current.get(1), current.get(2))) {
                return current + " → " + r.getName() + " Combo!";
            }
        }

        return current + " → Mixed Form";
    }

    public void addRule(ComboRule rule) {
        rules.add(rule);
    }
}