package me.fallenbreath.tweakermore.util.compat.modmenu;

import me.fallenbreath.tweakermore.gui.TweakerMoreConfigGui;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public class ModMenuApiImpl {
    public IConfigScreenFactory getModConfigScreenFactory() {
        return (modContainer, screen) -> {
            TweakerMoreConfigGui gui = new TweakerMoreConfigGui();
            gui.setParent(screen);
            return gui;
        };
    }
}
