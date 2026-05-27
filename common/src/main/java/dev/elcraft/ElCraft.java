package dev.elcraft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ElCraft {

    public static final String MOD_ID = "elcraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("ElCraft loaded");
    }
}
