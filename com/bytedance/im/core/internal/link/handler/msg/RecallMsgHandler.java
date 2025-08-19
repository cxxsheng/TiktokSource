package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.msg.RecallMsgHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RecallMessageRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public final class RecallMsgHandler extends IMBaseHandler<Message> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(524288)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public RecallMsgHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.RECALL_MESSAGE.getValue(), iMSdkContext);
    }

    public final Boolean F3(Message message) {
        boolean zUpdateMessage;
        Map<String, String> ext = message.getExt();
        ext.put("s:is_recalled", "true");
        Conversation conversation = getConversationListModel().getConversation(message.getConversationId());
        if (conversation != null && conversation.getMember() != null) {
            ext.put("s:recall_role", String.valueOf(conversation.getMember().getRole()));
        }
        message.putExt(ext);
        message.addLocalExt("s:text_recall_timestamp", String.valueOf(System.currentTimeMillis()));
        message.setNeedBuildFtsIndex(0);
        List<Long> mentionIds = message.getMentionIds();
        if (mentionIds != null && !mentionIds.isEmpty() && getIMMentionDaoDelegate().delete(message.getConversationId(), message.getUuid())) {
            ConversationListModel conversationListModel = getConversationListModel();
            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
            String conversationId = message.getConversationId();
            message.getConversationType();
            builder.withConversation(iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(conversationId));
            builder.withOldReason(2);
            builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
            builder.from("RecallMsgHandler");
            builder.LIZ.LIZJ = true;
            conversationListModel.k1(builder.build());
        }
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            DbUpdateMessageParam.Builder builderLIZIZ = DbUpdateMessageParam.LIZIZ();
            builderLIZIZ.LJI = true;
            builderLIZIZ.LIZJ = true;
            builderLIZIZ.LJII = true;
            zUpdateMessage = getIMMsgDaoDelegate().LJJIZ(message, builderLIZIZ.LIZ());
        } else {
            zUpdateMessage = getIMMsgDaoDelegate().updateMessage(message);
        }
        return Boolean.valueOf(zUpdateMessage);
    }

    public final void G3(final Message message) {
        message.getConversationId();
        getMessageUtils().getClass();
        if (MessageUtils.u3(message)) {
            Conversation conversation = getConversationListModel().getConversation(message.getConversationId());
            if (conversation == null) {
                l3(IMError.LIZ(RequestItem.g3(this.imSdkContext, -1017)));
                return;
            }
            RecallMessageRequestBody.Builder builder = new RecallMessageRequestBody.Builder();
            builder.conversation_id(message.getConversationId());
            builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
            builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
            builder.server_message_id(Long.valueOf(message.getMsgId()));
            if (message.getSubConversationShortId() > 0) {
                builder.sub_conversation_short_id(Long.valueOf(message.getSubConversationShortId()));
            }
            RequestBody.Builder builder2 = new RequestBody.Builder();
            builder2.recall_message_body(builder.build());
            B3(conversation.getInboxType(), builder2.build(), message);
            return;
        }
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14iz
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return this.a.F3(message);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14iy
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                RecallMsgHandler recallMsgHandler = this.a;
                Message message2 = message;
                recallMsgHandler.getClass();
                if (((Boolean) obj).booleanValue()) {
                    recallMsgHandler.n3(message2);
                    recallMsgHandler.getObserverUtils().onRecallMessage(message2);
                } else {
                    recallMsgHandler.k3(RequestItem.g3(recallMsgHandler.imSdkContext, -3001));
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("RecallMsgHandler_handleRecall", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public RecallMsgHandler(IMSdkContext iMSdkContext, IRequestListener<Message> iRequestListener) {
        super(IMCMD.RECALL_MESSAGE.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        boolean zP3 = requestItem.p3();
        final Message message = (Message) requestItem.k3(0);
        if (zP3) {
            final boolean zBooleanValue = F3(message).booleanValue();
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.msg.RecallMsgHandler.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecallMsgHandler recallMsgHandler = RecallMsgHandler.this;
                    Message message2 = message;
                    if (zBooleanValue) {
                        recallMsgHandler.n3(message2);
                        recallMsgHandler.getObserverUtils().onRecallMessage(message2);
                    } else {
                        recallMsgHandler.k3(RequestItem.g3(recallMsgHandler.imSdkContext, -3001));
                    }
                }
            });
        } else {
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.msg.RecallMsgHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecallMsgHandler.this.k3(requestItem);
                }
            });
        }
    }
}
