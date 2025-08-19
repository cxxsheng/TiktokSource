package com.ss.android.excitingvideo.video;

import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.settings.PlayerConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoConfigFactory {
    public static final VideoConfigFactory INSTANCE = new VideoConfigFactory();

    public final AdLynxVideoUIConfig createLynxVideoUIConfig(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        PlayerConfig playerConfigLIZ = LIZ(scene);
        return new AdLynxVideoUIConfig(playerConfigLIZ.LJIILLIIL(), playerConfigLIZ.getEnableDeliveredCoverUrl());
    }

    public static PlayerConfig LIZ(String str) {
        PlayerConfig playerConfig;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null) {
            Map<String, PlayerConfig> mapLJJIJ = settings.LJJIJ();
            if (mapLJJIJ != null && (playerConfig = mapLJJIJ.get(str)) != null) {
                return playerConfig;
            }
            PlayerConfig playerConfig2 = settings.getPlayerConfig();
            if (playerConfig2 != null) {
                return playerConfig2;
            }
        }
        return new PlayerConfig(false, false, true, false, false, null, false, false, false, false, false, false, 1024L, false, 500L, 0, null, null, false, null, 0, Boolean.FALSE);
    }
}
