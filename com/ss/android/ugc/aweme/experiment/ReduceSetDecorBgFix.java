package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("reduce_set_decor_bg_fix")
/* loaded from: classes.dex */
public final class ReduceSetDecorBgFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ReduceSetDecorBgFix$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ReduceSetDecorBgFix$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "reduce_set_decor_bg_fix", 31744, 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ReduceSetDecorBgFix$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ReduceSetDecorBgFix.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
