package com.bytedance.im.core.internal.link.handler.conversation.member;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.member.RemoveMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.ConversationRemoveParticipantsRequestBody;
import com.bytedance.im.core.proto.ConversationRemoveParticipantsResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes37.dex */
public final class RemoveMemberHandler extends IMBaseHandler<List<Member>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    public RemoveMemberHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.REMOVE_CONVERSATION_PARTICIPANTS.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_remove_participants_body != null && requestItem.e.body.conversation_remove_participants_body.status != null && requestItem.e.body.conversation_remove_participants_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue()) {
            return true;
        }
        return false;
    }

    public RemoveMemberHandler(IMSdkContext iMSdkContext, IRequestListener<List<Member>> iRequestListener) {
        super(IMCMD.REMOVE_CONVERSATION_PARTICIPANTS.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.14gD] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            final String str = (String) requestItem.k3(0);
            final List list = (List) requestItem.k3(1);
            final int iL3 = requestItem.l3();
            final ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody = requestItem.e.body.conversation_remove_participants_body;
            ITaskRunnable iTaskRunnable = new ITaskRunnable(conversationRemoveParticipantsResponseBody, list, str, iL3) { // from class: X.14gc
                public final /* synthetic */ ConversationRemoveParticipantsResponseBody b;
                public final /* synthetic */ List c;
                public final /* synthetic */ String d;

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    RemoveMemberHandler removeMemberHandler = this.a;
                    ConversationRemoveParticipantsResponseBody conversationRemoveParticipantsResponseBody2 = this.b;
                    List<Long> list2 = this.c;
                    String str2 = this.d;
                    removeMemberHandler.getClass();
                    List<Long> list3 = conversationRemoveParticipantsResponseBody2.failed_participants;
                    if (list3 != null) {
                        list2.removeAll(list3);
                    }
                    ArrayList arrayList = null;
                    if (list2.size() <= 0) {
                        return null;
                    }
                    List<Member> memberList = removeMemberHandler.getIMConversationMemberDaoDelegate().getMemberList(str2, list2);
                    int iRemoveMember = removeMemberHandler.getIMConversationMemberDaoDelegate().removeMember(str2, list2);
                    Conversation conversationK3 = removeMemberHandler.getIMConversationDaoReadDelegate().k3(str2);
                    if (conversationK3 != null && iRemoveMember > 0) {
                        conversationK3.setMemberCount(Math.max(0, conversationK3.getMemberCount() - iRemoveMember));
                        if (ImSdkHighFreqSqlOpt2AB.LIZ(removeMemberHandler.imSdkContext)) {
                            DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                            builder.LJIILLIIL = true;
                            removeMemberHandler.getIMConversationDaoDelegate().LJJIJIL(conversationK3, builder.LIZ());
                        } else {
                            removeMemberHandler.getIMConversationDaoDelegate().updateConversation(conversationK3);
                        }
                    }
                    if (memberList.isEmpty()) {
                        if (!TextUtils.isEmpty(str2) && !list2.isEmpty()) {
                            arrayList = new ArrayList();
                            for (Long l : list2) {
                                if (l != null) {
                                    Member member = new Member();
                                    member.setUid(l.longValue());
                                    member.setConversationId(str2);
                                    arrayList.add(member);
                                }
                            }
                        }
                        memberList = arrayList;
                    }
                    return new Pair(conversationK3, memberList);
                }
            };
            final ?? r3 = new ITaskCallback() { // from class: X.14gD
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    Object obj2;
                    RemoveMemberHandler removeMemberHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    Pair pair = (Pair) obj;
                    if (pair != null) {
                        ConversationListModel conversationListModel = removeMemberHandler.getConversationListModel();
                        List<Member> list2 = (List) pair.second;
                        conversationListModel.getClass();
                        if (list2 != null && !list2.isEmpty()) {
                            conversationListModel.getObserverUtils().onRemoveMembers(list2);
                            Iterator it = ((CopyOnWriteArraySet) conversationListModel.i).iterator();
                            while (it.hasNext()) {
                                ((IConversationObserver) it.next()).onRemoveMembers(list2);
                            }
                        }
                        if (pair.first != null) {
                            ConversationListModel conversationListModel2 = removeMemberHandler.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation((Conversation) pair.first);
                            builder.LIZ.LIZJ = true;
                            builder.withOldReason(8);
                            builder.withNewReason(IMEnum.ConversationChangeReason.MEMBER_CHANGE);
                            builder.from("RemoveMemberHandler");
                            conversationListModel2.k1(builder.build());
                        }
                        IMMonitor.LJI(requestItem2, true).LIZ();
                        removeMemberHandler.getClass();
                        obj2 = pair.second;
                    } else {
                        obj2 = null;
                    }
                    removeMemberHandler.n3(obj2);
                    runnable2.run();
                }
            };
            final Pair pair = (Pair) iTaskRunnable.LJLJLLL();
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14dy
                @Override // java.lang.Runnable
                public final void run() {
                    r3.LLIIJI(pair);
                }
            });
            return;
        }
        k3(requestItem);
        IMMonitor.LJI(requestItem, false).LIZ();
    }

    public final long F3(String str, List<Long> list, Map<String, String> map) {
        int inboxType;
        int conversationType;
        if (list != null && !list.isEmpty()) {
            Conversation conversation = getConversationListModel().getConversation(str);
            ConversationRemoveParticipantsRequestBody.Builder builder = new ConversationRemoveParticipantsRequestBody.Builder();
            builder.conversation_id(str);
            builder.participants(list);
            if (conversation != null) {
                inboxType = conversation.getInboxType();
                conversationType = conversation.getConversationType();
                builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                builder.conversation_type(Integer.valueOf(conversationType));
            } else {
                inboxType = 0;
                conversationType = 0;
            }
            if (map != null) {
                builder.biz_ext(map);
            }
            ConversationRemoveParticipantsRequestBody conversationRemoveParticipantsRequestBodyBuild = builder.build();
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.conversation_remove_participants_body(conversationRemoveParticipantsRequestBodyBuild);
            return B3(inboxType, builder2.build(), str, list, Integer.valueOf(conversationType));
        }
        return -1L;
    }
}
