package com.bytedance.im.core.dependency.dao.conversation;

import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.Conversation;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationUnreadDao {
    List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer);

    List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams);

    List LLLLIILLL(int i, long j, String str);

    List<Conversation> batchGetUnreadConversationListSync();

    void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map);

    long computeUnreadCount(Conversation conversation);

    long computeUnreadCount(String str);

    Map<String, UnReadCountInfo> getBizUnreadCount();

    long getConversationUnreadCount(String str);

    long getTotalUnreadCount(int i);

    List<Conversation> getUnReadConversationList();

    List<Conversation> getUnreadConversations(long j, int i);

    void updateConversationBizUnreadCount(String str, long j);

    void updateConversationUnreadDemoteTime(String str, long j);
}
