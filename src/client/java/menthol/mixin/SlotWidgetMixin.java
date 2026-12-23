package menthol.mixin;

import menthol.events.ExtractTooltipForNextRenderPassEvent;
import menthol.util.EventBus;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {
    @Shadow
    @Final
    private Slot slot;

    @Inject(method = "extractTooltipForNextRenderPass", at = @At(value = "INVOKE", target = "updateTooltip", shift = At.Shift.AFTER), cancellable = true)
    protected void extractTooltipForNextRenderPass(final GuiGraphicsExtractor graphics, CallbackInfo info) {
        boolean result = EventBus.post(new ExtractTooltipForNextRenderPassEvent(slot));

        if (!result)
            info.cancel();
    }

}

