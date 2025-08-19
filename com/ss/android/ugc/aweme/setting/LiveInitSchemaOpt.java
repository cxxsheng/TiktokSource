package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("live_schema_check_opt")
/* loaded from: classes40.dex */
public final class LiveInitSchemaOpt {
    public static final LiveInitSchemaOpt INSTANCE = new LiveInitSchemaOpt();

    @Group(isDefault = true, value = "本地配置")
    public static final LiveInitSchemaOptConfig VALUE = new LiveInitSchemaOptConfig();

    public final LiveInitSchemaOptConfig getVALUE() {
        return VALUE;
    }

    @JvmStatic
    public static final LiveInitSchemaOptConfig getConfig() {
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            LiveInitSchemaOptConfig liveInitSchemaOptConfig = new LiveInitSchemaOptConfig();
            liveInitSchemaOptConfig.setStyle(1);
            liveInitSchemaOptConfig.setSchemaList(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cjpay", "video_record", "videoRecord"}));
            return liveInitSchemaOptConfig;
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        LiveInitSchemaOptConfig liveInitSchemaOptConfig2 = VALUE;
        LiveInitSchemaOptConfig liveInitSchemaOptConfig3 = (LiveInitSchemaOptConfig) settingsManager.getValueSafely("live_schema_check_opt", LiveInitSchemaOptConfig.class, liveInitSchemaOptConfig2);
        if (liveInitSchemaOptConfig3 != null) {
            return liveInitSchemaOptConfig3;
        }
        return liveInitSchemaOptConfig2;
    }
}
