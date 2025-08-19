package com.ss.android.ugc.aweme.experiment;

import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("surface_gather_trans_opt")
/* loaded from: classes.dex */
public final class SurfaceGatherTransOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SurfaceGatherTransOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.SurfaceGatherTransOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "surface_gather_trans_opt", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.SurfaceGatherTransOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SurfaceGatherTransOpt.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    static {
        new SparseArray();
    }
}
