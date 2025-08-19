package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("clear_digg_layout_status_on_bind")
/* loaded from: classes.dex */
public final class ClearDiggLayoutStatusOnBindMethodExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ClearDiggLayoutStatusOnBindMethodExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.discover.absettings.ClearDiggLayoutStatusOnBindMethodExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "clear_digg_layout_status_on_bind", 31744, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.ClearDiggLayoutStatusOnBindMethodExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
