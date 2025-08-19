package com.bytedance.im.core.internal.link.handler.conversation.member;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.ConversationMemberList;
import com.bytedance.im.core.proto.DiffParticipantsInfo;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.SyncScene;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseGetConversationMemberListHandler<T> extends IMBaseHandler<T> {

    public static final class Companion {
    }

    public abstract HashMap<Long, Member> F3(String str);

    public abstract long G3(String str);

    public abstract String H3();

    public abstract void K3(String str, HashMap<Long, Member> map);

    public abstract void L3(long j, String str);

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.DEFAULT;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.NORMAL, DbType.CONV);
    }

    public final boolean M3(ProcessResult processResult) throws NumberFormatException {
        boolean zInsertOrUpdateMemberNoTrans;
        boolean z;
        T next;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(processResult, "processResult");
        Conversation conversation = processResult.LIZIZ;
        boolean z4 = true;
        if (conversation == null) {
            return true;
        }
        String conversationId = conversation.getConversationId();
        int conversationType = conversation.getConversationType();
        List<? extends Member> list = CollectionsKt___CollectionsKt.toList(processResult.LJFF);
        if (!list.isEmpty()) {
            zInsertOrUpdateMemberNoTrans = getIMConversationMemberDaoDelegate().insertOrUpdateMemberNoTrans(conversationId, conversationType, list);
        } else {
            zInsertOrUpdateMemberNoTrans = true;
        }
        List<Long> list2 = CollectionsKt___CollectionsKt.toList(processResult.LJII);
        if (!list2.isEmpty()) {
            getIMConversationMemberDaoDelegate().removeMemberNoTrans(conversationId, list2);
        }
        boolean zIsMember = conversation.isMember();
        boolean zContainsKey = processResult.LJ.containsKey(Long.valueOf(getUid()));
        if (zIsMember != zContainsKey) {
            z = true;
            conversation.setIsMember(zContainsKey);
        } else {
            z = false;
        }
        Iterator<T> it = processResult.LJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Member) next).getUid() == getUid()) {
                    break;
                }
            } else {
                next = (T) null;
                break;
            }
        }
        Member member = next;
        if (member != null) {
            z2 = true;
            conversation.setMember(member);
        } else {
            z2 = false;
        }
        GroupMemberHelper groupMemberHelper = getGroupMemberHelper();
        Collection<Member> collectionValues = processResult.LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
        groupMemberHelper.getClass();
        List listL3 = GroupMemberHelper.l3(mutableList);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listL3, 10));
        Iterator<T> it2 = listL3.iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((Member) it2.next()).getUid()));
        }
        conversation.setMemberIds(arrayList);
        int memberCount = conversation.getMemberCount();
        int i = processResult.LJIIIIZZ;
        if (i > 0 && memberCount != i) {
            z3 = true;
            conversation.setMemberCount(i);
        } else {
            z3 = false;
        }
        if (z || z2 || z3) {
            if (!getIMConversationDaoDelegate().LJJJJLI(conversation) || !zInsertOrUpdateMemberNoTrans) {
                z4 = false;
            }
            zInsertOrUpdateMemberNoTrans = z4;
        }
        long j = processResult.LJIIIZ;
        if (zInsertOrUpdateMemberNoTrans) {
            ConversationExtUtilKt.LJIJ(conversation, this.imSdkContext, j);
        }
        ConversationExtUtilKt.LJIJJ(conversation, this.imSdkContext, j);
        return zInsertOrUpdateMemberNoTrans;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.Collection] */
    public final void I3(ConversationMemberList convMemberList, ProcessResult processResult) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        int iLongValue;
        String conversationId;
        ?? EmptyList;
        long jLongValue5;
        String conversationId2;
        Intrinsics.checkNotNullParameter(convMemberList, "convMemberList");
        Intrinsics.checkNotNullParameter(processResult, "processResult");
        String str = convMemberList.conversation_id;
        Long l = convMemberList.check_code;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 999;
        }
        String str2 = convMemberList.check_msg;
        Long l2 = convMemberList.member_version;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = -1;
        }
        Long l3 = convMemberList.participants_count;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = -1;
        }
        BaseGetConversationMemberListHandler<T> baseGetConversationMemberListHandler = this;
        if (jLongValue != 1 && jLongValue != 2) {
            if (jLongValue == 999 || jLongValue2 < 0 || jLongValue3 < 0) {
                ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.Group_Member;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(baseGetConversationMemberListHandler.H3());
                sb.append(" processWithCheckCode markProcessFailed convId=");
                sb.append(str);
                sb.append(", checkCode=");
                sb.append(jLongValue);
                sb.append(", checkMsg=");
                sb.append(str2);
                sb.append(", memberVersion=");
                sb.append(jLongValue2);
                sb.append(", memberCount=");
                sb.append(jLongValue3);
                AbstractMultiInstanceObject.logI$default(baseGetConversationMemberListHandler, imsdkModuleTag, StringBuilderCache.release(sb), null, 4, null);
                processResult.LJIIJ = false;
                processResult.LIZ(ProcessStatus.FAILED);
            }
        } else {
            ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.Group_Member;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(baseGetConversationMemberListHandler.H3());
            sb2.append(" processWithCheckCode markProcessSuccess convId=");
            sb2.append(str);
            sb2.append(", checkCode=");
            sb2.append(jLongValue);
            sb2.append(", checkMsg=");
            sb2.append(str2);
            baseGetConversationMemberListHandler = baseGetConversationMemberListHandler;
            AbstractMultiInstanceObject.logI$default(baseGetConversationMemberListHandler, imsdkModuleTag2, StringBuilderCache.release(sb2), null, 4, null);
            processResult.LJIIJ = false;
            processResult.LIZ(ProcessStatus.SUCCESS);
        }
        ProcessStatus processStatus = processResult.LIZLLL;
        ProcessStatus processStatus2 = ProcessStatus.FINISH;
        if (processStatus.compareTo(processStatus2) >= 0) {
            ImsdkModuleTag imsdkModuleTag3 = ImsdkModuleTag.Group_Member;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(baseGetConversationMemberListHandler.H3());
            sb3.append(" processConvMemberList already process finish, convId=");
            sb3.append(processResult.LIZ);
            AbstractMultiInstanceObject.logI$default(baseGetConversationMemberListHandler, imsdkModuleTag3, StringBuilderCache.release(sb3), null, 4, null);
            return;
        }
        String str3 = convMemberList.conversation_id;
        if (str3 == null) {
            str3 = "";
        }
        Long l4 = convMemberList.member_version;
        if (l4 != null) {
            jLongValue4 = l4.longValue();
        } else {
            jLongValue4 = 0;
        }
        Long l5 = convMemberList.participants_count;
        if (l5 != null) {
            iLongValue = (int) l5.longValue();
        } else {
            iLongValue = 0;
        }
        ParticipantsPage participantsPage = convMemberList.full_participants_page;
        DiffParticipantsInfo diffParticipantsInfo = convMemberList.diff_participants_info;
        ImsdkModuleTag imsdkModuleTag4 = ImsdkModuleTag.Group_Member;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(baseGetConversationMemberListHandler.H3());
        sb4.append(" processConvMemberList conversationId=");
        sb4.append(str3);
        sb4.append(", memberVersion=");
        sb4.append(jLongValue4);
        sb4.append(", memberCount=");
        sb4.append(iLongValue);
        AbstractMultiInstanceObject.logI$default(baseGetConversationMemberListHandler, imsdkModuleTag4, StringBuilderCache.release(sb4), null, 4, null);
        if (participantsPage != null) {
            ProcessType processType = ProcessType.FULL;
            Intrinsics.checkNotNullParameter(processType, "<set-?>");
            processResult.LIZJ = processType;
            processResult.LJIIIIZZ = iLongValue;
            processResult.LJIIIZ = jLongValue4;
            Conversation conversation = processResult.LIZIZ;
            if (conversation != null && (conversationId2 = conversation.getConversationId()) != null) {
                HashMap<Long, Member> map = processResult.LJ;
                if (map.isEmpty()) {
                    HashMap<Long, Member> mapF3 = baseGetConversationMemberListHandler.F3(conversationId2);
                    if (mapF3 == null) {
                        mapF3 = baseGetConversationMemberListHandler.getIMConversationMemberDaoDelegate().getMemberMap(conversationId2).getFirst();
                        baseGetConversationMemberListHandler.K3(conversationId2, mapF3);
                    }
                    map.putAll(mapF3);
                }
            }
            List<Participant> list = participantsPage.participants;
            if (list != null) {
                EmptyList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Long l6 = ((Participant) it.next()).user_id;
                    if (l6 != null) {
                        EmptyList.add(l6);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            processResult.LJI.addAll(EmptyList);
            HashMap<Long, Member> map2 = processResult.LJ;
            Set<Member> set = processResult.LJFF;
            List<Member> listP3 = baseGetConversationMemberListHandler.getConvertUtils().p3(str3, participantsPage.participants, map2);
            if (listP3 != null && !listP3.isEmpty()) {
                for (Member member : listP3) {
                    if (member != null) {
                        map2.put(Long.valueOf(member.getUid()), member);
                    }
                }
                set.addAll(listP3);
            }
            Boolean bool = participantsPage.has_more;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2) && diffParticipantsInfo != null) {
                baseGetConversationMemberListHandler.J3(str3, diffParticipantsInfo, processResult);
            }
            boolean zAreEqual = Intrinsics.areEqual(participantsPage.has_more, bool2);
            Long l7 = participantsPage.cursor;
            if (l7 != null) {
                jLongValue5 = l7.longValue();
            } else {
                jLongValue5 = -1;
            }
            long jG3 = baseGetConversationMemberListHandler.G3(str3);
            if (jG3 < 0) {
                baseGetConversationMemberListHandler.L3(jLongValue4, str3);
            } else {
                jLongValue4 = jG3;
            }
            processResult.LJIIJJI = jLongValue4;
            processResult.LJIIJ = zAreEqual;
            processResult.LJIIL = jLongValue5;
            SyncScene syncScene = SyncScene.Full;
            Intrinsics.checkNotNullParameter(syncScene, "<set-?>");
            processResult.LJIILIIL = syncScene;
            if (!zAreEqual) {
                HashMap<Long, Member> mapF32 = baseGetConversationMemberListHandler.F3(str3);
                if (mapF32 == null) {
                    mapF32 = baseGetConversationMemberListHandler.getIMConversationMemberDaoDelegate().getMemberMap(str3).getFirst();
                    baseGetConversationMemberListHandler.K3(str3, mapF32);
                }
                Set<Member> set2 = processResult.LJFF;
                ImsdkModuleTag imsdkModuleTag5 = ImsdkModuleTag.Group_Member;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(baseGetConversationMemberListHandler.H3());
                sb5.append(" afterProcessConvMemberListWithFull insertOrUpdateMemberSet before=");
                sb5.append(set2);
                BaseGetConversationMemberListHandler<T> baseGetConversationMemberListHandler2 = baseGetConversationMemberListHandler;
                AbstractMultiInstanceObject.logD$default(baseGetConversationMemberListHandler2, imsdkModuleTag5, StringBuilderCache.release(sb5), null, 4, null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : set2) {
                    Member member2 = (Member) obj;
                    Member member3 = mapF32.get(Long.valueOf(member2.getUid()));
                    if (member3 == null || !member3.absolutelyEqual(member2)) {
                        arrayList.add(obj);
                    }
                }
                set2.clear();
                set2.addAll(arrayList);
                ImsdkModuleTag imsdkModuleTag6 = ImsdkModuleTag.Group_Member;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(baseGetConversationMemberListHandler2.H3());
                sb6.append(" afterProcessConvMemberListWithFull insertOrUpdateMemberSet after=");
                sb6.append(set2);
                AbstractMultiInstanceObject.logD$default(baseGetConversationMemberListHandler2, imsdkModuleTag6, StringBuilderCache.release(sb6), null, 4, null);
                Set<Long> setKeySet = mapF32.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(setKeySet);
                mutableSet.removeAll(processResult.LJI);
                Set<Long> set3 = processResult.LJII;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(baseGetConversationMemberListHandler2.H3());
                sb7.append(" afterProcessConvMemberListWithFull removedMemberIdSet before=");
                sb7.append(set3);
                AbstractMultiInstanceObject.logD$default(baseGetConversationMemberListHandler2, imsdkModuleTag6, StringBuilderCache.release(sb7), null, 4, null);
                set3.addAll(mutableSet);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(baseGetConversationMemberListHandler2.H3());
                sb8.append(" afterProcessConvMemberListWithFull removedMemberIdSet after=");
                sb8.append(set3);
                AbstractMultiInstanceObject.logD$default(baseGetConversationMemberListHandler2, imsdkModuleTag6, StringBuilderCache.release(sb8), null, 4, null);
                HashMap<Long, Member> map3 = processResult.LJ;
                Iterator<T> it2 = set3.iterator();
                while (it2.hasNext()) {
                    map3.remove(it2.next());
                }
                processResult.LIZ(ProcessStatus.FINISH);
                return;
            }
            return;
        }
        if (diffParticipantsInfo != null) {
            ProcessType processType2 = ProcessType.DIFF;
            Intrinsics.checkNotNullParameter(processType2, "<set-?>");
            processResult.LIZJ = processType2;
            processResult.LJIIIIZZ = iLongValue;
            processResult.LJIIIZ = jLongValue4;
            Conversation conversation2 = processResult.LIZIZ;
            if (conversation2 != null && (conversationId = conversation2.getConversationId()) != null) {
                HashMap<Long, Member> map4 = processResult.LJ;
                if (map4.isEmpty()) {
                    HashMap<Long, Member> mapF33 = baseGetConversationMemberListHandler.F3(conversationId);
                    if (mapF33 == null) {
                        mapF33 = baseGetConversationMemberListHandler.getIMConversationMemberDaoDelegate().getMemberMap(conversationId).getFirst();
                        baseGetConversationMemberListHandler.K3(conversationId, mapF33);
                    }
                    map4.putAll(mapF33);
                }
            }
            baseGetConversationMemberListHandler.J3(str3, diffParticipantsInfo, processResult);
            processResult.LIZ(processStatus2);
            processResult.LJIIJ = false;
            processResult.LJIIL = -1L;
            SyncScene syncScene2 = SyncScene.Default;
            Intrinsics.checkNotNullParameter(syncScene2, "<set-?>");
            processResult.LJIILIIL = syncScene2;
            return;
        }
        processResult.LJIIJ = false;
        processResult.LIZ(processStatus2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGetConversationMemberListHandler(int i, IMSdkContext imSdkContext, IRequestListener<T> iRequestListener) {
        super(i, imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    public final void J3(String str, DiffParticipantsInfo diffParticipantsInfo, ProcessResult processResult) {
        ?? EmptyList;
        ?? EmptyList2;
        List listFilterNotNull;
        long jLongValue;
        HashMap<Long, Member> map = processResult.LJ;
        Set set = processResult.LJII;
        Set<Member> set2 = processResult.LJFF;
        List<Participant> list = diffParticipantsInfo.removed_participants;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator<T> it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                Long l = ((Participant) it.next()).user_id;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                EmptyList.add(Long.valueOf(jLongValue));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!EmptyList.isEmpty()) {
            Iterator it2 = EmptyList.iterator();
            while (it2.hasNext()) {
                map.remove(it2.next());
            }
            set.addAll(EmptyList);
        }
        List<Participant> list2 = diffParticipantsInfo.updated_participants;
        if (list2 != null) {
            EmptyList2 = new ArrayList();
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                Long l2 = ((Participant) it3.next()).user_id;
                if (l2 != null) {
                    EmptyList2.add(l2);
                }
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        processResult.LJI.addAll(EmptyList2);
        List<Member> listP3 = getConvertUtils().p3(str, diffParticipantsInfo.updated_participants, map);
        if (listP3 != null && !listP3.isEmpty()) {
            for (Member member : listP3) {
                if (member != null) {
                    map.put(Long.valueOf(member.getUid()), member);
                }
            }
            set2.addAll(listP3);
        }
    }
}
