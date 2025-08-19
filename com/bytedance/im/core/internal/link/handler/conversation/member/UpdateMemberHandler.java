package com.bytedance.im.core.internal.link.handler.conversation.member;

import X.InterfaceC20383414ib;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.member.UpdateMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.UpdateConversationParticipantRequestBody;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes37.dex */
public final class UpdateMemberHandler extends IMBaseHandler<Member> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    public UpdateMemberHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UPDATE_CONVERSATION_PARTICIPANT.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.update_conversation_participant_body != null && requestItem.e.body.update_conversation_participant_body.status != null && requestItem.e.body.update_conversation_participant_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.update_conversation_participant_body.participant != null) {
            return true;
        }
        return false;
    }

    public UpdateMemberHandler(IMSdkContext iMSdkContext, IRequestListener<Member> iRequestListener) {
        super(IMCMD.UPDATE_CONVERSATION_PARTICIPANT.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.14dv] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        int conversationType;
        final String str = (String) requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem)) {
            Participant participant = requestItem.e.body.update_conversation_participant_body.participant;
            final ?? r5 = new ITaskCallback() { // from class: X.14dv
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    UpdateMemberHandler updateMemberHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    String str2 = str;
                    Runnable runnable2 = runnable;
                    if (obj != null) {
                        updateMemberHandler.getConversationListModel().onUpdateMembers(Collections.singletonList(obj));
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                        iMEventMonitorBuilderLJI.LIZ();
                        updateMemberHandler.n3(obj);
                    } else {
                        updateMemberHandler.k3(RequestItem.g3(updateMemberHandler.imSdkContext, -3001));
                    }
                    runnable2.run();
                }
            };
            final Member memberL3 = getConvertUtils().l3(str, participant);
            Conversation conversation = getConversationListModel().getConversation(str);
            InterfaceC20383414ib iMConversationMemberDaoDelegate = getIMConversationMemberDaoDelegate();
            if (conversation == null) {
                conversationType = -1;
            } else {
                conversationType = conversation.getConversationType();
            }
            if (!iMConversationMemberDaoDelegate.insertOrUpdateMember(str, conversationType, Collections.singletonList(memberL3), null)) {
                memberL3 = null;
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14dx
                @Override // java.lang.Runnable
                public final void run() {
                    r5.LLIIJI(memberL3);
                }
            });
            return;
        }
        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str);
        iMEventMonitorBuilderLJI.LIZ();
        k3(requestItem);
    }

    public final long F3(long j, String str, String str2, Map map) {
        Conversation conversation = getConversationListModel().getConversation(str);
        UpdateConversationParticipantRequestBody.Builder builder = new UpdateConversationParticipantRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.user_id(Long.valueOf(j));
        builder.alias(str2);
        builder.is_alias_set(Boolean.TRUE);
        if (map != null) {
            builder.biz_ext(map);
        }
        UpdateConversationParticipantRequestBody updateConversationParticipantRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.update_conversation_participant_body(updateConversationParticipantRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str);
    }

    public final long G3(int i, String str, long j, Map map) {
        Conversation conversation = getConversationListModel().getConversation(str);
        UpdateConversationParticipantRequestBody.Builder builder = new UpdateConversationParticipantRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.user_id(Long.valueOf(j));
        builder.role(Integer.valueOf(i));
        if (map != null) {
            builder.biz_ext(map);
        }
        UpdateConversationParticipantRequestBody updateConversationParticipantRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.update_conversation_participant_body(updateConversationParticipantRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str);
    }
}
