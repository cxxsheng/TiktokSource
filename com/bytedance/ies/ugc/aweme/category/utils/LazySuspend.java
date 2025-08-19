package com.bytedance.ies.ugc.aweme.category.utils;

import X.C2330201G3b;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes47.dex */
public final class LazySuspend<T> {
    public final Function1<Continuation<? super T>, Object> LIZ;
    public volatile Object LIZIZ;
    public final Mutex LIZJ;

    public final String toString() {
        if (this.LIZIZ != C2330201G3b.LIZ) {
            return String.valueOf(this.LIZIZ);
        }
        return "Lazy value not initialized yet.";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazySuspend(Function1<? super Continuation<? super T>, ? extends Object> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = initializer;
        this.LIZIZ = C2330201G3b.LIZ;
        this.LIZJ = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super T> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.category.utils.LazySuspend$invoke$1
            if (r0 == 0) goto L2c
            r6 = r9
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend$invoke$1 r6 = (com.bytedance.ies.ugc.aweme.category.utils.LazySuspend$invoke$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2c
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r0 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r5 = 2
            r2 = 1
            r4 = 0
            if (r1 == 0) goto L46
            if (r1 == r2) goto L3a
            if (r1 != r5) goto L32
            java.lang.Object r3 = r6.L$1
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r2 = r6.L$0
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend r2 = (com.bytedance.ies.ugc.aweme.category.utils.LazySuspend) r2
            goto L79
        L2c:
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend$invoke$1 r6 = new com.bytedance.ies.ugc.aweme.category.utils.LazySuspend$invoke$1
            r6.<init>(r8, r9)
            goto L12
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            java.lang.Object r3 = r6.L$1
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r2 = r6.L$0
            com.bytedance.ies.ugc.aweme.category.utils.LazySuspend r2 = (com.bytedance.ies.ugc.aweme.category.utils.LazySuspend) r2
            kotlin.ResultKt.throwOnFailure(r0)
            goto L60
        L46:
            kotlin.ResultKt.throwOnFailure(r0)
            java.lang.Object r1 = r8.LIZIZ
            X.1G3b r0 = X.C2330201G3b.LIZ
            if (r1 == r0) goto L50
            return r1
        L50:
            kotlinx.coroutines.sync.Mutex r3 = r8.LIZJ
            r6.L$0 = r8
            r6.L$1 = r3
            r6.label = r2
            java.lang.Object r0 = r3.lock(r4, r6)
            if (r0 != r7) goto L5f
            return r7
        L5f:
            r2 = r8
        L60:
            java.lang.Object r1 = r2.LIZIZ     // Catch: java.lang.Throwable -> L84
            X.1G3b r0 = X.C2330201G3b.LIZ     // Catch: java.lang.Throwable -> L84
            if (r1 == r0) goto L6a
            r3.unlock(r4)
            return r1
        L6a:
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super T>, java.lang.Object> r0 = r2.LIZ     // Catch: java.lang.Throwable -> L84
            r6.L$0 = r2     // Catch: java.lang.Throwable -> L84
            r6.L$1 = r3     // Catch: java.lang.Throwable -> L84
            r6.label = r5     // Catch: java.lang.Throwable -> L84
            java.lang.Object r0 = r0.invoke(r6)     // Catch: java.lang.Throwable -> L84
            if (r0 != r7) goto L7c
            return r7
        L79:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L82
        L7c:
            r2.LIZIZ = r0     // Catch: java.lang.Throwable -> L82
            r3.unlock(r4)
            return r0
        L82:
            r0 = move-exception
            goto L85
        L84:
            r0 = move-exception
        L85:
            r3.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.LazySuspend.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
