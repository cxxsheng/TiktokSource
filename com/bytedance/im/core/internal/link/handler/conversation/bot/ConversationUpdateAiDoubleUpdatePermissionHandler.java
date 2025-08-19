package com.bytedance.im.core.internal.link.handler.conversation.bot;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.bot.ConversationUpdateAiDoubleUpdatePermissionHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.IMCMD;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes37.dex */
public class ConversationUpdateAiDoubleUpdatePermissionHandler extends IMBaseHandler<Boolean> {
    public String d;
    public long e;
    public Map<String, String> f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_update_bot_body != null && requestItem.e.body.conversation_update_bot_body.status != null && requestItem.e.body.conversation_update_bot_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue()) {
            return true;
        }
        return false;
    }

    public ConversationUpdateAiDoubleUpdatePermissionHandler(IMSdkContext iMSdkContext, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.UPDATE_CONVERSATION_BOT.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        boolean z;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            p3(Boolean.FALSE, requestItem);
            IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
            iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", requestItem.k3(0));
            iMEventMonitorBuilderLJI.LIZ();
            return;
        }
        Conversation conversation = getConversationListModel().getConversation(this.d);
        if (conversation != null) {
            HashMap map = new HashMap();
            map.put("a:bot_perm", this.f.get("a:bot_perm"));
            ConversationExtUtilKt.LJIJJLI(conversation, this.imSdkContext, Long.valueOf(this.e), map);
            final Pair pair = new Pair(conversation, Long.valueOf(this.e));
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fw
                @Override // java.lang.Runnable
                public final void run() {
                    ConversationUpdateAiDoubleUpdatePermissionHandler conversationUpdateAiDoubleUpdatePermissionHandler = this.a;
                    Pair pair2 = pair;
                    RequestItem requestItem2 = requestItem;
                    Runnable runnable2 = runnable;
                    conversationUpdateAiDoubleUpdatePermissionHandler.getClass();
                    if (pair2.getFirst() != null) {
                        ConversationListModel conversationListModel = conversationUpdateAiDoubleUpdatePermissionHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation((Conversation) pair2.getFirst());
                        builder.withOldReason(23);
                        builder.withNewReason(IMEnum.ConversationChangeReason.UPDATE_BOT_PERMISSION);
                        builder.from("ConversationUpdateAiDoubleUpdatePermissionHandler");
                        builder.LIZ.LIZJ = true;
                        conversationListModel.k1(builder.build());
                    }
                    conversationUpdateAiDoubleUpdatePermissionHandler.p3(Boolean.TRUE, requestItem2);
                    IMEventMonitorBuilder iMEventMonitorBuilderLJI2 = IMMonitor.LJI(requestItem2, true);
                    iMEventMonitorBuilderLJI2.LIZJ.put("conversation_id", requestItem2.k3(0));
                    iMEventMonitorBuilderLJI2.LIZ();
                    runnable2.run();
                }
            });
        }
    }
}
