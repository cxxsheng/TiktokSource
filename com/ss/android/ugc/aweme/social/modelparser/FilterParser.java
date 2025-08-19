package com.ss.android.ugc.aweme.social.modelparser;

import X.C2268221DjV;
import X.InterfaceC1368210lbE;
import Y.AConsumerS104S0100000_17;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS95S0400000_17;

/* loaded from: classes10.dex */
public final class FilterParser {
    public final String LIZ;

    public FilterParser(String str) {
        this.LIZ = str;
    }

    public final Object LIZ(Activity activity, Continuation<? super FilterBean> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (this.LIZ == null) {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        } else {
            InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
            try {
                interfaceC1368210lbELJI.LIZIZ().subscribe(new AConsumerS104S0100000_17(new ALambdaS95S0400000_17(interfaceC1368210lbELJI, (InterfaceC1368210lbE) safeContinuation, (Continuation<? super FilterBean>) activity, (Activity) this, (FilterParser) 4), 12));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.mod2.fil50", "pafil", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
