package com.bytedance.ies.ugc.aweme.evil.pipeline;

import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes45.dex */
public final class CoroutineSync {
    public static final CoroutineSync LIZJ = new CoroutineSync();
    public static final ConcurrentHashMap<String, Deferred<?>> LIZ = new ConcurrentHashMap<>();
    public static final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object LIZ(java.lang.String r12, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super T> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$1
            if (r0 == 0) goto L81
            r3 = r14
            com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$1 r3 = (com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r9 = 2
            r0 = 1
            r7 = 0
            if (r1 == 0) goto L3e
            if (r1 == r0) goto L2e
            if (r1 != r9) goto L87
            java.lang.Object r12 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Deferred<?>> r0 = com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync.LIZ
            r0.remove(r12)
            return r5
        L2e:
            java.lang.Object r2 = r3.L$2
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            java.lang.Object r13 = r3.L$1
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            java.lang.Object r12 = r3.L$0
            java.lang.String r12 = (java.lang.String) r12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L52
        L3e:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.sync.Mutex r2 = com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync.LIZIZ
            r3.L$0 = r12
            r3.L$1 = r13
            r3.L$2 = r2
            r3.label = r0
            java.lang.Object r0 = r2.lock(r7, r3)
            if (r0 != r4) goto L52
            return r4
        L52:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Deferred<?>> r1 = com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync.LIZ     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r0 = r1.get(r12)     // Catch: java.lang.Throwable -> L8f
            kotlinx.coroutines.Deferred r0 = (kotlinx.coroutines.Deferred) r0     // Catch: java.lang.Throwable -> L8f
            if (r0 != 0) goto L6f
            kotlinx.coroutines.GlobalScope r5 = kotlinx.coroutines.GlobalScope.INSTANCE     // Catch: java.lang.Throwable -> L8f
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()     // Catch: java.lang.Throwable -> L8f
            com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$$inlined$withLock$lambda$1 r8 = new com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$$inlined$withLock$lambda$1     // Catch: java.lang.Throwable -> L8f
            r8.<init>(r7, r12, r13)     // Catch: java.lang.Throwable -> L8f
            r10 = r7
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8f
            r1.put(r12, r0)     // Catch: java.lang.Throwable -> L8f
        L6f:
            r2.unlock(r7)
            r3.L$0 = r12
            r3.L$1 = r7
            r3.L$2 = r7
            r3.label = r9
            java.lang.Object r5 = r0.await(r3)
            if (r5 != r4) goto L28
            return r4
        L81:
            com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$1 r3 = new com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync$withKey$1
            r3.<init>(r11, r14)
            goto L12
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            r0 = move-exception
            r2.unlock(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.CoroutineSync.LIZ(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
