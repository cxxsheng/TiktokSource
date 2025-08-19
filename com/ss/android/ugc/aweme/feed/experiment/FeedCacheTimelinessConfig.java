package com.ss.android.ugc.aweme.feed.experiment;

import X.C02E2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_cache_timeliness_config")
/* loaded from: classes.dex */
public final class FeedCacheTimelinessConfig {

    @Group(isDefault = true, value = "timeliness evaluator")
    public static final C02E2 LIZ = new C02E2("cache_timeliness", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(3, 1)), 0.5f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedCacheTimelinessConfig$config$2) new Function0<C02E2>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedCacheTimelinessConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02E2 invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C02E2 c02e2 = FeedCacheTimelinessConfig.LIZ;
            C02E2 c02e22 = (C02E2) settingsManager.getValueSafely("feed_cache_timeliness_config", C02E2.class, c02e2);
            if (c02e22 == null) {
                C02E2 c02e23 = FeedCacheTimelinessConfig.LIZ;
                return c02e2;
            }
            return c02e22;
        }
    });
}
