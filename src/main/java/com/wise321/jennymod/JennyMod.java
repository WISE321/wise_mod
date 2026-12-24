package com.wise321.jennymod;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(JennyMod.MOD_ID)
public class JennyMod {
    public static final String MOD_ID = "jennymod";
    private static final Logger LOGGER = LoggerFactory.getLogger(JennyMod.class);

    public JennyMod() {
        LOGGER.info("Jenny mod loaded");
    }
}
