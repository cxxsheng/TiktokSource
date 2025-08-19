package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import X.InterfaceC394340FRl;

/* loaded from: classes54.dex */
public final class InvalidGroupFilter implements InterfaceC394340FRl {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    @Override // X.InterfaceC394340FRl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter$filterOut$1
            if (r0 == 0) goto L50
            r4 = r7
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter$filterOut$1 r4 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter$filterOut$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L56
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0y6W r0 = r0.LIZJ()
            boolean r0 = r0.LJIIJ(r1)
        L2e:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.im.service.model.IMConversation r6 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r6
            java.lang.String r1 = r6.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.label = r2
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r1, r4)
            if (r1 != r3) goto L22
            return r3
        L4e:
            r0 = 0
            goto L2e
        L50:
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter$filterOut$1 r4 = new com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter$filterOut$1
            r4.<init>(r5, r7)
            goto L12
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter.LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
