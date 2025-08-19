package com.ss.android.ugc.aweme.feed.experiment;

import X.C967030bAA;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("feed_restore_config")
/* loaded from: classes17.dex */
public final class FeedRestoreConfig {

    @Group("配置")
    public static final C967030bAA LIZ = new C967030bAA(0, 30, MapsKt__MapsKt.mapOf(TuplesKt.to("choose_first_feed", Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W)), TuplesKt.to("first_unread_feed", 25200)), new Integer[]{0, 4, 2, 68, 101});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(518));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(519));

    public static boolean LIZ() {
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext()) || NewHubbleHomePageSearchPlan.LIZ() || ((C967030bAA) LIZIZ.getValue()).LIZ() <= 0) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Lazy lazy = LIZIZ;
            Integer num = ((C967030bAA) lazy.getValue()).LIZJ().get(str);
            if (num != null && num.intValue() > 0) {
                return num.intValue();
            }
            return ((C967030bAA) lazy.getValue()).LIZIZ();
        }
        return ((C967030bAA) LIZIZ.getValue()).LIZIZ();
    }
}
