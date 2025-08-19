package com.bytedance.im.core.model;

import X.InterfaceC20369714gO;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.internal.link.handler.conversation.member.ProcessType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.core.proto.MemberParam;
import com.bytedance.im.core.proto.SyncScene;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GroupMemberHelper extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void h3() {
        int i = getSPUtils().a.getInt("im_group_member_version_exp", 0);
        final int iLIZIZ = ImGroupMemberVersionExp.LIZIZ(this.imSdkContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanUpOldVersionData lastVersionExp:");
        sb.append(i);
        sb.append(", current:");
        sb.append(iLIZIZ);
        logi(StringBuilderCache.release(sb));
        if (iLIZIZ > 0 && i != iLIZIZ) {
            final ArrayList arrayList = new ArrayList();
            for (int i2 = 1; i2 < iLIZIZ; i2++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("local_group_member_version_");
                sb2.append(i2);
                arrayList.add(StringBuilderCache.release(sb2));
            }
            if (enableKVSplit()) {
                writeKvDB("cleanUpOldVersionData", DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.model.GroupMemberHelper$cleanUpOldVersionData$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        if (this.a.getIMConversationKvDaoDelegate().deleteKey(arrayList)) {
                            SPUtils sPUtils = this.a.getSPUtils();
                            sPUtils.a.putInt("im_group_member_version_exp", iLIZIZ);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeWrite("cleanUpOldVersionData", dbType, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.model.GroupMemberHelper$cleanUpOldVersionData$2
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        boolean zDeleteKey = this.a.getIMConversationKvDaoDelegate().deleteKey(arrayList);
                        GroupMemberHelper groupMemberHelper = this.a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cleanUpOldVersionData deleteKeyList: ");
                        sb3.append(arrayList);
                        sb3.append(", result: ");
                        sb3.append(zDeleteKey);
                        groupMemberHelper.logi(StringBuilderCache.release(sb3));
                        if (zDeleteKey) {
                            SPUtils sPUtils = this.a.getSPUtils();
                            sPUtils.a.putInt("im_group_member_version_exp", iLIZIZ);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            boolean zDeleteKey = getIMConversationKvDaoDelegate().deleteKey(arrayList);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cleanUpOldVersionData deleteKeyList: ");
            sb3.append(arrayList);
            sb3.append(", result: ");
            sb3.append(zDeleteKey);
            logi(StringBuilderCache.release(sb3));
            if (!zDeleteKey) {
                return;
            }
            getSPUtils().a.putInt("im_group_member_version_exp", iLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberHelper(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public static List l3(Collection memberList) {
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toMutableList(memberList), new Comparator() { // from class: com.bytedance.im.core.model.GroupMemberHelper$sort$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Member) t2).getSortOrder()), Long.valueOf(((Member) t3).getSortOrder()));
            }
        });
    }

    public final void i3(final String str) {
        if (!ImGroupMemberVersionExp.LIZ(this.imSdkContext) || str == null) {
            return;
        }
        writeKvDB("deleteGroupMemberLocalVersion", DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.model.GroupMemberHelper$deleteGroupMemberLocalVersion$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                InterfaceC20369714gO iMConversationKvDaoDelegate = this.a.getIMConversationKvDaoDelegate();
                String str2 = str;
                int iLIZIZ = ImGroupMemberVersionExp.LIZIZ(this.a.imSdkContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local_group_member_version_");
                sb.append(iLIZIZ);
                return Boolean.valueOf(iMConversationKvDaoDelegate.delete(str2, StringBuilderCache.release(sb)));
            }
        });
    }

    public final MemberParam j3(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDefaultMemberParam conversationType:");
        sb.append(i);
        sb.append(", from:");
        sb.append(from);
        logi(StringBuilderCache.release(sb));
        if (ImGroupMemberVersionExp.LIZ(this.imSdkContext) && i == ConversationType.GROUP_CHAT.getValue()) {
            return new MemberParam(1, -1L);
        }
        return null;
    }

    public final void g3(Conversation conversation, ProcessType type) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == ProcessType.FULL) {
            String conversationId = conversation.getConversationId();
            int conversationMemberCount = getIMConversationMemberDaoDelegate().getConversationMemberCount(conversationId);
            int memberCount = conversation.getMemberCount();
            if (conversationMemberCount != memberCount) {
                ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.Group_Member;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkMemberCountAfterProcessFull conversationId=");
                sb.append(conversationId);
                sb.append(", localRealMemberCount=");
                sb.append(conversationMemberCount);
                sb.append(", convMemberCount=");
                sb.append(memberCount);
                AbstractMultiInstanceObject.logI$default(this, imsdkModuleTag, StringBuilderCache.release(sb), null, 4, null);
                getIMPerfMonitor().M3(conversationMemberCount, conversationId, "FULL", ConversationExtUtilKt.LIZLLL(conversation, this.imSdkContext), ConversationExtUtilKt.LJII(conversation, this.imSdkContext), memberCount);
                return;
            }
            return;
        }
        String conversationId2 = conversation.getConversationId();
        int conversationMemberCount2 = getIMConversationMemberDaoDelegate().getConversationMemberCount(conversationId2);
        int memberCount2 = conversation.getMemberCount();
        if (conversationMemberCount2 == memberCount2) {
            return;
        }
        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.Group_Member;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkMemberCountAfterProcessDiff conversationId=");
        sb2.append(conversationId2);
        sb2.append(", localRealMemberCount=");
        sb2.append(conversationMemberCount2);
        sb2.append(", convMemberCount=");
        sb2.append(memberCount2);
        AbstractMultiInstanceObject.logI$default(this, imsdkModuleTag2, StringBuilderCache.release(sb2), null, 4, null);
        getIMPerfMonitor().M3(conversationMemberCount2, conversationId2, "DIFF", ConversationExtUtilKt.LIZLLL(conversation, this.imSdkContext), ConversationExtUtilKt.LJII(conversation, this.imSdkContext), memberCount2);
        getIMHandlerCenter().getConversationMemberList(conversation, SyncScene.Full, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Member> m3(final com.bytedance.im.core.model.Conversation r20, com.bytedance.im.core.proto.ConversationInfoV2 r21) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.GroupMemberHelper.m3(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.proto.ConversationInfoV2):java.util.List");
    }

    public final MemberParam k3(int i, String conversationId, String from) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDefaultMemberParam conversationId:");
        sb.append(conversationId);
        sb.append(", conversationType:");
        sb.append(i);
        sb.append(", from:");
        sb.append(from);
        logi(StringBuilderCache.release(sb));
        if (ImGroupMemberVersionExp.LIZ(this.imSdkContext) && i == ConversationType.GROUP_CHAT.getValue()) {
            return new MemberParam(1, Long.valueOf(ConversationExtUtilKt.LIZJ(this.imSdkContext, conversationId)));
        }
        return null;
    }
}
