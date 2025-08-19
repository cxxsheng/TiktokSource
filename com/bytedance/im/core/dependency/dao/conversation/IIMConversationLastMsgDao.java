package com.bytedance.im.core.dependency.dao.conversation;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;

/* loaded from: classes37.dex */
public interface IIMConversationLastMsgDao {
    void deleteConversationLastHintMsgUuid();

    void deleteConversationsLastShowMsgUuid();

    void updateConversationLastHintMsgUuid(String str, String str2);

    void updateConversationLastMsgCreateTime(Conversation conversation, Message message);

    void updateConversationLastShowMsgUuid(Conversation conversation, Message message);

    void updateConversationOrderTimestamp(String str, long j);

    boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3);

    boolean updateLastMsgToConversation(Message message);
}
