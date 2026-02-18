package itemdiscoverytooltip;

import necesse.engine.GlobalData;
import necesse.engine.modLoader.annotations.ModMethodPatch;
import necesse.entity.mobs.PlayerMob;
import necesse.gfx.gameTooltips.ListGameTooltips;
import necesse.inventory.InventoryItem;
import necesse.inventory.item.Item;
import net.bytebuddy.asm.Advice;

@ModMethodPatch(
        target = Item.class,
        name = "getTooltips",
        arguments = {InventoryItem.class, PlayerMob.class, necesse.engine.util.GameBlackboard.class}
)
public class ItemDiscoveryTooltipPatch {

    @Advice.OnMethodExit
    static void onExit(
            @Advice.This Item self,
            @Advice.Argument(1) PlayerMob player,
            @Advice.Return(readOnly = false) ListGameTooltips tooltips
    ) {
        try {
            if (player == null) return;

            if (GlobalData.stats() == null) return;
            necesse.engine.playerStats.PlayerStats stats = GlobalData.stats();

            boolean obtained = stats.items_obtained.isItemObtained(self.getStringID());

            if (!obtained) {
                tooltips.add("§hNot obtained");
            }

        } catch (Exception ignored) {}
    }
}