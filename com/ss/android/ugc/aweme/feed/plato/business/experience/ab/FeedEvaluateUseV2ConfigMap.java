package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_evaluate_use_v2_scenes_map")
/* loaded from: classes.dex */
public final class FeedEvaluateUseV2ConfigMap {

    @Group(isDefault = true)
    public static final Map<String, Integer> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedEvaluateUseV2ConfigMap$config$2) new Function0<Map<String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateUseV2ConfigMap$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Integer> invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Map<String, Integer> map = FeedEvaluateUseV2ConfigMap.LIZ;
            Map<String, ? extends Integer> map2 = (Map) settingsManager.getValueSafely("feed_evaluate_use_v2_scenes_map", Map.class, map);
            if (map2 == null) {
                Map<String, Integer> map3 = FeedEvaluateUseV2ConfigMap.LIZ;
                return map;
            }
            return map2;
        }
    });
}
