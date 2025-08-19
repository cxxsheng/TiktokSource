package com.bytedance.im.core.internal.link.handler.conversation;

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
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.ConversationSettingInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes37.dex */
public class UpsertConversationBoxSettingExtHandler extends IMBaseHandler<Conversation> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(4194304)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public UpsertConversationBoxSettingExtHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.upsert_conversation_setting_ext_info_body != null && requestItem.e.body.upsert_conversation_setting_ext_info_body.status != null && requestItem.e.body.upsert_conversation_setting_ext_info_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.upsert_conversation_setting_ext_info_body.setting_info != null) {
            return true;
        }
        return false;
    }

    public UpsertConversationBoxSettingExtHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        final String str = (String) requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem) && 1 != 0) {
            ConversationSettingInfo conversationSettingInfo = requestItem.e.body.upsert_conversation_setting_ext_info_body.setting_info;
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            conversationSettingInfo.conversation_type.intValue();
            final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
            com.bytedance.im.core.model.ConversationSettingInfo conversationSettingInfoI3 = getConvertUtils().i3(null, conversationSettingInfo);
            if (conversationK3 != null) {
                conversationK3.setSettingInfo(conversationSettingInfoI3);
            }
            getIMConversationSettingDaoDelegate().insertOrUpdate(conversationSettingInfoI3);
            Map<String, String> ext = conversationSettingInfoI3.getExt();
            if (ext != null && ext.get("a:s_is_folded") != null) {
                if (String.valueOf(0).equals(String.valueOf(ext.get("a:s_is_folded")))) {
                    getIMConversationDaoDelegate().addOrRemoveConversationFromFoldBox(str, 0);
                } else if (String.valueOf(1).equals(String.valueOf(ext.get("a:s_is_folded")))) {
                    getIMConversationDaoDelegate().addOrRemoveConversationFromFoldBox(str, 1);
                }
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationBoxSettingExtHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UpsertConversationBoxSettingExtHandler upsertConversationBoxSettingExtHandler = UpsertConversationBoxSettingExtHandler.this;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    String str2 = str;
                    Conversation conversation = conversationK3;
                    if (conversation != null) {
                        upsertConversationBoxSettingExtHandler.n3(conversation);
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                        iMEventMonitorBuilderLJI.LIZ();
                    } else {
                        upsertConversationBoxSettingExtHandler.k3(RequestItem.g3(upsertConversationBoxSettingExtHandler.imSdkContext, -1015));
                    }
                    runnable2.run();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertConversationBoxSettingExtHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UpsertConversationBoxSettingExtHandler upsertConversationBoxSettingExtHandler = UpsertConversationBoxSettingExtHandler.this;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                String str2 = str;
                upsertConversationBoxSettingExtHandler.k3(requestItem2);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                iMEventMonitorBuilderLJI.LIZ();
            }
        });
    }
}
