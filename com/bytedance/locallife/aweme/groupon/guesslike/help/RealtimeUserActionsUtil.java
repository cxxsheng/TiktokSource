package com.bytedance.locallife.aweme.groupon.guesslike.help;

/* loaded from: classes17.dex */
public final class RealtimeUserActionsUtil {
    public static final RealtimeUserActionsUtil LIZ = new RealtimeUserActionsUtil();

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.Map<java.lang.String, java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$appendTo$1
            if (r0 == 0) goto L4e
            r5 = r8
            com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$appendTo$1 r5 = (com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$appendTo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2e
            if (r0 != r2) goto L54
            java.lang.Object r1 = r5.L$1
            java.lang.Object r7 = r5.L$0
            java.util.Map r7 = (java.util.Map) r7
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            r7.put(r1, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.String r0 = "enter_from"
            java.lang.Object r0 = r7.get(r0)
            if (r0 == 0) goto L4c
            java.lang.String r0 = r0.toString()
        L3d:
            r5.L$0 = r7
            java.lang.String r1 = "realtime_user_actions"
            r5.L$1 = r1
            r5.label = r2
            java.lang.Object r4 = r6.LIZIZ(r0, r5)
            if (r4 != r3) goto L28
            return r3
        L4c:
            r0 = 0
            goto L3d
        L4e:
            com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$appendTo$1 r5 = new com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$appendTo$1
            r5.<init>(r6, r8)
            goto L12
        L54:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil.LIZ(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r12, kotlin.coroutines.Continuation<? super java.lang.String> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$collectFor$1
            if (r0 == 0) goto La7
            r2 = r13
            com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$collectFor$1 r2 = (com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$collectFor$1) r2
            int r3 = r2.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto La7
            int r3 = r3 - r1
            r2.label = r3
        L12:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            r5 = 1
            if (r0 == 0) goto L27
            if (r0 != r5) goto Lae
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            if (r1 != 0) goto L26
        L24:
            java.lang.String r1 = ""
        L26:
            return r1
        L27:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.locallife.aweme.groupon.guesslike.help.GuessLikeRealtimeUserActionsSetting r0 = com.bytedance.locallife.aweme.groupon.guesslike.help.GuessLikeRealtimeUserActionsSetting.LIZ
            r0.getClass()
            kotlin.Lazy r1 = com.bytedance.locallife.aweme.groupon.guesslike.help.GuessLikeRealtimeUserActionsSetting.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.02Iy r0 = (X.C608902Iy) r0
            if (r0 == 0) goto L24
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L24
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r12)
            if (r0 != r5) goto L24
            r2.L$0 = r12
            r2.label = r5
            kotlinx.coroutines.CancellableContinuationImpl r4 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r2)
            r4.<init>(r0, r5)
            r4.initCancellability()
            X.1IsM r0 = X.C2401111IsM.LIZIZ
            X.0bUB r0 = r0.LJIIL()
            X.13DW r5 = r0.getFeatureCenter()
            X.0Jic r6 = new X.0Jic
            r6.<init>()
            java.lang.Object r0 = r1.getValue()
            X.02Iy r0 = (X.C608902Iy) r0
            if (r0 == 0) goto L80
            java.util.HashMap r0 = r0.LIZIZ()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.get(r12)
            X.02Iz r0 = (X.C609002Iz) r0
            if (r0 == 0) goto L80
            java.lang.String r7 = r0.LIZ()
            if (r7 != 0) goto L82
        L80:
            java.lang.String r7 = "groupon_feed"
        L82:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "guess_like_"
            r1.append(r0)
            r1.append(r12)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9 = 0
            r10 = r9
            r5.LIZ(r6, r7, r8, r9, r10)
            java.lang.Object r1 = r4.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto La4
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r2)
        La4:
            if (r1 != r3) goto L22
            return r3
        La7:
            com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$collectFor$1 r2 = new com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil$collectFor$1
            r2.<init>(r11, r13)
            goto L12
        Lae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.help.RealtimeUserActionsUtil.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
