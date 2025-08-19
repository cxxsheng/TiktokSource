package com.bytedance.im.core.dependency.dao.conversation;

import android.util.Pair;
import com.bytedance.im.core.model.Conversation;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMConversationOpDao {
    boolean dissolveConversation(String str);

    List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2);

    Map<String, Pair<Long, Integer>> getTopConversation(int i);

    boolean leaveConversation(String str);

    boolean regulateSortOrder(Conversation conversation);

    boolean removeAllTargetLocalExt(List<String> list);

    boolean setConversationDisplayed(String str, int i);

    boolean setConversationHasMore(String str, boolean z);

    boolean setConversationNoMore(String str);

    boolean setConversationTime(String str, long j);

    boolean updateConversationLocalExt(Conversation conversation);

    boolean updateConversationSortOrder();

    boolean updateConversationSortOrder(Conversation conversation);

    boolean updateConversationSortOrder(String str, long j);

    boolean updateConversationTicket(String str, String str2);

    boolean updateDraft(String str, String str2, long j);

    boolean updateLocalExt(String str, Map<String, String> map);

    boolean updateSubConversationShortId(String str, long j);
}
