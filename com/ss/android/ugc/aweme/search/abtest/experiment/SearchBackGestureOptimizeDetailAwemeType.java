package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_back_gesture_optimize_detail_aweme_type")
/* loaded from: classes.dex */
public final class SearchBackGestureOptimizeDetailAwemeType {

    @Group(isDefault = true, value = "默认")
    public static final int[] LIZ = {0, 4, 55, 61};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchBackGestureOptimizeDetailAwemeType$value$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeDetailAwemeType$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                int[] iArr = SearchBackGestureOptimizeDetailAwemeType.LIZ;
                int[] iArr2 = (int[]) settingsManager.getValueSafely("search_back_gesture_optimize_detail_aweme_type", int[].class, iArr);
                if (iArr2 == null) {
                    int[] iArr3 = SearchBackGestureOptimizeDetailAwemeType.LIZ;
                    return iArr;
                }
                return iArr2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.SearchBackGestureOptimizeDetailAwemeType$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                int[] iArr4 = SearchBackGestureOptimizeDetailAwemeType.LIZ;
                return SearchBackGestureOptimizeDetailAwemeType.LIZ;
            }
        }
    });
}
