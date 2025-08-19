package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C02AX;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("content_score_config_v3")
/* loaded from: classes.dex */
public final class ContentScoreEvaluatorV3Config {

    @Group(isDefault = true)
    public static final C02AX LIZ = new C02AX(MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ContentScoreEvaluatorV3Config$config$2) new Function0<C02AX>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ContentScoreEvaluatorV3Config$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02AX invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C02AX c02ax = ContentScoreEvaluatorV3Config.LIZ;
            C02AX c02ax2 = (C02AX) settingsManager.getValueSafely("content_score_config_v3", C02AX.class, c02ax);
            if (c02ax2 == null) {
                C02AX c02ax3 = ContentScoreEvaluatorV3Config.LIZ;
                return c02ax;
            }
            return c02ax2;
        }
    });
}
