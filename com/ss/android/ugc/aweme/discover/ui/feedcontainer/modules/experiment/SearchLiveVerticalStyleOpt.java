package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_live_vertical_style_opt")
/* loaded from: classes.dex */
public final class SearchLiveVerticalStyleOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLiveVerticalStyleOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalStyleOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "search_live_vertical_style_opt", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.ex.SearchLiveVerticalStyleOpt$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchLiveVerticalStyleOpt.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
