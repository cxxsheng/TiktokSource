package com.ss.android.ugc.aweme.basic.experiment;

import X.C993730brE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_main_thread_busy_opt")
/* loaded from: classes17.dex */
public final class NearbyMainThreadBusyOpt {
    public static final NearbyMainThreadBusyOpt LIZ = new NearbyMainThreadBusyOpt();

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final C993730brE LIZIZ;
    public static final Lazy LIZJ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZIZ = new C993730brE(bool, bool, bool);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(183));
    }

    public static boolean LIZ() {
        Lazy lazy = LIZJ;
        Boolean boolLIZ = ((C993730brE) lazy.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(((C993730brE) lazy.getValue()).LIZIZ(), bool)) {
            return true;
        }
        return false;
    }

    public static String LIZIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = GsonProvider.CC.get().getGson().toJson((C993730brE) LIZJ.getValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ex.nea77", "gmaithbus2optcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }
}
