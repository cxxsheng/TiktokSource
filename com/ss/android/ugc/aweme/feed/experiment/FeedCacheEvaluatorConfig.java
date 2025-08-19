package com.ss.android.ugc.aweme.feed.experiment;

import X.C02E1;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_cache_evaluator_config")
/* loaded from: classes.dex */
public final class FeedCacheEvaluatorConfig {

    @Group(isDefault = true, value = "cache evaluator")
    public static final C02E1 LIZ = new C02E1("cache_evaluator", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(3, 1)), 480);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedCacheEvaluatorConfig$config$2) new Function0<C02E1>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedCacheEvaluatorConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02E1 invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C02E1 c02e1 = FeedCacheEvaluatorConfig.LIZ;
            C02E1 c02e12 = (C02E1) settingsManager.getValueSafely("feed_cache_evaluator_config", C02E1.class, c02e1);
            if (c02e12 == null) {
                C02E1 c02e13 = FeedCacheEvaluatorConfig.LIZ;
                return c02e1;
            }
            return c02e12;
        }
    });
}
