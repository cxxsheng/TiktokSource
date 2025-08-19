package com.bytedance.im.core.dependency.dao.conversation;

import android.util.Pair;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.QueryConversationResultBean;
import java.util.List;
import java.util.Set;

/* loaded from: classes37.dex */
public interface IIMConversationCommonDao {
    int LIZLLL();

    Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i);

    List<Conversation> LJIJJLI(Set<Long> set);

    boolean LJJ(boolean z);

    boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam);

    boolean LJJJJLI(Conversation conversation);

    boolean delete(List<String> list);

    boolean deleteConversation(String str);

    List<Conversation> getAllConversationByInboxType(int i, boolean z);

    List<Conversation> getAllConversationBySortOrder(long j);

    List<Conversation> getAllFoldConversations();

    List<Conversation> getAllRemainConversation();

    List<Conversation> getAllRemainConversation(boolean z);

    Conversation getConversation(long j);

    Conversation getConversation(long j, boolean z, boolean z2);

    Conversation getConversation(String str);

    Conversation getConversation(String str, boolean z);

    Conversation getConversation(String str, boolean z, boolean z2);

    List<Conversation> getConversationBelowSortOrder(long j, long j2, int i);

    List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z);

    Conversation getConversationByShortId(long j);

    Conversation getConversationByShortId(long j, boolean z);

    List<Conversation> getConversationBySortOrder(long j);

    List<Conversation> getConversationBySortOrderByType(int[] iArr, long j);

    QueryConversationResultBean getConversationFromIdListAsync(List<String> list, long j, int i);

    List<Conversation> getConversationLimit(int i);

    List<Conversation> getConversationRange(int i, int i2);

    List<Conversation> getFriendConversationWithParm(ConversationInitParam conversationInitParam);

    List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2);

    QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i);

    Conversation getLatestSingleConversation();

    List<String> getLeakConvIdList(List<String> list);

    List<Conversation> getMuteConversations(long j, long j2, int i);

    boolean hasLocalConversation(String str);

    boolean insertConversation(Conversation conversation);

    boolean insertOrUpdateConversation(Conversation conversation);

    boolean markDeleteConversation(String str);

    boolean markSoftDeleteConversation(Conversation conversation);

    boolean softDeleteConversation(String str);

    boolean updateConversation(Conversation conversation);

    boolean updateConversation(Conversation conversation, boolean z);

    boolean updateConversation(List<Conversation> list);
}
