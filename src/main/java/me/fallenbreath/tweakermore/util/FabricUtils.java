package me.fallenbreath.tweakermore.util;

import java.util.Collection;

/** NeoForge-backed shim replacing FabricUtils. */
public class FabricUtils {
    public static boolean isModLoaded(String modId) {
        return PlatformUtils.isModLoaded(modId);
    }

    public static boolean isDevelopmentEnvironment() {
        return PlatformUtils.isDevelopmentEnvironment();
    }

    public static boolean doesModFitsAnyPredicate(String modId, Collection<String> versionPredicates) {
        return PlatformUtils.doesModFitsAnyPredicate(modId, versionPredicates);
    }
}
