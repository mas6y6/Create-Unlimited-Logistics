package com.rld.unlimitedlogistics;

import net.createmod.catnip.lang.Lang;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum BeltState implements StringRepresentable {
    NONE, IRON_LIFTER, BRASS_LIFTER;

    @Override public @NotNull String getSerializedName() { return Lang.asId(name()); }
}
