package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("general_search_cachalot_enable")
/* loaded from: classes.dex */
public final class SearchMixCachalotExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchMixCachalotExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.discover.absettings.SearchMixCachalotExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "general_search_cachalot_enable", 31744, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.SearchMixCachalotExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                intValue = 0;
            }
            return Integer.valueOf(intValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
