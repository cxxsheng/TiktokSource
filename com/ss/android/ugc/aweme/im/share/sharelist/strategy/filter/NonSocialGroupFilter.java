package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import X.InterfaceC394340FRl;

/* loaded from: classes54.dex */
public final class NonSocialGroupFilter implements InterfaceC394340FRl {
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    @Override // X.InterfaceC394340FRl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter$filterOut$1
            if (r0 == 0) goto L4b
            r4 = r7
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter$filterOut$1 r4 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter$filterOut$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L51
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            com.bytedance.im.core.model.Conversation r3 = (com.bytedance.im.core.model.Conversation) r3
            if (r3 == 0) goto L59
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJILLL(r3)
            r0 = r0 ^ 1
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.im.service.model.IMConversation r6 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r6
            if (r6 == 0) goto L59
            java.lang.String r0 = r6.getConversationId()
            if (r0 == 0) goto L59
            r4.label = r1
            java.lang.Object r3 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r0, r4)
            if (r3 != r2) goto L22
            return r2
        L4b:
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter$filterOut$1 r4 = new com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter$filterOut$1
            r4.<init>(r5, r7)
            goto L12
        L51:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L59:
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter.LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
