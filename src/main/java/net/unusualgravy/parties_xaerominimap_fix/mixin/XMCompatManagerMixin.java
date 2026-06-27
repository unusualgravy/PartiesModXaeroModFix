package net.unusualgravy.parties_xaerominimap_fix.mixin;

import net.unusualgravy.parties_xaerominimap_fix.compat.XMPartyScreenNew;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import io.sedu.mc.parties.api.mod.xaerominimap.XMCompatManager;

import io.sedu.mc.parties.client.overlay.gui.PartyScreen;

@Mixin(value = XMCompatManager.class, remap=false)
public class XMCompatManagerMixin {
    @Overwrite
    private static void initCompat(){
        PartyScreen.updateScreen(XMPartyScreenNew::new);
    }
}