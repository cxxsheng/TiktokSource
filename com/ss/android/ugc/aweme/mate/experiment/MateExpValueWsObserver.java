package com.ss.android.ugc.aweme.mate.experiment;

import X.C383410Ets;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MateExpValueWsObserver {
    public static final MateExpValueWsObserver LIZ = new MateExpValueWsObserver();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(292));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(293));

    public static Integer LIZ(String str) {
        Object objCreateFailure;
        Integer numLIZ;
        try {
            objCreateFailure = (C383410Ets) GsonUtil.fromJson(str, C383410Ets.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat1.ex.mat21", "orec1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C383410Ets c383410Ets = (C383410Ets) objCreateFailure;
        if (c383410Ets == null || (numLIZ = c383410Ets.LIZ()) == null) {
            return null;
        }
        int iIntValue = numLIZ.intValue();
        Lazy lazy = MateDynamicStatusKeva.LIZ;
        String key = "mate_fission" + c383410Ets.LIZIZ();
        Intrinsics.checkNotNullParameter(key, "key");
        ((Keva) MateDynamicStatusKeva.LIZ.getValue()).storeInt(key, iIntValue);
        MateEnableExperiment.LIZ.put(String.valueOf(c383410Ets.LIZIZ()), Integer.valueOf(iIntValue));
        return numLIZ;
    }
}
