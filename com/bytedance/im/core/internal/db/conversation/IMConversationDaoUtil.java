package com.bytedance.im.core.internal.db.conversation;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationDaoUtil extends MultiInstanceBaseObject implements IIMConversationDaoUtil {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationDaoUtil(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.conversation.IIMConversationDaoUtil
    public final void updateConversationInfo(Conversation conversation, Message message, ConversationCoreInfo conversationCoreInfo, ConversationSettingInfo conversationSettingInfo, List<Message> list) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        conversation.setLastMessage(message);
        conversation.setCoreInfo(conversationCoreInfo);
        conversation.setSettingInfo(conversationSettingInfo);
        conversation.setUnreadSelfMentionedMessages(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.im.core.internal.db.conversation.IIMConversationDaoUtil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fillConversationWithFullInfo(com.bytedance.im.core.model.Conversation r9, com.bytedance.im.core.db.model.IMConversationBuildParams r10, java.util.List<java.lang.Long> r11, java.util.List<? extends com.bytedance.im.core.model.Member> r12, java.util.Map<java.lang.String, java.lang.String> r13, com.bytedance.im.core.model.Message r14) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.conversation.IMConversationDaoUtil.fillConversationWithFullInfo(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.db.model.IMConversationBuildParams, java.util.List, java.util.List, java.util.Map, com.bytedance.im.core.model.Message):void");
    }
}
