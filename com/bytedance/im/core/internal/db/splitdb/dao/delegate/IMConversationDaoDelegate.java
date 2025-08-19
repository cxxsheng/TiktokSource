package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20391414jt;
import android.util.Pair;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationDaoDelegate extends BaseDaoDelegate implements InterfaceC20391414jt {

    public static final class Companion {
    }

    static {
        new Companion();
        int i = IMEnum.ConversationType.SINGLE_CHAT;
    }

    @Override // X.InterfaceC20391414jt
    public final void LLLL() {
        l3().deleteConversationLastHintMsgUuid();
    }

    @Override // X.InterfaceC20391414jt
    public final int LIZLLL() {
        return l3().LIZLLL();
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJLI() {
        List<Conversation> allFoldConversations = l3().getAllFoldConversations();
        if (allFoldConversations == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allFoldConversations;
    }

    @Override // X.InterfaceC20391414jt
    public final int LLJIJIL() {
        return l3().LJJJLZIJ();
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LLZZZIL() {
        List<Conversation> unReadConversationList = l3().getUnReadConversationList();
        if (unReadConversationList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return unReadConversationList;
    }

    @Override // X.InterfaceC20391414jt
    public final Map<String, Integer> getAllConversationIdMap() {
        Map<String, Integer> allConversationIdMap = l3().getAllConversationIdMap();
        if (allConversationIdMap == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return allConversationIdMap;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getAllRemainConversation() {
        List<Conversation> allRemainConversation = l3().getAllRemainConversation();
        Intrinsics.checkNotNullExpressionValue(allRemainConversation, "getAllRemainConversation(...)");
        return allRemainConversation;
    }

    @Override // X.InterfaceC20391414jt
    public final Map<String, UnReadCountInfo> getBizUnreadCount() {
        Map<String, UnReadCountInfo> bizUnreadCount = l3().getBizUnreadCount();
        if (bizUnreadCount == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return bizUnreadCount;
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLatestConsultBoxConversation() {
        return l3().getLatestConsultBoxConversation();
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLatestSingleConversation() {
        return l3().getLatestSingleConversation();
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLatestUserBoxConversation() {
        return l3().getLatestUserBoxConversation();
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> l1() {
        List<Conversation> unReadStrangerBoxConversationList = l3().getUnReadStrangerBoxConversationList();
        if (unReadStrangerBoxConversationList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return unReadStrangerBoxConversationList;
    }

    @Override // X.InterfaceC20391414jt
    public final long mayTrimStranger() {
        return l3().mayTrimStranger();
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getAllConversationId() {
        List<String> allConversationId = l3().getAllConversationId();
        if (allConversationId == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allConversationId;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationSortOrder() {
        return l3().updateConversationSortOrder();
    }

    @Override // X.InterfaceC20391414jt
    public final void LJIIZILJ(Conversation conversation) {
        l3().LJIIZILJ(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map) {
        l3().batchUpdateConversationBizUnreadCount(map);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversation(Conversation conversation) {
        return updateConversation(conversation, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> LJIIJ(long j) {
        return l3().LJIIJ(j);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJ(boolean z) {
        return l3().LJJ(z);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJJJ(long j) {
        return l3().LJJJJ(j);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJJJLI(Conversation conversation) {
        return l3().LJJJJLI(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams) {
        List listLJJJLIIL = l3().LJJJLIIL(iMConversationBuildParams);
        Intrinsics.checkNotNullExpressionValue(listLJJJLIIL, "consumeAllUnreadConversation(...)");
        return listLJJJLIIL;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJLJJI(String str) {
        return l3().transferStrangerConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final long computeUnreadCount(Conversation conversation) {
        return l3().computeUnreadCount(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final void delete(List<String> delConIDList) {
        Intrinsics.checkNotNullParameter(delConIDList, "delConIDList");
        l3().delete(delConIDList);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean deleteAllStranger(int i) {
        return l3().deleteAllStranger(0);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean deleteConversation(String str) {
        return l3().deleteConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean dissolveConversation(String str) {
        return l3().dissolveConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBySortOrder(long j) {
        List<Conversation> conversationBySortOrder = l3().getConversationBySortOrder(j);
        if (conversationBySortOrder == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return conversationBySortOrder;
    }

    @Override // X.InterfaceC20391414jt
    public final long getConversationMinIndex(String str) {
        return l3().getConversationMinIndex(str);
    }

    @Override // X.InterfaceC20391414jt
    public final long getConversationReadIndex(String str) {
        return l3().getConversationReadIndex(str);
    }

    @Override // X.InterfaceC20391414jt
    public final long getConversationUnreadCount(String str) {
        return l3().getConversationUnreadCount(str);
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLastUnreadConversationByTargetLabel(List<String> list) {
        return l3().getLastUnreadConversationByTargetLabel(list);
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getLeakConvIdList(List<String> list) {
        List<String> leakConvIdList = l3().getLeakConvIdList(list);
        Intrinsics.checkNotNullExpressionValue(leakConvIdList, "getLeakConvIdList(...)");
        return leakConvIdList;
    }

    @Override // X.InterfaceC20391414jt
    public final StrangerBox getStrangerBox(int i) {
        return l3().getStrangerBox(0);
    }

    @Override // X.InterfaceC20391414jt
    public final Map<String, Pair<Long, Integer>> getTopConversation(int i) {
        Map<String, Pair<Long, Integer>> topConversation = l3().getTopConversation(i);
        if (topConversation == null) {
            return new LinkedHashMap();
        }
        return topConversation;
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getUnreadThreadRootMsgUuidList(long j) {
        return l3().getUnreadThreadRootMsgUuidList(j);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean hasLocalConversation(String str) {
        return l3().hasLocalConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean insertConversation(Conversation conversation) {
        return l3().insertConversation(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean insertOrUpdateConversation(Conversation conversation) {
        return l3().insertOrUpdateConversation(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean leaveConversation(String str) {
        return l3().leaveConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean markDeleteConversation(String str) {
        return l3().markDeleteConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean markSoftDeleteConversation(Conversation conversation) {
        return l3().markSoftDeleteConversation(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final void markStrangerRead(int i) {
        l3().markStrangerRead(0);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean regulateSortOrder(Conversation conversation) {
        return l3().regulateSortOrder(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean removeAllTargetLocalExt(List<String> list) {
        return l3().removeAllTargetLocalExt(list);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Long> s2(int i) {
        ArrayList<Long> allConversaionShortId = l3().getAllConversaionShortId(i);
        if (allConversaionShortId == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allConversaionShortId;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean softDeleteConversation(String str) {
        return l3().softDeleteConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationLocalExt(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return l3().updateConversationLocalExt(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationMinIndexAndLocalExt(Conversation conversation) {
        return l3().updateConversationMinIndexAndLocalExt(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationRead(Conversation conversation) {
        return l3().updateConversationRead(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationSortOrder(Conversation conversation) {
        return l3().updateConversationSortOrder(conversation);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateLastMsgToConversation(Message message) {
        return l3().updateLastMsgToConversation(message);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJIJJLI(Set<Long> uidSet) {
        Intrinsics.checkNotNullParameter(uidSet, "uidSet");
        List<Conversation> listLJIJJLI = l3().LJIJJLI(uidSet);
        Intrinsics.checkNotNullExpressionValue(listLJIJJLI, "getGroupByUidOnlyInclude(...)");
        return listLJIJJLI;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> S0(ConversationInitParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        List<Conversation> friendConversationWithParm = l3().getFriendConversationWithParm(param);
        if (friendConversationWithParm == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return friendConversationWithParm;
    }

    @Override // X.InterfaceC20391414jt
    public final void s(List<? extends Conversation> list) {
        ArrayList<Conversation> arrayList;
        IIMConversationDao iIMConversationDaoL3 = l3();
        if (list != null) {
            arrayList = new ArrayList<>(list);
        } else {
            arrayList = new ArrayList<>();
        }
        iIMConversationDaoL3.batchUpdateConversationLabel(arrayList);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversation(List<? extends Conversation> list) {
        return l3().updateConversation((List<Conversation>) list);
    }

    @Override // X.InterfaceC20391414jt
    public final long C(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        long jL = getAspectWrapper().l(conversation, "IMConversationDaoDelegate.generateConversationSortOrder");
        if (jL <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sortOrder abnormal: ");
            sb.append(jL);
            logi(StringBuilderCache.release(sb));
        }
        conversation.setSortOrder(jL);
        return jL;
    }

    @Override // X.InterfaceC20391414jt
    public final int W1(List<? extends Set<String>> list) {
        HashSet hashSet;
        IIMConversationDao iIMConversationDaoL3 = l3();
        ArrayList<HashSet<String>> arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Set<String> set : list) {
                if (set != null) {
                    hashSet = new HashSet(set);
                } else {
                    hashSet = null;
                }
                arrayList2.add(hashSet);
            }
            arrayList = new ArrayList<>(arrayList2);
        }
        return iIMConversationDaoL3.getLabeledConversationCount(arrayList);
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(long j) {
        return l3().getConversation(j);
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(String str) {
        return l3().getConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final void LLZIL(long j, String str) {
        l3().updateConversationUnreadDemoteTime(str, j);
    }

    @Override // X.InterfaceC20391414jt
    public final void M(Conversation conversation, Message message) {
        l3().updateConversationLastMsgCreateTime(conversation, message);
    }

    @Override // X.InterfaceC20391414jt
    public final void updateConversationBizUnreadCount(String str, long j) {
        l3().updateConversationBizUnreadCount(str, j);
    }

    @Override // X.InterfaceC20391414jt
    public final void updateConversationLastHintMsgUuid(String str, String str2) {
        l3().updateConversationLastHintMsgUuid(str, str2);
    }

    @Override // X.InterfaceC20391414jt
    public final void updateConversationLastShowMsgUuid(Conversation conversation, Message message) {
        l3().updateConversationLastShowMsgUuid(conversation, message);
    }

    @Override // X.InterfaceC20391414jt
    public final List LJJIIZ(int i, long j) {
        List<Conversation> unreadConversations = l3().getUnreadConversations(j, i);
        Intrinsics.checkNotNullExpressionValue(unreadConversations, "getUnreadConversations(...)");
        return unreadConversations;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam) {
        return l3().LJJIJIL(conversation, dbUpdateConversationParam);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJJJJ(int i, String str) {
        return l3().LJJJJJ(i, str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean addOrRemoveConversationFromFoldBox(String str, int i) {
        return l3().addOrRemoveConversationFromFoldBox(str, i);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getAllConversationByInboxType(int i, boolean z) {
        List<Conversation> allConversationByInboxType = l3().getAllConversationByInboxType(i, false);
        Intrinsics.checkNotNullExpressionValue(allConversationByInboxType, "getAllConversationByInboxType(...)");
        return allConversationByInboxType;
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getAllConversationId(boolean z, int i) {
        List<String> allConversationId = l3().getAllConversationId(z, i);
        if (allConversationId == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allConversationId;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBySortOrderByType(int[] iArr, long j) {
        List<Conversation> conversationBySortOrderByType = l3().getConversationBySortOrderByType(iArr, j);
        if (conversationBySortOrderByType == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return conversationBySortOrderByType;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationRange(int i, int i2) {
        List<Conversation> conversationRange = l3().getConversationRange(i, i2);
        if (conversationRange == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return conversationRange;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getNewestConversationByLabels(List<String> labels, int i) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        return l3().getNewestConversationByLabels(labels, i);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean moveOutConversationFromStrangerBox(String str, int i) {
        return l3().moveOutConversationFromStrangerBox(str, i);
    }

    @Override // X.InterfaceC20391414jt
    public final int o(List<String> list, boolean z) {
        return l3().getTargetLabeledConvsUnreadCount(list, z, -1);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean setConversationDisplayed(String str, int i) {
        return l3().setConversationDisplayed(str, i);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean setConversationHasMore(String str, boolean z) {
        return l3().setConversationHasMore(str, z);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean setConversationTime(String str, long j) {
        return l3().setConversationTime(str, j);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversation(Conversation conversation, boolean z) {
        return l3().updateConversation(conversation, z);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationTicket(String str, String str2) {
        return l3().updateConversationTicket(str, str2);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateLocalExt(String str, Map<String, String> map) {
        return l3().updateLocalExt(str, map);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateSubConversationShortId(String str, long j) {
        return l3().updateSubConversationShortId(str, j);
    }

    @Override // X.InterfaceC20391414jt
    public final List getConsultBoxConversation(int i, long j) {
        List<Conversation> consultBoxConversation = l3().getConsultBoxConversation(20, j);
        if (consultBoxConversation == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return consultBoxConversation;
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(String str, boolean z) {
        return l3().getConversation(str, z);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getStrangerBoxNormalConversations(int i, long j) {
        List<Conversation> strangerBoxNormalConversations = l3().getStrangerBoxNormalConversations(0, 0L);
        if (strangerBoxNormalConversations == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return strangerBoxNormalConversations;
    }

    @Override // X.InterfaceC20391414jt
    public final List getUserBoxConversation(int i, long j) {
        List<Conversation> userBoxConversation = l3().getUserBoxConversation(20, j);
        if (userBoxConversation == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return userBoxConversation;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationSortOrder(String str, long j) {
        return l3().updateConversationSortOrder(str, j);
    }

    @Override // X.InterfaceC20391414jt
    public final List Y1(int i, List list) {
        HashSet hashSet;
        IIMConversationDao iIMConversationDaoL3 = l3();
        ArrayList<HashSet<String>> arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                if (set != null) {
                    hashSet = new HashSet(set);
                } else {
                    hashSet = null;
                }
                arrayList2.add(hashSet);
            }
            arrayList = new ArrayList<>(arrayList2);
        }
        List<Conversation> allUnlabeledConversations2 = iIMConversationDaoL3.getAllUnlabeledConversations2(arrayList, i);
        if (allUnlabeledConversations2 == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allUnlabeledConversations2;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer) {
        List<Conversation> listLJJIFFI = l3().LJJIFFI(iMConversationBuildParams, z, consumer);
        Intrinsics.checkNotNullExpressionValue(listLJJIFFI, "consumeAllUnreadConsultConversation(...)");
        return listLJJIFFI;
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(String str, boolean z, boolean z2) {
        return l3().getConversation(str, true, z2);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationMinIndex(String str, long j, long j2) {
        return l3().updateConversationMinIndex(str, j, j2);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateDraft(String str, String str2, long j) {
        return l3().updateDraft(str, str2, j);
    }

    @Override // X.InterfaceC20391414jt
    public final Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i) {
        Pair<List<Conversation>, Boolean> pairLJIJ = l3().LJIJ(iArr, j, i);
        if (pairLJIJ == null) {
            return new Pair<>(CollectionsKt__CollectionsKt.emptyList(), Boolean.FALSE);
        }
        return pairLJIJ;
    }

    @Override // X.InterfaceC20391414jt
    public final List LJJIJIIJI(int i, long j, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        List listLLLLIILLL = l3().LLLLIILLL(i, j, label);
        Intrinsics.checkNotNullExpressionValue(listLLLLIILLL, "getUnreadConversationsWithout(...)");
        return listLLLLIILLL;
    }

    @Override // X.InterfaceC20391414jt
    public final QueryConversationResultBean getConversationFromIdListAsync(List<String> convIdList, long j, int i) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        QueryConversationResultBean conversationFromIdListAsync = l3().getConversationFromIdListAsync(convIdList, j, i);
        Intrinsics.checkNotNullExpressionValue(conversationFromIdListAsync, "getConversationFromIdListAsync(...)");
        return conversationFromIdListAsync;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getMuteConversations(long j, long j2, int i) {
        List<Conversation> muteConversations = l3().getMuteConversations(j, j2, i);
        if (muteConversations == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return muteConversations;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBelowSortOrder(long j, long j2, int i) {
        List<Conversation> conversationBelowSortOrder = l3().getConversationBelowSortOrder(j, j2, i);
        if (conversationBelowSortOrder == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return conversationBelowSortOrder;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2) {
        List<Conversation> groupListByCoreExt = l3().getGroupListByCoreExt(str, str2, i, i2);
        if (groupListByCoreExt == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return groupListByCoreExt;
    }

    @Override // X.InterfaceC20391414jt
    public final QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i) {
        return l3().getGroupListByCoreExtAsync(str, str2, j, i);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return l3().updateConversationWhenRecvMsg(conversation, z, z2, z3);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> batchGetUnreadConversationListSync(List<String> labelInfos, int[] types, int i, int i2) {
        Intrinsics.checkNotNullParameter(labelInfos, "labelInfos");
        Intrinsics.checkNotNullParameter(types, "types");
        return l3().batchGetUnreadConversationListSync(labelInfos, types, i, i2);
    }

    @Override // X.InterfaceC20391414jt
    public final List LJIIJJI(int i, long j, long j2, long j3, boolean z) {
        List listLJIIJJI = l3().LJIIJJI(i, j, j2, j3, z);
        if (listLJIIJJI == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLJIIJJI;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJJ(List<String> list, boolean z, long j, long j2, int i) {
        List<Conversation> targetLabeledConvs = l3().getTargetLabeledConvs(list, z, j, j2, i, -1);
        if (targetLabeledConvs == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return targetLabeledConvs;
    }

    @Override // X.InterfaceC20391414jt
    public final List S(int i, long j, long j2, long j3, boolean z) {
        List listLLLILZ = l3().LLLILZ(i, j, j2, j3, z);
        if (listLLLILZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLLLILZ;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z) {
        List<Conversation> conversationBelowSortOrder = l3().getConversationBelowSortOrder(iArr, j, j2, i, z);
        if (conversationBelowSortOrder == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return conversationBelowSortOrder;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2) {
        List<Conversation> groupConversationList = l3().getGroupConversationList(j, j2, j3, i, i2);
        if (groupConversationList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return groupConversationList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3) {
        List<Conversation> strangerConversations = l3().getStrangerConversations(0, i2, j, j2, z, j3);
        if (strangerConversations == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return strangerConversations;
    }
}
