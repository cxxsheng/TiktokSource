package com.ss.android.ugc.aweme.search.components.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("monitor_switch_search_event")
/* loaded from: classes.dex */
public final class MonitorSearchEventExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((MonitorSearchEventExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchEventExperiment$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = 0;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "monitor_switch_search_event", 31744, 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.abs1.MonitorSearchEventExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = MonitorSearchEventExperiment.LIZ;
                }
                return Integer.valueOf(intValue);
            }
        });
        LIZ = lazy;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
