package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C586102Ae;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_filter_scene_config")
/* loaded from: classes.dex */
public final class FeedFilterSceneConfig {

    @Group(isDefault = true)
    public static final C586102Ae LIZ = new C586102Ae(MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedFilterSceneConfig$config$2) new Function0<C586102Ae>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedFilterSceneConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C586102Ae invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C586102Ae c586102Ae = FeedFilterSceneConfig.LIZ;
            C586102Ae c586102Ae2 = (C586102Ae) settingsManager.getValueSafely("feed_filter_scene_config", C586102Ae.class, c586102Ae);
            if (c586102Ae2 == null) {
                C586102Ae c586102Ae3 = FeedFilterSceneConfig.LIZ;
                return c586102Ae;
            }
            return c586102Ae2;
        }
    });
}
