package notobtainedtooltip;

import necesse.engine.modLoader.annotations.ModEntry;

@ModEntry
public class NotObtainedTooltip {

    public void init() {
        System.out.println("NotObtainedTooltip mod loaded!");

        try {
            Class.forName("notobtainedtooltip.NotObtainedTooltipPatch");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}