package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C1098990eb0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes19.dex */
public final class CutSameServerProcessHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(653));

    public final synchronized boolean LIZ(String str, String str2) {
        boolean zBooleanValue;
        Object objCreateFailure;
        boolean zLIZJ;
        zBooleanValue = false;
        try {
            if (CusameLoopFillingSlotTemplate.LIZ(str)) {
                zLIZJ = false;
            } else {
                zLIZJ = C1098990eb0.LIZ.LIZJ(str2);
            }
            objCreateFailure = Boolean.valueOf(zLIZJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.cut1.cut6", "fiinca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        return zBooleanValue;
    }
}
