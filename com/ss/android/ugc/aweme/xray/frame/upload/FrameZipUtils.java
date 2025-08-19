package com.ss.android.ugc.aweme.xray.frame.upload;

/* loaded from: classes11.dex */
public final class FrameZipUtils {
    public static final FrameZipUtils LIZ = new FrameZipUtils();
    public static String LIZIZ = "";
    public static String LIZJ = "";

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<java.lang.String> r11, kotlin.coroutines.Continuation<? super java.lang.String> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils$zipFrameLocalBachDirFile$1
            if (r0 == 0) goto La4
            r6 = r12
            com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils$zipFrameLocalBachDirFile$1 r6 = (com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils$zipFrameLocalBachDirFile$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La4
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r0 = 1
            if (r1 == 0) goto L2d
            if (r1 != r0) goto Lab
            java.lang.Object r5 = r6.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = X.C0HQ2.LIZ(r5, r2)
            return r0
        L2d:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.String r5 = com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils.LIZJ
            r6.L$0 = r5
            r6.label = r0
            kotlin.coroutines.SafeContinuation r4 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r6)
            r4.<init>(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L60
            kotlin.Result.m1866constructorimpl(r1)
            r4.resumeWith(r1)
        L50:
            java.lang.Object r2 = r4.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L5d
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L5d:
            if (r2 != r7) goto L26
            return r7
        L60:
            X.0TuK r8 = new X.0TuK
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            Y.ACallableS405S0100000_18 r1 = new Y.ACallableS405S0100000_18
            r0 = 20
            r1.<init>(r11, r0)
            bolts.Task r0 = bolts.Task.callInBackground(r1)
            java.lang.String r2 = "callInBackground(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r9.add(r0)
            Y.ACallableS405S0100000_18 r1 = new Y.ACallableS405S0100000_18
            r0 = 21
            r1.<init>(r11, r0)
            bolts.Task r0 = bolts.Task.callInBackground(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r9.add(r0)
            bolts.Task r2 = bolts.Task.whenAllResult(r9)
            Y.AContinuationS304S0200000_18 r1 = new Y.AContinuationS304S0200000_18
            r0 = 20
            r1.<init>(r8, r3, r0)
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR
            r2.continueWith(r1, r0)
            goto L50
        La4:
            com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils$zipFrameLocalBachDirFile$1 r6 = new com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils$zipFrameLocalBachDirFile$1
            r6.<init>(r10, r12)
            goto L12
        Lab:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils.LIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
