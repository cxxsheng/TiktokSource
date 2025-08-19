package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.common.profilesdk.ProfileManager;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UpsertStrangerBoxSettingExtHandler extends IMBaseHandler<Conversation> {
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

    public UpsertStrangerBoxSettingExtHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Intrinsics.checkNotNull(requestItem);
        if (requestItem.e.body != null && requestItem.e.body.upsert_conversation_setting_ext_info_body != null && requestItem.e.body.upsert_conversation_setting_ext_info_body.status != null) {
            Integer num = requestItem.e.body.upsert_conversation_setting_ext_info_body.status;
            int value = ConversationOperationStatus.OP_SUCCEED.getValue();
            if (num != null && num.intValue() == value && requestItem.e.body.upsert_conversation_setting_ext_info_body.setting_info != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpsertStrangerBoxSettingExtHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> listener) {
        super(IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO.getValue(), iMSdkContext, listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem item, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(item, "item");
        final String str = (String) item.k3(0);
        if (str == null) {
            str = "";
        }
        if (item.p3() && z3(item) && 1 != 0) {
            ConversationSettingInfo conversationSettingInfo = item.e.body.upsert_conversation_setting_ext_info_body.setting_info;
            Intrinsics.checkNotNull(conversationSettingInfo);
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            Integer conversation_type = conversationSettingInfo.conversation_type;
            Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
            conversation_type.intValue();
            final Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str);
            com.bytedance.im.core.model.ConversationSettingInfo conversationSettingInfoI3 = getConvertUtils().i3(null, conversationSettingInfo);
            if (conversationK3 != null) {
                conversationK3.setSettingInfo(conversationSettingInfoI3);
            }
            getIMConversationSettingDaoDelegate().insertOrUpdate(conversationSettingInfoI3);
            Map<String, String> ext = conversationSettingInfoI3.getExt();
            if (ext != null && ext.get("a:is_in_stranger_box") != null) {
                if (Intrinsics.areEqual("0", String.valueOf(ext.get("a:is_in_stranger_box")))) {
                    getIMConversationDaoDelegate().moveOutConversationFromStrangerBox(str, 0);
                } else if (Intrinsics.areEqual(ProfileManager.VERSION, String.valueOf(ext.get("a:is_in_stranger_box")))) {
                    getIMConversationDaoDelegate().moveOutConversationFromStrangerBox(str, 1);
                }
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertStrangerBoxSettingExtHandler$handleResponse$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UpsertStrangerBoxSettingExtHandler upsertStrangerBoxSettingExtHandler = this.a;
                    RequestItem requestItem = item;
                    Runnable runnable2 = runnable;
                    Intrinsics.checkNotNull(runnable2);
                    String str2 = str;
                    Conversation conversation = conversationK3;
                    if (conversation != null) {
                        upsertStrangerBoxSettingExtHandler.n3(conversation);
                        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, true);
                        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                        iMEventMonitorBuilderLJI.LIZ();
                    } else {
                        upsertStrangerBoxSettingExtHandler.k3(RequestItem.g3(upsertStrangerBoxSettingExtHandler.imSdkContext, -1015));
                    }
                    runnable2.run();
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.UpsertStrangerBoxSettingExtHandler$handleResponse$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UpsertStrangerBoxSettingExtHandler upsertStrangerBoxSettingExtHandler = this.a;
                RequestItem requestItem = item;
                Runnable runnable2 = runnable;
                Intrinsics.checkNotNull(runnable2);
                String str2 = str;
                upsertStrangerBoxSettingExtHandler.k3(requestItem);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                iMEventMonitorBuilderLJI.LIZ();
            }
        });
    }
}
