package com.bytedance.im.core.stranger;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.StrangerConversation;

/* loaded from: classes37.dex */
public interface IStrangerUtil {
    Conversation convertStrangerConversation(int i, StrangerConversation strangerConversation);

    void updateConversationWithExt(Conversation conversation, StrangerConversation strangerConversation);

    void updateConversationWithLastMsg(Conversation conversation, Message message);
}
