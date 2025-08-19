package com.bytedance.im.core.internal.db;

import android.util.Pair;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationBoxDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationCommonDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationIndexDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationIntegrityDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationLabelDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationLastMsgDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationOpDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationThreadDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationUnreadDao;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationDao extends com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao implements IIMConversationDao, IIMConversationBoxDao, IIMConversationCommonDao, IIMConversationIndexDao, IIMConversationIntegrityDao, IIMConversationLabelDao, IIMConversationLastMsgDao, IIMConversationOpDao, IIMConversationUnreadDao, IIMConversationThreadDao {
    public final /* synthetic */ IMConversationBoxDao p;
    public final /* synthetic */ IMConversationCommonDao q;
    public final /* synthetic */ IMConversationIndexDao r;
    public final /* synthetic */ IMConversationIntegrityDao s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ IMConversationLabelDao f7840t;
    public final /* synthetic */ IMConversationLastMsgDao u;
    public final /* synthetic */ IMConversationOpDao v;
    public final /* synthetic */ IMConversationUnreadDao w;
    public final /* synthetic */ IMConversationThreadDao x;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final int LIZLLL() {
        this.q.getClass();
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<String> LJIIJ(long j) {
        return this.x.LJIIJ(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List LJIIJJI(int i, long j, long j2, long j3, boolean z) {
        return this.p.LJIIJJI(i, j, j2, j3, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final void LJIIZILJ(Conversation conversation) {
        this.p.LJIIZILJ(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i) {
        return this.q.LJIJ(iArr, j, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> LJIJJLI(Set<Long> set) {
        return this.q.LJIJJLI(set);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJ(boolean z) {
        return this.q.LJJ(z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer) {
        return this.w.LJJIFFI(iMConversationBuildParams, z, consumer);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam) {
        return this.q.LJJIJIL(conversation, dbUpdateConversationParam);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<Conversation> LJJJJ(long j) {
        return this.x.LJJJJ(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final boolean LJJJJJ(int i, String str) {
        return this.x.LJJJJJ(i, str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJJJLI(Conversation conversation) {
        return this.q.LJJJJLI(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams) {
        return this.w.LJJJLIIL(iMConversationBuildParams);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final int LJJJLZIJ() {
        return this.p.LJJJLZIJ();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List LLLILZ(int i, long j, long j2, long j3, boolean z) {
        return this.p.LLLILZ(i, j, j2, j3, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List LLLLIILLL(int i, long j, String str) {
        return this.w.LLLLIILLL(i, j, str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean addOrRemoveConversationFromFoldBox(String str, int i) {
        return this.p.addOrRemoveConversationFromFoldBox(str, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> batchGetConversationIdFromUidSync(List<String> list) {
        return this.s.batchGetConversationIdFromUidSync(list);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> batchGetUnreadConversationListSync() {
        return this.w.batchGetUnreadConversationListSync();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> batchGetUnreadConversationListSync(List<String> list, int[] iArr, int i, int i2) {
        return this.f7840t.batchGetUnreadConversationListSync(list, iArr, i, i2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map) {
        this.w.batchUpdateConversationBizUnreadCount(map);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final void batchUpdateConversationLabel(ArrayList<Conversation> arrayList) {
        this.f7840t.batchUpdateConversationLabel(arrayList);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long computeUnreadCount(Conversation conversation) {
        return this.w.computeUnreadCount(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long computeUnreadCount(String str) {
        return this.w.computeUnreadCount(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean delete(List<String> list) {
        return this.q.delete(list);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean deleteAllStranger(int i) {
        return this.p.deleteAllStranger(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean deleteConversation(String str) {
        return this.q.deleteConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void deleteConversationLastHintMsgUuid() {
        this.u.deleteConversationLastHintMsgUuid();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void deleteConversationsLastShowMsgUuid() {
        this.u.deleteConversationsLastShowMsgUuid();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean dissolveConversation(String str) {
        return this.v.dissolveConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final ArrayList<Long> getAllConversaionShortId(int i) {
        return this.s.getAllConversaionShortId(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllConversationByInboxType(int i, boolean z) {
        return this.q.getAllConversationByInboxType(i, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllConversationBySortOrder(long j) {
        return this.q.getAllConversationBySortOrder(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> getAllConversationId() {
        return this.s.getAllConversationId();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> getAllConversationId(boolean z, int i) {
        return this.s.getAllConversationId(z, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final Map<String, Integer> getAllConversationIdMap() {
        return this.s.getAllConversationIdMap();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllFoldConversations() {
        return this.q.getAllFoldConversations();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllRemainConversation() {
        return this.q.getAllRemainConversation();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllRemainConversation(boolean z) {
        return this.q.getAllRemainConversation(z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getAllUnlabeledConversations2(ArrayList<HashSet<String>> arrayList, int i) {
        return this.f7840t.getAllUnlabeledConversations2(arrayList, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final Map<String, UnReadCountInfo> getBizUnreadCount() {
        return this.w.getBizUnreadCount();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getConsultBoxConversation(int i, long j) {
        return this.p.getConsultBoxConversation(i, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(long j) {
        return this.q.getConversation(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(long j, boolean z, boolean z2) {
        return this.q.getConversation(j, z, z2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str) {
        return this.q.getConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str, boolean z) {
        return this.q.getConversation(str, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str, boolean z, boolean z2) {
        return this.q.getConversation(str, z, z2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBelowSortOrder(long j, long j2, int i) {
        return this.q.getConversationBelowSortOrder(j, j2, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z) {
        return this.q.getConversationBelowSortOrder(iArr, j, j2, i, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversationByShortId(long j) {
        return this.q.getConversationByShortId(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversationByShortId(long j, boolean z) {
        return this.q.getConversationByShortId(j, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBySortOrder(long j) {
        return this.q.getConversationBySortOrder(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBySortOrderByType(int[] iArr, long j) {
        return this.q.getConversationBySortOrderByType(iArr, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final QueryConversationResultBean getConversationFromIdListAsync(List<String> list, long j, int i) {
        return this.q.getConversationFromIdListAsync(list, j, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final String getConversationIdFromUidSync(String str) {
        return this.s.getConversationIdFromUidSync(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final Map<String, Long> getConversationIds(int i) {
        return this.s.getConversationIds(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationLimit(int i) {
        return this.q.getConversationLimit(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final long getConversationMinIndex(String str) {
        return this.r.getConversationMinIndex(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationRange(int i, int i2) {
        return this.q.getConversationRange(i, i2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final long getConversationReadIndex(String str) {
        return this.r.getConversationReadIndex(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long getConversationUnreadCount(String str) {
        return this.w.getConversationUnreadCount(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getFriendConversationWithParm(ConversationInitParam conversationInitParam) {
        return this.q.getFriendConversationWithParm(conversationInitParam);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2) {
        return this.v.getGroupConversationList(j, j2, j3, i, i2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2) {
        return this.q.getGroupListByCoreExt(str, str2, i, i2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i) {
        return this.q.getGroupListByCoreExtAsync(str, str2, j, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final int getLabeledConversationCount(ArrayList<HashSet<String>> arrayList) {
        return this.f7840t.getLabeledConversationCount(arrayList);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final Conversation getLastUnreadConversationByTargetLabel(List<String> list) {
        return this.f7840t.getLastUnreadConversationByTargetLabel(list);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestConsultBoxConversation() {
        return this.p.getLatestConsultBoxConversation();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getLatestSingleConversation() {
        return this.q.getLatestSingleConversation();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestStrangerConversation(int i) {
        return this.p.getLatestStrangerConversation(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestUserBoxConversation() {
        return this.p.getLatestUserBoxConversation();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<String> getLeakConvIdList(List<String> list) {
        return this.q.getLeakConvIdList(list);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getMuteConversations(long j, long j2, int i) {
        return this.q.getMuteConversations(j, j2, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getNewestConversationByLabels(List<String> p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.f7840t.getNewestConversationByLabels(p0, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final StrangerBox getStrangerBox(int i) {
        return this.p.getStrangerBox(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerBoxNormalConversations(int i, long j) {
        return this.p.getStrangerBoxNormalConversations(i, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2) {
        return this.p.getStrangerConversations(i, i2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j) {
        return this.p.getStrangerConversations(i, i2, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z) {
        return this.p.getStrangerConversations(i, i2, j, j2, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3) {
        return this.p.getStrangerConversations(i, i2, j, j2, z, j3);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getTargetLabeledConvs(List<String> list, boolean z, long j, long j2, int i, int i2) {
        return this.f7840t.getTargetLabeledConvs(list, z, j, j2, i, i2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final int getTargetLabeledConvsUnreadCount(List<String> list, boolean z, int i) {
        return this.f7840t.getTargetLabeledConvsUnreadCount(list, z, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final Map<String, Pair<Long, Integer>> getTopConversation(int i) {
        return this.v.getTopConversation(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long getTotalUnreadCount(int i) {
        return this.w.getTotalUnreadCount(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> getUnReadConversationList() {
        return this.w.getUnReadConversationList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getUnReadStrangerBoxConversationList() {
        return this.p.getUnReadStrangerBoxConversationList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> getUnreadConversations(long j, int i) {
        return this.w.getUnreadConversations(j, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<String> getUnreadThreadRootMsgUuidList(long j) {
        return this.x.getUnreadThreadRootMsgUuidList(j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getUserBoxConversation(int i, long j) {
        return this.p.getUserBoxConversation(i, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean hasLocalConversation(String str) {
        return this.q.hasLocalConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean insertConversation(Conversation conversation) {
        return this.q.insertConversation(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean insertOrUpdateConversation(Conversation conversation) {
        return this.q.insertOrUpdateConversation(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean leaveConversation(String str) {
        return this.v.leaveConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean markDeleteConversation(String str) {
        return this.q.markDeleteConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean markSoftDeleteConversation(Conversation conversation) {
        return this.q.markSoftDeleteConversation(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final void markStrangerRead(int i) {
        this.p.markStrangerRead(i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final long mayTrimStranger() {
        return this.p.mayTrimStranger();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean moveOutConversationFromStrangerBox(String str, int i) {
        return this.p.moveOutConversationFromStrangerBox(str, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean regulateSortOrder(Conversation conversation) {
        return this.v.regulateSortOrder(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean removeAllTargetLocalExt(List<String> list) {
        return this.v.removeAllTargetLocalExt(list);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationDisplayed(String str, int i) {
        return this.v.setConversationDisplayed(str, i);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationHasMore(String str, boolean z) {
        return this.v.setConversationHasMore(str, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationNoMore(String str) {
        return this.v.setConversationNoMore(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationTime(String str, long j) {
        return this.v.setConversationTime(str, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean softDeleteConversation(String str) {
        return this.q.softDeleteConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean transferStrangerConversation(String str) {
        return this.p.transferStrangerConversation(str);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(Conversation conversation) {
        return this.q.updateConversation(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(Conversation conversation, boolean z) {
        return this.q.updateConversation(conversation, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(List<Conversation> list) {
        return this.q.updateConversation(list);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void updateConversationBizUnreadCount(String str, long j) {
        this.w.updateConversationBizUnreadCount(str, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastHintMsgUuid(String str, String str2) {
        this.u.updateConversationLastHintMsgUuid(str, str2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastMsgCreateTime(Conversation conversation, Message message) {
        this.u.updateConversationLastMsgCreateTime(conversation, message);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastShowMsgUuid(Conversation conversation, Message message) {
        this.u.updateConversationLastShowMsgUuid(conversation, message);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationLocalExt(Conversation conversation) {
        return this.v.updateConversationLocalExt(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationMinIndex(String str, long j, long j2) {
        return this.r.updateConversationMinIndex(str, j, j2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationMinIndexAndLocalExt(Conversation conversation) {
        return this.r.updateConversationMinIndexAndLocalExt(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationOrderTimestamp(String str, long j) {
        this.u.updateConversationOrderTimestamp(str, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationRead(Conversation conversation) {
        return this.r.updateConversationRead(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationSortOrder() {
        return this.v.updateConversationSortOrder();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationSortOrder(Conversation conversation) {
        return this.v.updateConversationSortOrder(conversation);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationSortOrder(String str, long j) {
        return this.v.updateConversationSortOrder(str, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationTicket(String str, String str2) {
        return this.v.updateConversationTicket(str, str2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void updateConversationUnreadDemoteTime(String str, long j) {
        this.w.updateConversationUnreadDemoteTime(str, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3) {
        return this.u.updateConversationWhenRecvMsg(conversation, z, z2, z3);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateDraft(String str, String str2, long j) {
        return this.v.updateDraft(str, str2, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final boolean updateLastMsgToConversation(Message message) {
        return this.u.updateLastMsgToConversation(message);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateLocalExt(String str, Map<String, String> map) {
        return this.v.updateLocalExt(str, map);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateSubConversationShortId(String str, long j) {
        return this.v.updateSubConversationShortId(str, j);
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
        sb.append(',');
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
        sb.append(',');
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
        sb.append(')');
        return new String[]{StringBuilderCache.release(sb)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_list (");
        for (IMBaseConversationDao.DBConversationColumn dBConversationColumn : IMBaseConversationDao.DBConversationColumn.values()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationColumn.key);
            sb2.append(' ');
            sb2.append(dBConversationColumn.type);
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb3.append(strSubstring);
        sb3.append(");");
        String strRelease = StringBuilderCache.release(sb3);
        getSPUtils().setAllowPagination();
        return strRelease;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (IMBaseConversationDao.DBConversationColumn dBConversationColumn : IMBaseConversationDao.DBConversationColumn.values()) {
            String str = dBConversationColumn.key;
            String str2 = dBConversationColumn.type;
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            map.put(str, new ColumnSchema(str, "conversation_list", str2));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("conversation_list_deleted_stranger_sort_order_index", new IndexSchema("conversation_list_deleted_stranger_sort_order_index", "conversation_list", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key, IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key, IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key})));
        return new TableSchema("conversation_list", map, linkedHashMap, MapsKt__MapsKt.emptyMap(), getCreator());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final void test() {
        ArrayList<Conversation> arrayList = new ArrayList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from conversation_list where ");
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DRAFT_CONTENT.key);
        sb.append(" REGEX 'xx'");
        ICursor iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), null);
        if (iCursorRawQuery != null) {
            E3(iCursorRawQuery, arrayList);
            Iterator<Conversation> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Conversation next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String string = next.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                logd(string);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.p = (IMConversationBoxDao) imSdkContext.LJIILJJIL(IMConversationBoxDao.class);
        this.q = (IMConversationCommonDao) imSdkContext.LJIILJJIL(IMConversationCommonDao.class);
        this.r = (IMConversationIndexDao) imSdkContext.LJIILJJIL(IMConversationIndexDao.class);
        this.s = (IMConversationIntegrityDao) imSdkContext.LJIILJJIL(IMConversationIntegrityDao.class);
        this.f7840t = (IMConversationLabelDao) imSdkContext.LJIILJJIL(IMConversationLabelDao.class);
        this.u = (IMConversationLastMsgDao) imSdkContext.LJIILJJIL(IMConversationLastMsgDao.class);
        this.v = (IMConversationOpDao) imSdkContext.LJIILJJIL(IMConversationOpDao.class);
        this.w = (IMConversationUnreadDao) imSdkContext.LJIILJJIL(IMConversationUnreadDao.class);
        this.x = (IMConversationThreadDao) imSdkContext.LJIILJJIL(IMConversationThreadDao.class);
    }
}
