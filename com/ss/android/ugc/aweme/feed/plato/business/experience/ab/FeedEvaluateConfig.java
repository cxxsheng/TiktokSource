package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C585902Ac;
import X.C587702Au;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_evaluate_config")
/* loaded from: classes.dex */
public final class FeedEvaluateConfig {

    @Group(isDefault = true)
    public static final C585902Ac LIZ = new C585902Ac(MapsKt__MapsKt.mapOf(TuplesKt.to(1, 30), TuplesKt.to(2, 30), TuplesKt.to(3, 40)), MapsKt__MapsKt.mapOf(TuplesKt.to(100, 0), TuplesKt.to(101, 50), TuplesKt.to(102, 100)), new C587702Au[]{new C587702Au("finish", "r_4", 100)}, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedEvaluateConfig$config$2) new Function0<C585902Ac>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C585902Ac invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C585902Ac c585902Ac = FeedEvaluateConfig.LIZ;
            C585902Ac c585902Ac2 = (C585902Ac) settingsManager.getValueSafely("feed_evaluate_config", C585902Ac.class, c585902Ac);
            if (c585902Ac2 == null) {
                C585902Ac c585902Ac3 = FeedEvaluateConfig.LIZ;
                return c585902Ac;
            }
            return c585902Ac2;
        }
    });
}
