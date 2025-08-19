package com.ss.android.ugc.flow.impl.auth;

import X.C011F;
import X.C011G;
import com.GlobalProxyLancet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes45.dex */
public final class FlowSilentAuth {
    public static final FlowSilentAuth LIZ = new FlowSilentAuth();
    public static final long LIZIZ;
    public static final long LIZJ;

    static {
        int i = C011G.LIZIZ;
        LIZIZ = RangesKt___RangesKt.coerceAtLeast(C011G.LIZ, 1000L);
        int i2 = C011F.LIZIZ;
        LIZJ = RangesKt___RangesKt.coerceAtLeast(C011F.LIZ, 1L);
    }

    public static Object LIZIZ(long j, Function1 function1, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))), null, null, new FlowSilentAuth$withRetryOrNull$2$1(j, function1, cancellableContinuationImpl, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation<? super com.ss.android.ugc.flow.impl.auth.SilentAuthData> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$requestFlowSilentAuth$3
            if (r0 == 0) goto L21
            r4 = r10
            com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$requestFlowSilentAuth$3 r4 = (com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$requestFlowSilentAuth$3) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L21
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L2f
            if (r0 != r2) goto L27
            goto L5c
        L21:
            com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$requestFlowSilentAuth$3 r4 = new com.ss.android.ugc.flow.impl.auth.FlowSilentAuth$requestFlowSilentAuth$3
            r4.<init>(r6, r10)
            goto L12
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthApi$Companion r0 = com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthApi.LIZ     // Catch: java.lang.Exception -> L75
            r0.getClass()     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthApi r1 = com.ss.android.ugc.flow.impl.auth.FlowAwemeAuthApi.Companion.LIZ()     // Catch: java.lang.Exception -> L75
            X.090Z r0 = com.ss.android.ugc.flow.impl.auth.SilentAuthRequest.Companion     // Catch: java.lang.Exception -> L75
            r0.getClass()     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = "authCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.flow.impl.auth.SilentAuthRequest r0 = new com.ss.android.ugc.flow.impl.auth.SilentAuthRequest     // Catch: java.lang.Exception -> L75
            r0.<init>()     // Catch: java.lang.Exception -> L75
            r0.setAuthCode(r7)     // Catch: java.lang.Exception -> L75
            r0.setAccessToken(r8)     // Catch: java.lang.Exception -> L75
            r0.setOpenId(r9)     // Catch: java.lang.Exception -> L75
            r4.label = r2     // Catch: java.lang.Exception -> L75
            java.lang.Object r1 = r1.flowSilentAuth(r0, r4)     // Catch: java.lang.Exception -> L75
            if (r1 != r3) goto L5f
            return r3
        L5c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L75
        L5f:
            r0 = r1
            X.01Ug r0 = (X.C383501Ug) r0     // Catch: java.lang.Exception -> L75
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L75
            if (r0 != 0) goto L69
            r1 = r5
        L69:
            X.01Ug r1 = (X.C383501Ug) r1     // Catch: java.lang.Exception -> L75
            if (r1 == 0) goto L74
            java.lang.Object r0 = r1.LIZ()     // Catch: java.lang.Exception -> L75
            com.ss.android.ugc.flow.impl.auth.SilentAuthData r0 = (com.ss.android.ugc.flow.impl.auth.SilentAuthData) r0     // Catch: java.lang.Exception -> L75
            return r0
        L74:
            return r5
        L75:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.flo.im.aut.FlowSilentAuth"
            java.lang.String r2 = "requestFlowSilentAuth"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.flow.impl.auth.FlowSilentAuth.LIZ(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
