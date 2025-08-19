package com.bytedance.im.core.dependency.dao.conversation;

import com.bytedance.im.core.model.Conversation;

/* loaded from: classes37.dex */
public interface IIMConversationIndexDao {
    long getConversationMinIndex(String str);

    long getConversationReadIndex(String str);

    boolean updateConversationMinIndex(String str, long j, long j2);

    boolean updateConversationMinIndexAndLocalExt(Conversation conversation);

    boolean updateConversationRead(Conversation conversation);
}
