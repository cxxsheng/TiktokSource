package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C587802Av;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("content_score_config_v2")
/* loaded from: classes.dex */
public final class ContentScoreEvaluatorV2Config {

    @Group(isDefault = true)
    public static final C587802Av[] LIZ = new C587802Av[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ContentScoreEvaluatorV2Config$config$2) new Function0<C587802Av[]>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ContentScoreEvaluatorV2Config$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C587802Av[] invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C587802Av[] c587802AvArr = ContentScoreEvaluatorV2Config.LIZ;
            C587802Av[] c587802AvArr2 = (C587802Av[]) settingsManager.getValueSafely("content_score_config_v2", C587802Av[].class, c587802AvArr);
            if (c587802AvArr2 == null) {
                C587802Av[] c587802AvArr3 = ContentScoreEvaluatorV2Config.LIZ;
                return c587802AvArr;
            }
            return c587802AvArr2;
        }
    });
}
