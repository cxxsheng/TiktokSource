package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetGroupConversationListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.core.proto.GetUserConversationListRequestBody;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SortType;
import java.util.List;

/* loaded from: classes37.dex */
public class GetGroupConversationListHandler extends IMBaseHandler<List<Conversation>> {
    public final int d;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_conversation_list_body != null && requestItem.e.body.get_conversation_list_body.list != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            final List<ConversationInfoV2> list = requestItem.e.body.get_conversation_list_body.list;
            final boolean zBooleanValue = requestItem.e.body.get_conversation_list_body.has_more.booleanValue();
            final long jLongValue = requestItem.e.body.get_conversation_list_body.next_cursor.longValue();
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14g6
                /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LJLJLLL() {
                    /*
                        r10 = this;
                        com.bytedance.im.core.internal.link.handler.conversation.GetGroupConversationListHandler r8 = r10.a
                        com.bytedance.im.core.internal.queue.RequestItem r3 = r2
                        java.util.List r2 = r3
                        r8.getClass()
                        r9 = 0
                        if (r2 == 0) goto L70
                        boolean r0 = r2.isEmpty()
                        if (r0 != 0) goto L70
                        java.util.ArrayList r7 = new java.util.ArrayList
                        r7.<init>()
                        java.lang.String r6 = "GetGroupConversationList.processResponse"
                        com.bytedance.im.core.internal.db.splitdb.IMDBManager r0 = r8.getIMDBManager()
                        boolean r1 = r0.o3()
                        r5 = 0
                        com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r8.getTransactionDelegate()     // Catch: java.lang.Throwable -> L3d
                        com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r9 = r0.g3(r6)     // Catch: java.lang.Throwable -> L3d
                        if (r1 == 0) goto L39
                        com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy r1 = r8.getSplitConvDBProxy()     // Catch: java.lang.Throwable -> L3d
                        X.14g7 r0 = new X.14g7     // Catch: java.lang.Throwable -> L3d
                        r0.<init>()     // Catch: java.lang.Throwable -> L3d
                        r1.u3(r6, r0)     // Catch: java.lang.Throwable -> L3d
                        goto L4e
                    L39:
                        r8.G3(r3, r2, r7)     // Catch: java.lang.Throwable -> L3d
                        goto L4d
                    L3d:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.i.co.in.lin.ha.con3.GetGroupConversationListHandler"
                        java.lang.String r2 = "prres1"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L67
                        r8.loge(r6, r4)     // Catch: java.lang.Throwable -> L67
                        goto L4e
                    L4d:
                        r5 = 1
                    L4e:
                        com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r8.getTransactionDelegate()
                        r0.h3(r9, r6, r5)
                        com.bytedance.im.core.mi.IMSdkContext r0 = r8.imSdkContext
                        boolean r0 = com.bytedance.im.core.exp.ImGroupMemberVersionExp.LIZ(r0)
                        if (r0 == 0) goto L66
                        com.bytedance.im.core.utils.aggregation.AggregationManager r1 = r8.getAggregationManager()
                        com.bytedance.im.core.utils.aggregation.AggregationTrigger r0 = com.bytedance.im.core.utils.aggregation.AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST
                        r1.h3(r0)
                    L66:
                        return r7
                    L67:
                        r1 = move-exception
                        com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r8.getTransactionDelegate()
                        r0.h3(r9, r6, r5)
                        throw r1
                    L70:
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20367914g6.LJLJLLL():java.lang.Object");
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14en
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    GetGroupConversationListHandler getGroupConversationListHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    long j = jLongValue;
                    boolean z = zBooleanValue;
                    List<Conversation> list2 = (List) obj;
                    getGroupConversationListHandler.getClass();
                    IMMonitor.LJI(requestItem2, true).LIZ();
                    if (list2 != null && !list2.isEmpty()) {
                        for (Conversation conversation : list2) {
                            if (conversation != null && conversation.getConversationId() != null && getGroupConversationListHandler.getConversationListModel().getConversation(conversation.getConversationId()) == null) {
                                getGroupConversationListHandler.getConversationListModel().z3(conversation, "GetGroupConversationListHandler");
                            }
                        }
                        getGroupConversationListHandler.o3(list2, j, z);
                        return;
                    }
                    getGroupConversationListHandler.o3(list2, j, z);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("GetGroupConversationListHandler_handleResponse", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        IMMonitor.LJI(requestItem, false).LIZ();
        k3(requestItem);
    }

    public GetGroupConversationListHandler(IMSdkContext iMSdkContext, IPageRequestListener<List<Conversation>> iPageRequestListener, int i) {
        super(IMCMD.GET_USER_CONVERSATION_LIST.getValue(), iMSdkContext, iPageRequestListener);
        this.d = i;
    }

    public final void G3(RequestItem requestItem, List<ConversationInfoV2> list, List<Conversation> list2) {
        int iIntValue;
        Conversation conversationH3;
        Boolean bool;
        for (ConversationInfoV2 conversationInfoV2 : list) {
            Integer num = conversationInfoV2.conversation_type;
            if (num == null) {
                iIntValue = -1;
            } else {
                iIntValue = num.intValue();
            }
            if (iIntValue == -1) {
                conversationH3 = getIMConversationDaoReadDelegate().g3(conversationInfoV2.conversation_id, "GetGroupConversationList");
            } else {
                conversationH3 = getIMConversationDaoReadDelegate().h3(conversationInfoV2.conversation_id, "GetGroupConversationList", true);
            }
            if (conversationH3 == null || conversationH3.isDeleted()) {
                ParticipantsPage participantsPage = conversationInfoV2.first_page_participants;
                if (participantsPage != null && participantsPage.participants != null) {
                    getIMConversationMemberDaoDelegate().insertOrUpdateMember(conversationInfoV2.conversation_id, iIntValue, getConvertUtils().p3(conversationInfoV2.conversation_id, conversationInfoV2.first_page_participants.participants, null));
                }
                conversationH3 = getConvertUtils().j3("GetGroupConversationListHandler", this.d, null, conversationInfoV2, 0L).LIZ;
                conversationH3.setLegalUid(KtUtils.LIZ(requestItem));
                if (getDebugConfigUtils().isDebug()) {
                    conversationH3.setLegalFrom("GetGroupConversationListHandler");
                }
                getIMConversationDaoDelegate().insertOrUpdateConversation(conversationH3);
                ParticipantsPage participantsPage2 = conversationInfoV2.first_page_participants;
                if (participantsPage2 != null && (bool = participantsPage2.has_more) != null && bool.booleanValue()) {
                    new LoadMemberHandler(this.imSdkContext, null, false).G3(conversationInfoV2.conversation_id);
                }
            }
            list2.add(conversationH3);
        }
    }

    public final void F3(long j, long j2, SortType sortType, GroupRole groupRole, GroupRole groupRole2) {
        GetUserConversationListRequestBody.Builder builder = new GetUserConversationListRequestBody.Builder();
        ConversationType conversationType = ConversationType.GROUP_CHAT;
        builder.con_type(conversationType);
        builder.cursor(Long.valueOf(j));
        if (sortType == null) {
            sortType = SortType.JOIN_TIME;
        }
        builder.sort_type(sortType);
        builder.member_param(getGroupMemberHelper().j3(conversationType.getValue(), "GetGroupConversationListHandlergetGroupList"));
        if (j2 > 0) {
            builder.limit(Long.valueOf(j2));
        }
        if (groupRole != null) {
            builder.include_role(Integer.valueOf(groupRole.getValue()));
        }
        if (groupRole2 != null) {
            builder.exclude_role(Integer.valueOf(groupRole2.getValue()));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_list_body(builder.build());
        B3(this.d, builder2.build(), new Object[0]);
    }
}
