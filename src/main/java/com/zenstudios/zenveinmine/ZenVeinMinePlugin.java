package com.zenstudios.zenveinmine;

import com.zenstudios.zenlib.api.ZenLibApi;
import com.zenstudios.zenlib.api.ZenLibProvider;
import com.zenstudios.zenlib.api.ZenVersion;
import java.util.Optional;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Entrypoint for ZenVeinMine.
 *
 * <p>Phase 0 foundation: verifies the required ZenLib runtime dependency and manages plugin
 * lifecycle. Gameplay features are planned for upcoming development phases.
 */
public final class ZenVeinMinePlugin extends JavaPlugin {

  public static final ZenVersion MINIMUM_ZENLIB_VERSION = ZenVersion.parse("0.1.0");

  private ZenLibApi zenLib;

  @Override
  public void onEnable() {
    ZenLibApi candidate = getServer().getServicesManager().load(ZenLibApi.class);
    if (candidate == null) {
      candidate = ZenLibProvider.find().orElse(null);
    }
    Optional<ZenLibApi> verified = verifyZenLib(candidate);
    if (verified.isEmpty()) {
      getLogger()
          .severe(
              "ZenVeinMine requires ZenLib compatible with "
                  + MINIMUM_ZENLIB_VERSION
                  + " (detected: "
                  + (candidate == null ? "none" : candidate.apiVersion())
                  + "). Disabling plugin.");
      getServer().getPluginManager().disablePlugin(this);
      return;
    }
    zenLib = verified.get();
    getLogger()
        .info(
            "ZenVeinMine "
                + getPluginMeta().getVersion()
                + " foundation enabled (ZenLib "
                + zenLib.apiVersion()
                + ").");
  }

  @Override
  public void onDisable() {
    if (zenLib != null) {
      zenLib.scheduler().cancelTasks(this);
      zenLib = null;
    }
    getLogger().info("ZenVeinMine disabled.");
  }

  static Optional<ZenLibApi> verifyZenLib(ZenLibApi candidate) {
    if (candidate == null || !candidate.isApiCompatible(MINIMUM_ZENLIB_VERSION)) {
      return Optional.empty();
    }
    return Optional.of(candidate);
  }
}
