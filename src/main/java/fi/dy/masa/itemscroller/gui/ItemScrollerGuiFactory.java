package fi.dy.masa.itemscroller.gui;

import malilib.gui.config.forge.BaseModGuiFactory;

public class ItemScrollerGuiFactory extends BaseModGuiFactory
{
    public ItemScrollerGuiFactory()
    {
        super(ConfigScreen::create);
    }
}
