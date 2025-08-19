package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.SetConversationSettingHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.ConversationSettingInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.SetConversationSettingInfoRequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes37.dex */
public final class SetConversationSettingHandler extends IMBaseHandler<Conversation> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(2097152)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public SetConversationSettingHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SET_CONVERSATION_SETTING_INFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.set_conversation_setting_info_body != null && requestItem.e.body.set_conversation_setting_info_body.status != null && requestItem.e.body.set_conversation_setting_info_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.set_conversation_setting_info_body.setting_info != null) {
            return true;
        }
        return false;
    }

    public final void F3(final String str, final boolean z) {
        getIMConversationDaoReadDelegate().l3(str, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.SetConversationSettingHandler.4
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null) {
                    SetConversationSettingInfoRequestBody.Builder builder = new SetConversationSettingInfoRequestBody.Builder();
                    builder.conversation_id(str);
                    builder.conversation_short_id(Long.valueOf(conversation2.getConversationShortId()));
                    builder.conversation_type(Integer.valueOf(conversation2.getConversationType()));
                    builder.set_mute(Boolean.valueOf(z));
                    SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBodyBuild = builder.build();
                    RequestBody.Builder builder2 = new RequestBody.Builder();
                    builder2.set_conversation_setting_info_body(setConversationSettingInfoRequestBodyBuild);
                    SetConversationSettingHandler.this.B3(conversation2.getInboxType(), builder2.build(), str, Boolean.FALSE, "s:mute");
                }
            }
        });
    }

    public final void G3(final String str, final boolean z) {
        getIMConversationDaoReadDelegate().l3(str, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.SetConversationSettingHandler.3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null) {
                    SetConversationSettingInfoRequestBody.Builder builder = new SetConversationSettingInfoRequestBody.Builder();
                    builder.conversation_id(str);
                    builder.conversation_short_id(Long.valueOf(conversation2.getConversationShortId()));
                    builder.conversation_type(Integer.valueOf(conversation2.getConversationType()));
                    builder.set_stick_on_top(Boolean.valueOf(z));
                    SetConversationSettingInfoRequestBody setConversationSettingInfoRequestBodyBuild = builder.build();
                    RequestBody.Builder builder2 = new RequestBody.Builder();
                    builder2.set_conversation_setting_info_body(setConversationSettingInfoRequestBodyBuild);
                    RequestBody requestBodyBuild = builder2.build();
                    SetConversationSettingHandler setConversationSettingHandler = SetConversationSettingHandler.this;
                    int inboxType = conversation2.getInboxType();
                    Object[] objArr = new Object[3];
                    boolean z2 = false;
                    objArr[0] = str;
                    if (SetConversationSettingHandler.this.getIMClient().getOptions().updateTimeWhenStickTop && z) {
                        z2 = true;
                    }
                    objArr[1] = Boolean.valueOf(z2);
                    objArr[2] = "s:stick_on_top";
                    setConversationSettingHandler.B3(inboxType, requestBodyBuild, objArr);
                }
            }
        });
    }

    public SetConversationSettingHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.SET_CONVERSATION_SETTING_INFO.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        boolean z;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        final String str = (String) requestItem.k3(0);
        Boolean bool = (Boolean) requestItem.k3(1);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        final String str2 = (String) requestItem.k3(2);
        if (z) {
            ConversationSettingInfo conversationSettingInfo = requestItem.e.body.set_conversation_setting_info_body.setting_info;
            com.bytedance.im.core.model.ConversationSettingInfo conversationSettingInfoI3 = getConvertUtils().i3(getIMConversationSettingDaoDelegate().get(conversationSettingInfo.conversation_id), conversationSettingInfo);
            getIMConversationSettingDaoDelegate().insertOrUpdate(conversationSettingInfoI3);
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            String str3 = conversationSettingInfo.conversation_id;
            conversationSettingInfo.conversation_type.intValue();
            final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str3);
            if (conversationK3 != null) {
                conversationK3.setSettingInfo(conversationSettingInfoI3);
            }
            if (zBooleanValue) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (conversationK3 != null && str2.equals("s:mute")) {
                    ConversationExtUtilKt.LJJIIJ(conversationK3, this.imSdkContext);
                    writeKvDB("SetConversationSettingHandler.processResponse1", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14e9
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            SetConversationSettingHandler setConversationSettingHandler = this.a;
                            Conversation conversation = conversationK3;
                            return Integer.valueOf(setConversationSettingHandler.getIMConversationKvDaoDelegate().insertOrUpdateKV(conversation.getConversationId(), ConversationExtUtilKt.LJFF(conversation, setConversationSettingHandler.imSdkContext)));
                        }
                    });
                }
                if (getIMClient().getOptions().stickTopByLastMsgTime && conversationK3 != null && conversationK3.getLastMessage() != null) {
                    jCurrentTimeMillis = conversationK3.getLastMessage().getCreatedAt();
                }
                getIMConversationDaoDelegate().setConversationTime(conversationSettingInfo.conversation_id, jCurrentTimeMillis);
                if (conversationK3 != null) {
                    conversationK3.setUpdatedTime(jCurrentTimeMillis);
                }
            } else if (str2.equals("s:mute") && conversationK3 != null) {
                ConversationExtUtilKt.LJJIIJ(conversationK3, this.imSdkContext);
                writeKvDB("SetConversationSettingHandler.processResponse2", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14eA
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        SetConversationSettingHandler setConversationSettingHandler = this.a;
                        Conversation conversation = conversationK3;
                        return Integer.valueOf(setConversationSettingHandler.getIMConversationKvDaoDelegate().insertOrUpdateKV(conversation.getConversationId(), ConversationExtUtilKt.LJFF(conversation, setConversationSettingHandler.imSdkContext)));
                    }
                });
            }
            if (str2.equals("s:stick_on_top")) {
                final ConversationListModel conversationListModel = getConversationListModel();
                conversationListModel.getClass();
                DbTaskParams dbTaskParams = new DbTaskParams("ConversationListModel_regulateSortOrder", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14eE
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        ConversationListModel conversationListModel2 = conversationListModel;
                        Conversation conversation = conversationK3;
                        if (conversationListModel2.getIMConversationDaoDelegate().regulateSortOrder(conversation)) {
                            return Boolean.valueOf(conversationListModel2.getIMConversationDaoDelegate().updateConversationSortOrder(conversation.getConversationId(), conversation.getSortOrder()));
                        }
                        return Boolean.FALSE;
                    }
                });
                dbTaskParams.LJIIIIZZ = true;
                conversationListModel.executeDB(dbTaskParams);
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.SetConversationSettingHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SetConversationSettingHandler setConversationSettingHandler = SetConversationSettingHandler.this;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    String str4 = str;
                    String str5 = str2;
                    Conversation conversation = conversationK3;
                    if (conversation != null) {
                        ConversationListModel conversationListModel2 = setConversationSettingHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation);
                        builder.withOldReason(5);
                        builder.withNewReason(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE);
                        builder.from("SetConversationSettingHandler");
                        builder.LIZ.LIZJ = true;
                        conversationListModel2.k1(builder.build());
                        setConversationSettingHandler.n3(conversation);
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str4);
                        iMEventMonitorBuilderLJI.LIZJ.put("keys", str5);
                        iMEventMonitorBuilderLJI.LIZ();
                    } else {
                        setConversationSettingHandler.k3(RequestItem.g3(setConversationSettingHandler.imSdkContext, -3001));
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI2 = IMMonitor.LJI(requestItem2, false);
                        iMEventMonitorBuilderLJI2.LIZJ.put("conversation_id", str4);
                        iMEventMonitorBuilderLJI2.LIZJ.put("keys", str5);
                        iMEventMonitorBuilderLJI2.LIZ();
                    }
                    runnable2.run();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.SetConversationSettingHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SetConversationSettingHandler setConversationSettingHandler = SetConversationSettingHandler.this;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                String str4 = str;
                String str5 = str2;
                setConversationSettingHandler.k3(requestItem2);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str4);
                iMEventMonitorBuilderLJI.LIZJ.put("keys", str5);
                iMEventMonitorBuilderLJI.LIZ();
            }
        });
    }
}
