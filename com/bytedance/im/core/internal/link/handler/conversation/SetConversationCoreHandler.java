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
import com.bytedance.im.core.proto.SetConversationCoreInfoRequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public final class SetConversationCoreHandler extends IMBaseHandler<Conversation> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(1048576)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public SetConversationCoreHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SET_CONVERSATION_CORE_INFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.set_conversation_core_info_body != null && requestItem.e.body.set_conversation_core_info_body.status != null && requestItem.e.body.set_conversation_core_info_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.set_conversation_core_info_body.conversation_core_info != null) {
            return true;
        }
        return false;
    }

    public SetConversationCoreHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.SET_CONVERSATION_CORE_INFO.getValue(), iMSdkContext, iRequestListener);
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
        final String str2 = (String) requestItem.k3(1);
        final Conversation conversationK3 = null;
        if (z) {
            ConversationCoreInfo conversationCoreInfo = requestItem.e.body.set_conversation_core_info_body.conversation_core_info;
            if (conversationCoreInfo != null) {
                com.bytedance.im.core.model.ConversationCoreInfo conversationCoreInfoH3 = getConvertUtils().h3(conversationCoreInfo.conversation_id, getIMConversationCoreDaoDelegate().get(conversationCoreInfo.conversation_id), conversationCoreInfo);
                getIMConversationCoreDaoDelegate().insertOrUpdate(conversationCoreInfoH3);
                IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
                String str3 = conversationCoreInfo.conversation_id;
                conversationCoreInfo.conversation_type.intValue();
                conversationK3 = iMConversationDaoReadDelegate.k3(str3);
                if (conversationK3 != null) {
                    conversationK3.setCoreInfo(conversationCoreInfoH3);
                }
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.SetConversationCoreHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SetConversationCoreHandler setConversationCoreHandler = SetConversationCoreHandler.this;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    String str4 = str;
                    String str5 = str2;
                    Conversation conversation = conversationK3;
                    if (conversation != null) {
                        ConversationListModel conversationListModel = setConversationCoreHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation(conversation);
                        builder.withOldReason(5);
                        builder.withNewReason(IMEnum.ConversationChangeReason.CORE_INFO_CHANGE);
                        builder.from("SetConversationCoreHandler");
                        builder.LIZ.LIZJ = true;
                        conversationListModel.k1(builder.build());
                        setConversationCoreHandler.p3(conversation, requestItem2);
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str4);
                        iMEventMonitorBuilderLJI.LIZJ.put("keys", str5);
                        iMEventMonitorBuilderLJI.LIZ();
                    } else {
                        setConversationCoreHandler.k3(RequestItem.g3(setConversationCoreHandler.imSdkContext, -3001));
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
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.SetConversationCoreHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SetConversationCoreHandler setConversationCoreHandler = SetConversationCoreHandler.this;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                String str4 = str;
                String str5 = str2;
                setConversationCoreHandler.k3(requestItem2);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str4);
                iMEventMonitorBuilderLJI.LIZJ.put("keys", str5);
                iMEventMonitorBuilderLJI.LIZ();
            }
        });
    }

    public final long F3(String str, String str2, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        Conversation conversation = getConversationListModel().getConversation(str);
        SetConversationCoreInfoRequestBody.Builder builder = new SetConversationCoreInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.desc(str2);
        builder.ext(map);
        builder.is_desc_set(Boolean.TRUE);
        SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.set_conversation_core_info_body(setConversationCoreInfoRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str, "s:desc");
    }

    public final long G3(String str, String str2, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        Conversation conversation = getConversationListModel().getConversation(str);
        SetConversationCoreInfoRequestBody.Builder builder = new SetConversationCoreInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.icon(str2);
        builder.ext(map);
        builder.is_icon_set(Boolean.TRUE);
        SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.set_conversation_core_info_body(setConversationCoreInfoRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str, "s:icon");
    }

    public final long H3(String str, String str2, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        Conversation conversation = getConversationListModel().getConversation(str);
        SetConversationCoreInfoRequestBody.Builder builder = new SetConversationCoreInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.ext(map);
        builder.name(str2);
        builder.is_name_set(Boolean.TRUE);
        SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.set_conversation_core_info_body(setConversationCoreInfoRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str, "s:name");
    }

    public final long I3(String str, String str2, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        Conversation conversation = getConversationListModel().getConversation(str);
        SetConversationCoreInfoRequestBody.Builder builder = new SetConversationCoreInfoRequestBody.Builder();
        builder.conversation_id(str);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.notice(str2);
        builder.ext(map);
        builder.is_notice_set(Boolean.TRUE);
        SetConversationCoreInfoRequestBody setConversationCoreInfoRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.set_conversation_core_info_body(setConversationCoreInfoRequestBodyBuild);
        return B3(conversation.getInboxType(), builder2.build(), str, "s:notice");
    }
}
