package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("main_lego_task_optimize_split_reversal")
/* loaded from: classes.dex */
public final class MainLegoTaskOptSplitReversalExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MainLegoTaskOptSplitReversalExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.MainLegoTaskOptSplitReversalExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("main_lego_task_optimize_enable");
                Lazy lazy = MainLegoTaskOptSplitReversalExp.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "main_lego_task_optimize_split_reversal", "com/ss/android/ugc/aweme/experiment/MainLegoTaskOptSplitReversalExp", "default");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.MainLegoTaskOptSplitReversalExp$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MainLegoTaskOptSplitReversalExp$thread$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.MainLegoTaskOptSplitReversalExp$thread$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = MainLegoTaskOptSplitReversalExp.LIZ;
            boolean z = true;
            if ((((Number) MainLegoTaskOptSplitReversalExp.LIZ.getValue()).intValue() & 1) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
