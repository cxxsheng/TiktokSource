package com.bytedance.im.core.client;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import java.util.List;

/* loaded from: classes37.dex */
public interface IStrangerHandler {
    void onAppendConversation(List<Conversation> list);

    void onDeleteConversation(String str);

    void onDeleteMessage(Conversation conversation, Message message);

    void onInitConversation(List<Conversation> list);

    void onLoadConversationFail(boolean z);

    void onNewMessage(Message message);

    void onTotalUnreadRefresh(int i);
}
