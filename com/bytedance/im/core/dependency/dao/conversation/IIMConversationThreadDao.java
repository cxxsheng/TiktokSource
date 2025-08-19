package com.bytedance.im.core.dependency.dao.conversation;

import com.bytedance.im.core.model.Conversation;
import java.util.List;

/* loaded from: classes37.dex */
public interface IIMConversationThreadDao {
    List<String> LJIIJ(long j);

    List<Conversation> LJJJJ(long j);

    boolean LJJJJJ(int i, String str);

    List<String> getUnreadThreadRootMsgUuidList(long j);
}
