package com.ss.android.ugc.aweme.inflate;

import X.C2319031FjG;
import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("lego_inflate_razor_opt")
/* loaded from: classes.dex */
public final class LegoInflaterRazorOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LegoInflaterRazorOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.inflate.LegoInflaterRazorOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            int iLIZJ;
            try {
                if (C2319031FjG.LJ()) {
                    iLIZJ = 1;
                } else {
                    C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                    Lazy lazy = LegoInflaterRazorOpt.LIZ;
                    iLIZJ = c385001UvLJ.LIZJ(0, "lego_inflate_razor_opt", "com/ss/android/ugc/aweme/inflate/LegoInflaterRazorOpt", "ExpGroup2");
                }
                objCreateFailure = Integer.valueOf(iLIZJ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf4.LegoInflaterRazorOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
