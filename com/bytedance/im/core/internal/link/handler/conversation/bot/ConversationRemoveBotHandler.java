package com.bytedance.im.core.internal.link.handler.conversation.bot;

import android.util.Pair;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.bot.ConversationRemoveBotHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.ConversationRemoveBotsResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ResponseBody;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public final class ConversationRemoveBotHandler extends IMBaseHandler<List<ChatBot>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    public ConversationRemoveBotHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.REMOVE_CONVERSATION_BOTS.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.conversation_remove_bots_body != null && requestItem.e.body.conversation_remove_bots_body.status != null && requestItem.e.body.conversation_remove_bots_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue()) {
            return true;
        }
        return false;
    }

    public ConversationRemoveBotHandler(IMSdkContext iMSdkContext, IRequestListener<List<ChatBot>> iRequestListener) {
        super(IMCMD.REMOVE_CONVERSATION_BOTS.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.14gH] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        boolean z;
        Object arrayList;
        final ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        final String str = (String) requestItem.k3(0);
        Object[] objArr = requestItem.c;
        if (objArr != null && 1 < objArr.length) {
            arrayList = objArr[1];
        } else {
            arrayList = new ArrayList();
        }
        final List list = (List) arrayList;
        final int iL3 = requestItem.l3();
        ResponseBody responseBody = requestItem.e.body;
        if (responseBody != null) {
            conversationRemoveBotsResponseBody = responseBody.conversation_remove_bots_body;
        } else {
            conversationRemoveBotsResponseBody = null;
        }
        if (z) {
            ITaskRunnable iTaskRunnable = new ITaskRunnable(list, conversationRemoveBotsResponseBody, str, iL3) { // from class: X.14gp
                public final /* synthetic */ List b;
                public final /* synthetic */ ConversationRemoveBotsResponseBody c;
                public final /* synthetic */ String d;

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    ConversationRemoveBotHandler conversationRemoveBotHandler = this.a;
                    List list2 = this.b;
                    ConversationRemoveBotsResponseBody conversationRemoveBotsResponseBody2 = this.c;
                    String str2 = this.d;
                    if (list2 != null) {
                        conversationRemoveBotHandler.getClass();
                        List<Long> list3 = conversationRemoveBotsResponseBody2.failed_bots;
                        if (list3 != null) {
                            list2.removeAll(list3);
                        }
                    }
                    Conversation conversationK3 = conversationRemoveBotHandler.getIMConversationDaoReadDelegate().k3(str2);
                    ArrayList arrayList2 = new ArrayList();
                    if (conversationK3 != null && list2 != null && list2.size() > 0) {
                        arrayList2 = new ArrayList();
                        for (ChatBot chatBot : conversationK3.getChatBots()) {
                            if (list2.contains(chatBot.getUid())) {
                                arrayList2.add(chatBot);
                            }
                        }
                        ConversationExtUtilKt.LJIILL(conversationK3, conversationRemoveBotHandler.imSdkContext, list2);
                    }
                    return new Pair(conversationK3, arrayList2);
                }
            };
            final ?? r3 = new ITaskCallback() { // from class: X.14gH
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    ConversationRemoveBotHandler conversationRemoveBotHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    String str2 = str;
                    Runnable runnable2 = runnable;
                    Pair pair = (Pair) obj;
                    conversationRemoveBotHandler.getClass();
                    if (pair.first != null) {
                        ConversationListModel conversationListModel = conversationRemoveBotHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.withConversation((Conversation) pair.first);
                        builder.withOldReason(15);
                        builder.withNewReason(IMEnum.ConversationChangeReason.BOT_CHANGE);
                        builder.from("ConversationRemoveBotHandler");
                        builder.LIZ.LIZJ = true;
                        conversationListModel.k1(builder.build());
                    }
                    conversationRemoveBotHandler.p3(pair.second, requestItem2);
                    IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, true);
                    iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str2);
                    iMEventMonitorBuilderLJI.LIZJ.put("count", Integer.valueOf(((List) pair.second).size()));
                    iMEventMonitorBuilderLJI.LIZ();
                    runnable2.run();
                }
            };
            final Pair pair = (Pair) iTaskRunnable.LJLJLLL();
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14go
                @Override // java.lang.Runnable
                public final void run() {
                    r3.LLIIJI(pair);
                }
            });
            return;
        }
        k3(requestItem);
        IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem, false);
        iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str);
        iMEventMonitorBuilderLJI.LIZ();
    }
}
