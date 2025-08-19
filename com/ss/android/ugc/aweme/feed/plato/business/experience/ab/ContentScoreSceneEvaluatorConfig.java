package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C586002Ad;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("content_score_scene_evaluate_config")
/* loaded from: classes.dex */
public final class ContentScoreSceneEvaluatorConfig {

    @Group(isDefault = true)
    public static final C586002Ad LIZ = new C586002Ad(MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ContentScoreSceneEvaluatorConfig$config$2) new Function0<C586002Ad>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ContentScoreSceneEvaluatorConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C586002Ad invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C586002Ad c586002Ad = ContentScoreSceneEvaluatorConfig.LIZ;
            C586002Ad c586002Ad2 = (C586002Ad) settingsManager.getValueSafely("content_score_scene_evaluate_config", C586002Ad.class, c586002Ad);
            if (c586002Ad2 == null) {
                C586002Ad c586002Ad3 = ContentScoreSceneEvaluatorConfig.LIZ;
                return c586002Ad;
            }
            return c586002Ad2;
        }
    });
}
