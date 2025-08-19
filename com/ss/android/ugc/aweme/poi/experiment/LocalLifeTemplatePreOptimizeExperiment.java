package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("local_gecko_settings")
/* loaded from: classes13.dex */
public final class LocalLifeTemplatePreOptimizeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(823));

    public static boolean LIZ() {
        boolean z;
        PrefetchConfig prefetchConfig;
        LocalLifeGeckoSettings localLifeGeckoSettings = (LocalLifeGeckoSettings) LIZ.getValue();
        if (localLifeGeckoSettings != null && (prefetchConfig = localLifeGeckoSettings.getPrefetchConfig()) != null && prefetchConfig.getEnableDefaultPreload() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
