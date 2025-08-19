package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationCoreInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.UpsertConversationCoreExtInfoRequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes37.dex */
public final class UpsertConversationCoreExtHandler extends IMBaseHandler<Conversation> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(8388608)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public UpsertConversationCoreExtHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.upsert_conversation_core_ext_info_body != null && requestItem.e.body.upsert_conversation_core_ext_info_body.status != null && requestItem.e.body.upsert_conversation_core_ext_info_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.upsert_conversation_core_ext_info_body.core_info != null) {
            return true;
        }
        return false;
    }

    public UpsertConversationCoreExtHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO.getValue(), iMSdkContext, iRequestListener);
    }

    public final long upsertCoreExt(String str, Map<String, String> map) {
        if (map == null) {
            return -1L;
        }
        Conversation conversation = getConversationListModel().getConversation(str);
        UpsertConversationCoreExtInfoRequestBody.Builder builder = new UpsertConversationCoreExtInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.ext(map);
        UpsertConversationCoreExtInfoRequestBody upsertConversationCoreExtInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.upsert_conversation_core_ext_info_body(upsertConversationCoreExtInfoRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        final String str = (String) requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem) && 1 != 0) {
            ConversationCoreInfo conversationCoreInfo = requestItem.e.body.upsert_conversation_core_ext_info_body.core_info;
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            conversationCoreInfo.conversation_type.intValue();
            final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
            com.bytedance.im.core.model.ConversationCoreInfo conversationCoreInfoH3 = getConvertUtils().h3(str, null, conversationCoreInfo);
            if (conversationK3 != null) {
                conversationK3.setCoreInfo(conversationCoreInfoH3);
            }
            getIMConversationCoreDaoDelegate().insertOrUpdate(conversationCoreInfoH3);
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationCoreExtHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UpsertConversationCoreExtHandler upsertConversationCoreExtHandler = UpsertConversationCoreExtHandler.this;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    String str2 = str;
                    Conversation conversation = conversationK3;
                    if (conversation != null) {
                        ConversationListModel conversationListModel = upsertConversationCoreExtHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation);
                        builder.LIZ.LIZJ = true;
                        builder.withOldReason(5);
                        builder.withNewReason(IMEnum.ConversationChangeReason.CORE_INFO_CHANGE);
                        builder.from("UpsertConversationCoreExtHandler");
                        conversationListModel.k1(builder.build());
                        upsertConversationCoreExtHandler.n3(conversation);
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                        iMEventMonitorBuilderLJI.LIZ();
                    } else {
                        upsertConversationCoreExtHandler.k3(RequestItem.g3(upsertConversationCoreExtHandler.imSdkContext, -1015));
                    }
                    runnable2.run();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationCoreExtHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UpsertConversationCoreExtHandler upsertConversationCoreExtHandler = UpsertConversationCoreExtHandler.this;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                String str2 = str;
                upsertConversationCoreExtHandler.k3(requestItem2);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                iMEventMonitorBuilderLJI.LIZ();
            }
        });
    }
}
