package com.ss.android.ugc.aweme.feed.recommend;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("familiar_recommend_hide_toast")
/* loaded from: classes.dex */
public final class FamiliarRecommendHideToastConfig {

    @Group("默认实现")
    public static final String[] LIZ = {"homepage_hot", "homepage_familiar", "homepage_follow", "homepage_trending", "homepage_discovery"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.feed.recommend.FamiliarRecommendHideToastConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                String[] strArr = FamiliarRecommendHideToastConfig.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("familiar_recommend_hide_toast", String[].class, strArr);
                if (strArr2 != null) {
                    return strArr2;
                }
                return strArr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.FamiliarRecommendHideToastConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return FamiliarRecommendHideToastConfig.LIZ;
            }
        }
    });
}
