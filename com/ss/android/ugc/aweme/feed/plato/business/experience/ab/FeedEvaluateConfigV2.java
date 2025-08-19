package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C02AZ;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_evaluate_config_v2")
/* loaded from: classes.dex */
public final class FeedEvaluateConfigV2 {

    @Group(isDefault = true)
    public static final C02AZ LIZ = new C02AZ(MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedEvaluateConfigV2$config$2) new Function0<C02AZ>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateConfigV2$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02AZ invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C02AZ c02az = FeedEvaluateConfigV2.LIZ;
            C02AZ c02az2 = (C02AZ) settingsManager.getValueSafely("feed_evaluate_config_v2", C02AZ.class, c02az);
            if (c02az2 == null) {
                C02AZ c02az3 = FeedEvaluateConfigV2.LIZ;
                return c02az;
            }
            return c02az2;
        }
    });
}
