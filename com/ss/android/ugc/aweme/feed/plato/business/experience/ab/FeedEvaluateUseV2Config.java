package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_evaluate_use_v2_scenes")
/* loaded from: classes.dex */
public final class FeedEvaluateUseV2Config {

    @Group(isDefault = true)
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedEvaluateUseV2Config$config$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedEvaluateUseV2Config$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = FeedEvaluateUseV2Config.LIZ;
            String[] strArr2 = (String[]) settingsManager.getValueSafely("feed_evaluate_use_v2_scenes", String[].class, strArr);
            if (strArr2 == null) {
                String[] strArr3 = FeedEvaluateUseV2Config.LIZ;
                return strArr;
            }
            return strArr2;
        }
    });
}
