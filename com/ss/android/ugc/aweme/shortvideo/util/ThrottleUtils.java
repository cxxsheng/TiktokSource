package com.ss.android.ugc.aweme.shortvideo.util;

/* loaded from: classes17.dex */
public final class ThrottleUtils {
    public static final ThrottleUtils LIZ = new ThrottleUtils();
    public static volatile long LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object LIZ(long r13, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r15, kotlin.coroutines.Continuation<? super T> r16) {
        /*
            r12 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils$throttleLast$1
            if (r0 == 0) goto L58
            r10 = r3
            com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils$throttleLast$1 r10 = (com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils$throttleLast$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L58
            int r2 = r2 - r1
            r10.label = r2
        L14:
            java.lang.Object r1 = r10.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r8 = 0
            r7 = 2
            r11 = 1
            if (r0 == 0) goto L29
            if (r0 == r11) goto L46
            if (r0 != r7) goto L5e
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            long r5 = java.lang.System.currentTimeMillis()
            long r3 = com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils.LIZIZ
            long r1 = r5 - r3
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 >= 0) goto L39
            return r8
        L39:
            com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils.LIZIZ = r5
            r10.L$0 = r15
            r10.label = r11
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r13, r10)
            if (r0 != r9) goto L4d
            return r9
        L46:
            java.lang.Object r15 = r10.L$0
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            kotlin.ResultKt.throwOnFailure(r1)
        L4d:
            r10.L$0 = r8
            r10.label = r7
            java.lang.Object r1 = r15.invoke(r10)
            if (r1 != r9) goto L28
            return r9
        L58:
            com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils$throttleLast$1 r10 = new com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils$throttleLast$1
            r10.<init>(r12, r3)
            goto L14
        L5e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils.LIZ(long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
