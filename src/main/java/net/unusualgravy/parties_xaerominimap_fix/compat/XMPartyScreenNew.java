package net.unusualgravy.parties_xaerominimap_fix.compat;

import io.sedu.mc.parties.client.overlay.gui.PartyScreen;
import net.minecraft.client.gui.screens.Screen;
import xaero.lib.client.gui.IScreenBase;
import xaero.lib.client.gui.widget.dropdown.DropDownWidget;

public class XMPartyScreenNew extends PartyScreen implements IScreenBase {
    public XMPartyScreenNew(int keyCode) {
        super(keyCode);
    }

    public boolean shouldSkipWorldRender() {
        return false;
    }

    public Screen getEscape() {
        return null;
    }

    public void onDropdownOpen(DropDownWidget dropDownWidget) {
    }

    public void onDropdownClosed(DropDownWidget dropDownWidget) {
    }
}
