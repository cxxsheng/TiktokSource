package com.ss.android.ugc.aweme.flux.utils;

import java.util.Set;

/* loaded from: classes13.dex */
public final class ComponentEventQueue {
    public Set<String> LIZ;
    public Set<String> LIZIZ;
    public Set<String> LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r10, kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue$process$1
            if (r0 == 0) goto L9e
            r5 = r12
            com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue$process$1 r5 = (com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue$process$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 3
            r7 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3c
            if (r0 == r2) goto L2c
            if (r0 == r7) goto L78
            if (r0 != r6) goto La5
            kotlin.ResultKt.throwOnFailure(r1)
        L29:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2c:
            java.lang.Object r11 = r5.L$2
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r10 = r5.L$1
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue r2 = (com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L5d
        L3c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.Set<java.lang.String> r1 = r8.LIZ
            if (r1 == 0) goto L5a
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5a
            r5.L$0 = r8
            r5.L$1 = r10
            r5.L$2 = r11
            r5.label = r2
            java.lang.Object r0 = r9.invoke(r1, r5)
            if (r0 != r4) goto L5c
            return r4
        L5a:
            r2 = r8
            goto L5d
        L5c:
            r2 = r8
        L5d:
            java.util.Set<java.lang.String> r1 = r2.LIZIZ
            if (r1 == 0) goto L83
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L83
            r5.L$0 = r2
            r5.L$1 = r11
            r5.L$2 = r3
            r5.label = r7
            java.lang.Object r0 = r10.invoke(r1, r5)
            if (r0 != r4) goto L83
            return r4
        L78:
            java.lang.Object r11 = r5.L$1
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue r2 = (com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L83:
            java.util.Set<java.lang.String> r1 = r2.LIZJ
            if (r1 == 0) goto L29
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L29
            r5.L$0 = r3
            r5.L$1 = r3
            r5.L$2 = r3
            r5.label = r6
            java.lang.Object r0 = r11.invoke(r1, r5)
            if (r0 != r4) goto L29
            return r4
        L9e:
            com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue$process$1 r5 = new com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue$process$1
            r5.<init>(r8, r12)
            goto L12
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.utils.ComponentEventQueue.LIZ(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
