package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

/* loaded from: classes32.dex */
public final class CreateCradTaskKt {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.C1868540ycD r10, X.C1868280ybn r11, java.util.Map<java.lang.Object, java.lang.Object> r12, X.InterfaceC1868380ybx r13, kotlin.coroutines.Continuation<? super com.bytedance.ies.ugc.aweme.evil.Card> r14) {
        /*
            boolean r0 = r14 instanceof com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$1
            if (r0 == 0) goto L74
            r6 = r14
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$1 r6 = (com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 1
            if (r0 == 0) goto L3b
            if (r0 != r7) goto L7a
            long r0 = r6.J$0
            java.lang.Object r8 = r6.L$1
            java.lang.Object r10 = r6.L$0
            X.0ycD r10 = (X.C1868540ycD) r10
            kotlin.ResultKt.throwOnFailure(r2)
        L2a:
            X.0ycl r4 = r10.LJIIIZ
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "card_create_cost"
            r4.LIZLLL(r0, r1)
            return r8
        L3b:
            kotlin.ResultKt.throwOnFailure(r2)
            r4 = 0
            if (r11 == 0) goto L82
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r2 = r10.LJI
            if (r2 != 0) goto L51
            long r2 = java.lang.System.nanoTime()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r2)
        L51:
            java.lang.String r9 = r2.toString()
            com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine r2 = r10.LJFF
            java.util.Map<java.lang.String, java.lang.Object> r14 = r2.LIZJ
            com.bytedance.ies.ugc.aweme.evil.NativeCard r8 = new com.bytedance.ies.ugc.aweme.evil.NativeCard
            com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree r11 = (com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree) r11
            r8.<init>(r9, r10, r11, r12, r13, r14)
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$2 r2 = new com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$2
            r2.<init>(r10, r8, r4)
            r6.L$0 = r10
            r6.L$1 = r8
            r6.J$0 = r0
            r6.label = r7
            java.lang.Object r2 = r8.LJIIIIZZ(r6, r2)
            if (r2 != r5) goto L2a
            return r5
        L74:
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$1 r6 = new com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt$createCardTask$1
            r6.<init>(r14)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L82:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt.LIZ(X.0ycD, X.0ybn, java.util.Map, X.0ybx, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
