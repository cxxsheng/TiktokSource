package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

/* loaded from: classes32.dex */
public final class InitCardTaskKt {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.C1868540ycD r7, com.bytedance.ies.ugc.aweme.evil.Card r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt$initCallTask$1
            if (r0 == 0) goto L51
            r6 = r9
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt$initCallTask$1 r6 = (com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt$initCallTask$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L51
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r0 = 1
            if (r1 == 0) goto L3b
            if (r1 != r0) goto L57
            long r3 = r6.J$0
            java.lang.Object r7 = r6.L$0
            X.0ycD r7 = (X.C1868540ycD) r7
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            long r0 = android.os.SystemClock.elapsedRealtime()
            X.0ycl r2 = r7.LJIIIZ
            long r0 = r0 - r3
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "init_call_cost"
            r2.LIZLLL(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r5)
            if (r8 == 0) goto L5f
            long r3 = android.os.SystemClock.elapsedRealtime()
            r6.L$0 = r7
            r6.J$0 = r3
            r6.label = r0
            java.lang.Object r0 = r8.LJFF(r6)
            if (r0 != r2) goto L28
            return r2
        L51:
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt$initCallTask$1 r6 = new com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt$initCallTask$1
            r6.<init>(r9)
            goto L12
        L57:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.InitCardTaskKt.LIZ(X.0ycD, com.bytedance.ies.ugc.aweme.evil.Card, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
