package com.bytedance.im.core.dependency.dao.conversation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationIntegrityDao {
    List<String> batchGetConversationIdFromUidSync(List<String> list);

    ArrayList<Long> getAllConversaionShortId(int i);

    List<String> getAllConversationId();

    List<String> getAllConversationId(boolean z, int i);

    Map<String, Integer> getAllConversationIdMap();

    String getConversationIdFromUidSync(String str);

    Map<String, Long> getConversationIds(int i);
}
