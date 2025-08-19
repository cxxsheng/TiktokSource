package com.ss.android.ugc.aweme.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("pause_draw_ab")
/* loaded from: classes.dex */
public final class PauseDrawAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PauseDrawAB$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.PauseDrawAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "pause_draw_ab", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.PauseDrawAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = PauseDrawAB.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
