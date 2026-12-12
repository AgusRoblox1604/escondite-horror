package com.esconditehorror;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
public class EsconditeHorrorMod implements ModInitializer {
  public static final Logger LOGGER = LoggerFactory.getLogger("esconditehorror");
  @Override public void onInitialize() { LOGGER.info("Escondite Horror cargado! De dia normal, de noche corre..."); }
}
