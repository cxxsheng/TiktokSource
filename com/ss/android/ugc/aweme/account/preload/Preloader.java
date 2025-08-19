package com.ss.android.ugc.aweme.account.preload;

import Y.ACallableS106S0200000_8;
import Y.AContinuationS297S0200000_8;
import bolts.Task;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes54.dex */
public abstract class Preloader<T> {
    public T LIZ;

    public long LIZ() {
        return 0L;
    }

    public abstract int LIZIZ();

    public abstract void LJ(Function1<? super T, Unit> function1);

    public final Object LIZLLL(Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Task.callInBackground(new ACallableS106S0200000_8(this, cancellableContinuationImpl, 0)).continueWith(new AContinuationS297S0200000_8(cancellableContinuationImpl, this, 0));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super T> r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.account.preload.Preloader$load$1
            if (r0 == 0) goto L2c
            r12 = r15
            com.ss.android.ugc.aweme.account.preload.Preloader$load$1 r12 = (com.ss.android.ugc.aweme.account.preload.Preloader$load$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2c
            int r2 = r2 - r1
            r12.label = r2
        L12:
            java.lang.Object r1 = r12.result
            java.lang.Object r13 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            java.lang.String r4 = "AccountPreloader"
            java.lang.String r9 = "1"
            java.lang.String r8 = "lo"
            java.lang.String r7 = "c.s.a.u.aw.ac.pre1.pre27"
            r11 = 2
            r10 = 1
            r3 = 0
            if (r0 == 0) goto L3e
            if (r0 == r10) goto L54
            if (r0 != r11) goto L36
            goto L32
        L2c:
            com.ss.android.ugc.aweme.account.preload.Preloader$load$1 r12 = new com.ss.android.ugc.aweme.account.preload.Preloader$load$1
            r12.<init>(r14, r15)
            goto L12
        L32:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L67 kotlinx.coroutines.TimeoutCancellationException -> L81
            return r1
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            long r1 = r14.LIZ()
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto L58
            r12.label = r10
            java.lang.Object r1 = r14.LIZLLL(r12)
            if (r1 != r13) goto L57
            return r13
        L54:
            kotlin.ResultKt.throwOnFailure(r1)
        L57:
            return r1
        L58:
            com.ss.android.ugc.aweme.account.preload.Preloader$load$2 r0 = new com.ss.android.ugc.aweme.account.preload.Preloader$load$2     // Catch: java.lang.Exception -> L67 kotlinx.coroutines.TimeoutCancellationException -> L81
            r0.<init>(r14, r3)     // Catch: java.lang.Exception -> L67 kotlinx.coroutines.TimeoutCancellationException -> L81
            r12.label = r11     // Catch: java.lang.Exception -> L67 kotlinx.coroutines.TimeoutCancellationException -> L81
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeout(r1, r0, r12)     // Catch: java.lang.Exception -> L67 kotlinx.coroutines.TimeoutCancellationException -> L81
            if (r1 != r13) goto L66
            return r13
        L66:
            return r1
        L67:
            r2 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r8, r0, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadAndStore exception with "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r4, r0)
            return r3
        L81:
            r2 = move-exception
            java.lang.String r0 = "kotlinx/coroutines/TimeoutCancellationException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r8, r0, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "timeout cancel with "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r4, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.preload.Preloader.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
