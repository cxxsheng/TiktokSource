package com.bytedance.im.core.internal.link.handler.conversation.member;

import X.InterfaceC20383414ib;
import android.util.Pair;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationParticipantsListRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class LoadMemberHandler extends IMBaseHandler<List<Member>> {
    public final List<Member> d;
    public final boolean e;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(8192)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public LoadMemberHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, null, true);
    }

    public final long G3(String str) {
        return F3(0L, str);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_participants_body != null && requestItem.e.body.conversation_participants_body.participants_page != null && !CollectionUtils.LIZ(requestItem.e.body.conversation_participants_body.participants_page.participants)) {
            return true;
        }
        return false;
    }

    public LoadMemberHandler(IMSdkContext iMSdkContext, IRequestListener<List<Member>> iRequestListener) {
        this(iMSdkContext, iRequestListener, true);
    }

    public final long F3(long j, String str) {
        if (getTaskCheckerManager().g.LJFF(str)) {
            return -1L;
        }
        getTaskCheckerManager().g.LJ(str);
        Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation == null) {
            return -1L;
        }
        ConversationParticipantsListRequestBody.Builder builder = new ConversationParticipantsListRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.cursor(Long.valueOf(j));
        ConversationParticipantsListRequestBody conversationParticipantsListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.conversation_participants_body(conversationParticipantsListRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str, Long.valueOf(j), Integer.valueOf(conversation.getConversationType()));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        int conversationType;
        if (requestItem.p3() && z3(requestItem) && 1 != 0) {
            ParticipantsPage participantsPage = requestItem.e.body.conversation_participants_body.participants_page;
            final String str = (String) requestItem.k3(0);
            ((Integer) requestItem.k3(2)).intValue();
            ((ArrayList) this.d).addAll(getConvertUtils().p3(str, participantsPage.participants, null));
            if (participantsPage.has_more.booleanValue()) {
                F3(participantsPage.cursor.longValue(), str);
                return;
            }
            Conversation conversation = getConversationListModel().getConversation(str);
            getIMConversationMemberDaoDelegate().deleteConversation(str);
            if (conversation != null) {
                conversation.setMemberIds(null);
            }
            InterfaceC20383414ib iMConversationMemberDaoDelegate = getIMConversationMemberDaoDelegate();
            if (conversation == null) {
                conversationType = -1;
            } else {
                conversationType = conversation.getConversationType();
            }
            iMConversationMemberDaoDelegate.insertOrUpdateMember(str, conversationType, this.d, null);
            Conversation conversationK3 = getIMConversationDaoReadDelegate().k3(str);
            if (conversationK3 != null && conversationK3.getMemberIds().isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) this.d).iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((Member) it.next()).getUid()));
                }
                conversationK3.setMemberIds(arrayList);
                if (conversationK3.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                    conversationK3.setSingleChatMembers(new ArrayList(this.d));
                }
            }
            final Pair pair = new Pair(conversationK3, this.d);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LoadMemberHandler loadMemberHandler = LoadMemberHandler.this;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    String str2 = str;
                    Pair pair2 = pair;
                    if (loadMemberHandler.e) {
                        if (pair2.first != null) {
                            ConversationListModel conversationListModel = loadMemberHandler.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation((Conversation) pair2.first);
                            builder.LIZ.LIZJ = true;
                            builder.withOldReason(7);
                            builder.withNewReason(IMEnum.ConversationChangeReason.MEMBER_CHANGE);
                            builder.from("LoadMemberHandler");
                            conversationListModel.k1(builder.build());
                        }
                        Object obj = pair2.second;
                        if (obj != null && !((List) obj).isEmpty()) {
                            loadMemberHandler.getConversationListModel().onLoadMember2(str2, (List) pair2.second);
                        }
                    }
                    loadMemberHandler.getTaskCheckerManager().g.LJI(str2);
                    loadMemberHandler.n3(pair2.second);
                    runnable2.run();
                    IMMonitor.LJI(requestItem2, true).LIZ();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LoadMemberHandler loadMemberHandler = LoadMemberHandler.this;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                loadMemberHandler.k3(requestItem2);
                runnable2.run();
                IMMonitor.LJI(requestItem2, false).LIZ();
            }
        });
    }

    public LoadMemberHandler(IMSdkContext iMSdkContext, IRequestListener<List<Member>> iRequestListener, boolean z) {
        super(IMCMD.CONVERSATION_PARTICIPANTS_LIST.getValue(), iMSdkContext, iRequestListener);
        this.d = new ArrayList();
        this.e = z;
    }
}
