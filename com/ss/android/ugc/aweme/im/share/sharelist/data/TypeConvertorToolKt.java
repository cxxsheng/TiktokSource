package com.ss.android.ugc.aweme.im.share.sharelist.data;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TypeConvertorToolKt {
    public static final IMConversation LIZ(Conversation conversation) {
        String name;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo == null || (name = coreInfo.getName()) == null || name.length() == 0) {
            return null;
        }
        return ConversationExtKt.LLLF(conversation);
    }

    public static final IMContact LIZJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if (conversation.isSingleChat()) {
            return ConversationExtKt.LJIILIIL(conversation, "NewShareContactList-toIMUser");
        }
        return LIZ(conversation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(X.C560020Lr3 r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.service.model.IMContact> r8) {
        /*
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt$toIMContact$1
            if (r0 == 0) goto L78
            r6 = r8
            com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt$toIMContact$1 r6 = (com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt$toIMContact$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L78
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L2c
            if (r0 != r3) goto L7e
            kotlin.ResultKt.throwOnFailure(r1)
        L23:
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1
            if (r1 == 0) goto L2b
            com.ss.android.ugc.aweme.im.service.model.IMConversation r4 = LIZ(r1)
        L2b:
            return r4
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Integer r2 = r7.LIZIZ()
            int r1 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r2 == 0) goto L4e
            int r0 = r2.intValue()
            if (r0 != r1) goto L4e
            java.lang.String r0 = r7.LIZ()
            if (r0 != 0) goto L45
            java.lang.String r0 = ""
        L45:
            r6.label = r3
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt.LIZIZ(r0, r6)
            if (r1 != r5) goto L23
            return r5
        L4e:
            int r1 = com.bytedance.im.core.client.IMEnum.ConversationType.SINGLE_CHAT
            if (r2 == 0) goto L2b
            int r0 = r2.intValue()
            if (r0 != r1) goto L2b
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            java.lang.String r1 = r7.LIZLLL()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            java.lang.String r1 = r7.LIZJ()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            java.lang.String r1 = "NewShareContactList-toIMUser"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r0, r4)
            return r4
        L78:
            com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt$toIMContact$1 r6 = new com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt$toIMContact$1
            r6.<init>(r8)
            goto L12
        L7e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.TypeConvertorToolKt.LIZIZ(X.0Lr3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
