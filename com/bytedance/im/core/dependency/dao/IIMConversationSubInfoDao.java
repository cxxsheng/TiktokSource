package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.ConversationSubInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationSubInfoDao {
    boolean delete(long j);

    void deleteAll();

    boolean deleteByParentConversationId(String str);

    void deleteClosedSubConv();

    ConversationSubInfo get(long j);

    List<ConversationSubInfo> getConversationSubInfoByParentConversationId(String str);

    String getCreator();

    Map<String, ConversationSubInfo> getSubInfoMap(List<Long> list);

    boolean insertOrUpdate(ConversationSubInfo conversationSubInfo);
}
