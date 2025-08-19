package com.bytedance.im.core.internal.link.handler.conversation;

import androidx.core.view.ViewCompat;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationSettingExtHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.ConversationSettingInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.UpsertConversationSettingExtInfoRequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes37.dex */
public final class UpsertConversationSettingExtHandler extends IMBaseHandler<Conversation> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public UpsertConversationSettingExtHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.upsert_conversation_setting_ext_info_body != null && requestItem.e.body.upsert_conversation_setting_ext_info_body.status != null && requestItem.e.body.upsert_conversation_setting_ext_info_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.upsert_conversation_setting_ext_info_body.setting_info != null) {
            return true;
        }
        return false;
    }

    public UpsertConversationSettingExtHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext, iRequestListener);
    }

    public final long upsertSettingExt(String str, Map<String, String> map) {
        if (map == null) {
            return -1L;
        }
        Conversation conversation = getConversationListModel().getConversation(str);
        UpsertConversationSettingExtInfoRequestBody.Builder builder = new UpsertConversationSettingExtInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.ext(map);
        UpsertConversationSettingExtInfoRequestBody upsertConversationSettingExtInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.upsert_conversation_setting_ext_info_body(upsertConversationSettingExtInfoRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        final String str = (String) requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem) && 1 != 0) {
            ConversationSettingInfo conversationSettingInfo = requestItem.e.body.upsert_conversation_setting_ext_info_body.setting_info;
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            String str2 = conversationSettingInfo.conversation_id;
            conversationSettingInfo.conversation_type.intValue();
            final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str2);
            com.bytedance.im.core.model.ConversationSettingInfo conversationSettingInfoI3 = getConvertUtils().i3(null, conversationSettingInfo);
            if (conversationK3 != null) {
                conversationK3.setSettingInfo(conversationSettingInfoI3);
                ConversationExtUtilKt.LJJIIJ(conversationK3, this.imSdkContext);
                writeKvDB("UpsertConversationSettingExt", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14e7
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        UpsertConversationSettingExtHandler upsertConversationSettingExtHandler = this.a;
                        Conversation conversation = conversationK3;
                        return Integer.valueOf(upsertConversationSettingExtHandler.getIMConversationKvDaoDelegate().insertOrUpdateKV(conversation.getConversationId(), ConversationExtUtilKt.LJFF(conversation, upsertConversationSettingExtHandler.imSdkContext)));
                    }
                });
            }
            getIMConversationSettingDaoDelegate().insertOrUpdate(conversationSettingInfoI3);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationSettingExtHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UpsertConversationSettingExtHandler upsertConversationSettingExtHandler = UpsertConversationSettingExtHandler.this;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    String str3 = str;
                    Conversation conversation = conversationK3;
                    if (conversation != null) {
                        ConversationListModel conversationListModel = upsertConversationSettingExtHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation);
                        builder.LIZ.LIZJ = true;
                        builder.withOldReason(5);
                        builder.withNewReason(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE);
                        builder.from("UpsertConversationSettingExtHandler");
                        conversationListModel.k1(builder.build());
                        upsertConversationSettingExtHandler.n3(conversation);
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str3);
                        iMEventMonitorBuilderLJI.LIZ();
                    } else {
                        upsertConversationSettingExtHandler.k3(RequestItem.g3(upsertConversationSettingExtHandler.imSdkContext, -1015));
                    }
                    runnable2.run();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationSettingExtHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UpsertConversationSettingExtHandler upsertConversationSettingExtHandler = UpsertConversationSettingExtHandler.this;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                String str3 = str;
                upsertConversationSettingExtHandler.k3(requestItem2);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str3);
                iMEventMonitorBuilderLJI.LIZ();
            }
        });
    }
}
