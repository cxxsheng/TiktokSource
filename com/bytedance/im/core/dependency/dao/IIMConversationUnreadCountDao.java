package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationUnreadCountDao {
    boolean LJJJJIZL(Conversation conversation);

    void buildBatchConvUnreadCountInfo(ICursor iCursor, Map<String, ConversationUnreadCountInfo> map);

    void buildSingleConvUnreadCountInfo(ICursor iCursor, ConversationUnreadCountInfo conversationUnreadCountInfo);

    boolean clearTableData();

    boolean deleteUnreadCount(String str);

    String getCreator();

    String[] getIndexCreator();

    ConversationUnreadCountInfo.ConversationUnreadCount queryUnreadCountByCidAndType(String str, ConversationUnreadCountInfo.ConversationUnreadCountType conversationUnreadCountType);

    ConversationUnreadCountInfo queryUnreadCountInfoByCid(String str);

    Map<String, ConversationUnreadCountInfo> queryUnreadCountInfoByCidList(List<String> list);
}
