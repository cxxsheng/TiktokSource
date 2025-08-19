package com.ss.android.ugc.aweme.bigcard.experiment;

import X.C19CP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;

@SettingsKey("feed_recommend_card_insert_config")
/* loaded from: classes40.dex */
public final class FeedRecommendUserCardInsertSettings {

    @Group(isDefault = true, value = "默认")
    public static final C19CP LIZ = new C19CP();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<C19CP>() { // from class: com.ss.android.ugc.aweme.bigcard.experiment.FeedRecommendUserCardInsertSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C19CP invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C19CP c19cp = FeedRecommendUserCardInsertSettings.LIZ;
                C19CP c19cp2 = (C19CP) settingsManager.getValueSafely("feed_recommend_card_insert_config", C19CP.class, c19cp);
                if (c19cp2 == null) {
                    C19CP c19cp3 = FeedRecommendUserCardInsertSettings.LIZ;
                    return c19cp;
                }
                return c19cp2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.ex.FeedRecommendUserCardInsertSettings$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("FeedRecommendUserCardInsertSettings", e.getStackTrace().toString());
                C19CP c19cp4 = FeedRecommendUserCardInsertSettings.LIZ;
                return FeedRecommendUserCardInsertSettings.LIZ;
            }
        }
    });

    @JvmStatic
    public static final String LIZ() {
        String strLIZ = ((C19CP) LIZIZ.getValue()).LIZ();
        if (strLIZ == null) {
            return "https://p3.douyinpic.com/aweme-client-static-resource/rec-user-feed-bg-new.png~tplv-obj.image";
        }
        return strLIZ;
    }

    @JvmStatic
    public static final String LIZIZ() {
        Lazy lazy = LIZIZ;
        String[] strArrLIZJ = ((C19CP) lazy.getValue()).LIZJ();
        if (strArrLIZJ == null) {
            strArrLIZJ = C19CP.LJIIIZ;
        }
        if (strArrLIZJ.length == 0) {
            String strLIZIZ = ((C19CP) lazy.getValue()).LIZIZ();
            if (strLIZIZ == null) {
                return "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/feed_rec_user_music3.mp3";
            }
            return strLIZIZ;
        }
        return (String) ArraysKt___ArraysKt.random(strArrLIZJ, Random.Default);
    }
}
