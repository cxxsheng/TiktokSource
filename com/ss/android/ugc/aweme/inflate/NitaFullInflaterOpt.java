package com.ss.android.ugc.aweme.inflate;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("nita_full_inflater")
/* loaded from: classes.dex */
public final class NitaFullInflaterOpt {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NitaFullInflaterOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "nita_full_inflater", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf4.NitaFullInflaterOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
