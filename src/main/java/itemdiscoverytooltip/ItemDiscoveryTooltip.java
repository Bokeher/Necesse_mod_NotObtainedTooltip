package itemdiscoverytooltip;

import necesse.engine.modLoader.annotations.ModEntry;

@ModEntry
public class ItemDiscoveryTooltip {

    public void init() {
        System.out.println("ItemDiscoveryTooltip mod loaded!");

        try {
            Class.forName("itemdiscoverytooltip.ItemDiscoveryTooltipPatch");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}