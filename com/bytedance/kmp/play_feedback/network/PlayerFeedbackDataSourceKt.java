package com.bytedance.kmp.play_feedback.network;

/* loaded from: classes54.dex */
public final class PlayerFeedbackDataSourceKt {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(int r8, kotlin.coroutines.Continuation<? super com.bytedance.kmp.play_feedback.model.VideoHistoryResp> r9) {
        /*
            boolean r0 = r9 instanceof com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$1
            if (r0 == 0) goto L57
            r7 = r9
            com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$1 r7 = (com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L23
            if (r0 != r5) goto L5d
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            return r1
        L23:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r1 = "count"
            java.lang.String r0 = java.lang.String.valueOf(r8)
            r4.put(r1, r0)
            java.lang.String r0 = "max_cursor"
            java.lang.String r1 = "0"
            r4.put(r0, r1)
            java.lang.String r0 = "min_cursor"
            r4.put(r0, r1)
            com.bytedance.kmp.network.KmpNetworkManager r0 = com.bytedance.kmp.network.KmpNetworkManager.LIZ
            kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$$inlined$get$default$1 r2 = new com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$$inlined$get$default$1
            java.lang.String r1 = "https://aweme.snssdk.com/aweme/v1/view/history/list/"
            r0 = 0
            r2.<init>(r4, r1, r0, r0)
            r7.label = r5
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r7)
            if (r1 != r6) goto L22
            return r6
        L57:
            com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$1 r7 = new com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt$getVideoHistory$1
            r7.<init>(r9)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt.LIZ(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.util.List<com.bytedance.kmp.play_feedback.model.UploadImageResponse> r14, kotlin.coroutines.Continuation<? super com.bytedance.kmp.play_feedback.model.FeedbackResp> r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.play_feedback.network.PlayerFeedbackDataSourceKt.LIZIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
