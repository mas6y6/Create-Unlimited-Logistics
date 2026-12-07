package com.rld.unlimitedlogistics;

import com.rld.unlimitedlogistics.config.CULConfig;
import com.simibubi.create.foundation.data.CreateRegistrate;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(CreateUnlimitedLogistics.MODID)
public class CreateUnlimitedLogistics {
    public static final String MODID = "createunlimitedlogistics";
    public static final Logger LOGGER = LogUtils.getLogger();
    // public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID); don't need a REGISTRATE lol

    public CreateUnlimitedLogistics(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, CULConfig.SPEC);
    }
}
