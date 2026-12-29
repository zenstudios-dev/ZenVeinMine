package com.zenstudios.zenveinmine;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.zenstudios.zenlib.api.ZenLibApi;
import com.zenstudios.zenlib.api.ZenVersion;
import org.junit.jupiter.api.Test;

final class ZenVeinMinePluginTest {

  @Test
  void acceptsCompatibleZenLibApi() {
    ZenLibApi api = mock(ZenLibApi.class);
    when(api.isApiCompatible(ZenVeinMinePlugin.MINIMUM_ZENLIB_VERSION)).thenReturn(true);

    assertTrue(ZenVeinMinePlugin.verifyZenLib(api).isPresent());
  }

  @Test
  void rejectsMissingOrIncompatibleZenLibApi() {
    assertTrue(ZenVeinMinePlugin.verifyZenLib(null).isEmpty());

    ZenLibApi incompatible = mock(ZenLibApi.class);
    when(incompatible.apiVersion()).thenReturn(ZenVersion.parse("0.2.0"));
    when(incompatible.isApiCompatible(ZenVeinMinePlugin.MINIMUM_ZENLIB_VERSION)).thenReturn(false);

    assertTrue(ZenVeinMinePlugin.verifyZenLib(incompatible).isEmpty());
  }
}
