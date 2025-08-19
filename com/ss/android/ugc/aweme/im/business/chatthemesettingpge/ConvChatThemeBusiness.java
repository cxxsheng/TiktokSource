package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ConvChatThemeBusiness {
    public static final /* synthetic */ int LIZJ = 0;
    public final BatchUrlListUseCase LIZ;
    public final FetchThemeUseCase LIZIZ;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007e, code lost:
    
        if (r5.LIZJ > r4.LIZJ) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.bytedance.im.core.model.Conversation r8) throws java.lang.NumberFormatException {
        /*
            kotlin.Pair r2 = new kotlin.Pair
            r7 = 0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            r2.<init>(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            X.0LXn r5 = X.C552350Leg.LIZ(r8)
            if (r5 != 0) goto L34
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L34:
            X.0LXm r2 = X.C548790LXm.LIZ
            java.lang.String r1 = r8.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.getClass()
            X.0LXn r4 = X.C548790LXm.LIZ(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "localkey "
            r2.append(r0)
            r1 = 0
            if (r4 == 0) goto L97
            java.lang.String r0 = r4.LIZIZ()
        L58:
            r2.append(r0)
            java.lang.String r0 = " server key "
            r2.append(r0)
            java.lang.String r0 = r5.LIZIZ()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r3, r0, r1)
            if (r4 == 0) goto L81
            java.lang.String r1 = r5.LIZIZ
            java.lang.String r0 = r4.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8f
            int r1 = r5.LIZJ
            int r0 = r4.LIZJ
            if (r1 <= r0) goto L82
        L80:
            r6 = r7
        L81:
            r7 = 1
        L82:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L8f:
            int r1 = r5.LIZJ
            int r0 = r4.LIZJ
            if (r1 > r0) goto L80
            r7 = 1
            goto L80
        L97:
            r0 = r1
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness.LIZ(com.bytedance.im.core.model.Conversation):kotlin.Pair");
    }

    public ConvChatThemeBusiness(BatchUrlListUseCase batchUrlListUseCase, FetchThemeUseCase fetchThemeUseCase) {
        Intrinsics.checkNotNullParameter(batchUrlListUseCase, "batchUrlListUseCase");
        Intrinsics.checkNotNullParameter(fetchThemeUseCase, "fetchThemeUseCase");
        this.LIZ = batchUrlListUseCase;
        this.LIZIZ = fetchThemeUseCase;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.im.core.model.Conversation r9, java.lang.String r10, kotlin.coroutines.Continuation r11) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness.LIZIZ(com.bytedance.im.core.model.Conversation, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r9, int r10, boolean r11, com.bytedance.im.core.model.Conversation r12, kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme>> r13) throws java.lang.NumberFormatException {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness$fetchOrPutChatTheme$1
            if (r0 == 0) goto L81
            r4 = r13
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness$fetchOrPutChatTheme$1 r4 = (com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness$fetchOrPutChatTheme$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 3
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L2f
            if (r0 == r6) goto L9d
            if (r0 == r7) goto Lb5
            if (r0 != r5) goto L87
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        L2e:
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)
            r2 = 0
            if (r11 == 0) goto L71
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r5 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cache theme Key "
            r1.append(r0)
            r1.append(r9)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r5, r0, r2)
            X.0LYA r0 = X.C0LYA.a
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r1 = X.C0LYA.LIZIZ(r9)
            if (r1 == 0) goto La7
            java.lang.Integer r0 = r1.getThemeVersion()
            if (r0 == 0) goto L6f
            int r0 = r0.intValue()
        L64:
            if (r0 < r10) goto L8f
            java.lang.String r0 = "cache yes "
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r5, r0, r2)
            kotlin.Result.m1866constructorimpl(r1)
            return r1
        L6f:
            r0 = 0
            goto L64
        L71:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.CHAT_THEME
            java.lang.String r0 = "usecache false "
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r1, r0, r2)
            r4.label = r5
            java.lang.Object r0 = r8.LIZIZ(r12, r9, r4)
            if (r0 != r3) goto L2e
            return r3
        L81:
            com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness$fetchOrPutChatTheme$1 r4 = new com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness$fetchOrPutChatTheme$1
            r4.<init>(r8, r13)
            goto L12
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            java.lang.String r0 = "cache yes but server update "
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r5, r0, r2)
            r4.label = r6
            java.lang.Object r0 = r8.LIZIZ(r12, r9, r4)
            if (r0 != r3) goto La6
            return r3
        L9d:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        La6:
            return r0
        La7:
            java.lang.String r0 = "cache no "
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r5, r0, r2)
            r4.label = r7
            java.lang.Object r0 = r8.LIZIZ(r12, r9, r4)
            if (r0 != r3) goto Lbe
            return r3
        Lb5:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
        Lbe:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness.LIZJ(java.lang.String, int, boolean, com.bytedance.im.core.model.Conversation, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
