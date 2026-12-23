package menthol.events;

import net.minecraft.world.inventory.Slot;

public class ExtractTooltipForNextRenderPassEvent {
    public Slot slot;

    public ExtractTooltipForNextRenderPassEvent(Slot slot) {
        this.slot = slot;
    }
}
