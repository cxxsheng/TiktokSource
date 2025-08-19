package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import X.InterfaceC394340FRl;

/* loaded from: classes54.dex */
public final class FoldConversationFilter implements InterfaceC394340FRl {
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    @Override // X.InterfaceC394340FRl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter$filterOut$1
            if (r0 == 0) goto L83
            r6 = r9
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter$filterOut$1 r6 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter$filterOut$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L83
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 0
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L3b
            if (r0 == r2) goto L56
            if (r0 != r1) goto L89
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            com.bytedance.im.core.model.Conversation r5 = (com.bytedance.im.core.model.Conversation) r5
            if (r5 == 0) goto L32
            boolean r0 = r5.isFolded()
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L32:
            boolean r0 = X.C098S.LIZIZ(r3)
        L36:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L3b:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.im.service.model.IMConversation r8 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r8
            java.lang.String r1 = r8.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.label = r2
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r1, r6)
            if (r5 != r4) goto L59
            return r4
        L56:
            kotlin.ResultKt.throwOnFailure(r5)
        L59:
            com.bytedance.im.core.model.Conversation r5 = (com.bytedance.im.core.model.Conversation) r5
            if (r5 == 0) goto L65
            boolean r0 = r5.isFolded()
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L65:
            boolean r0 = X.C098S.LIZIZ(r3)
            goto L36
        L6a:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.im.service.model.IMUser r8 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r8
            java.lang.String r0 = r8.getUid()
            java.lang.String r0 = X.C1754620veT.LIZJ(r0)
            r6.label = r1
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r0, r6)
            if (r5 != r4) goto L26
            return r4
        L81:
            r0 = 0
            goto L36
        L83:
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter$filterOut$1 r6 = new com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter$filterOut$1
            r6.<init>(r7, r9)
            goto L12
        L89:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter.LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
