package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.msg.MarkMessageHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class MarkMessageHandler extends IMBaseHandler<Long> {
    public String d;

    public MarkMessageHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.MARK_MESSAGE.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.mark_message_body != null) {
            return true;
        }
        return false;
    }

    public MarkMessageHandler(IMSdkContext iMSdkContext, IRequestListener<Long> iRequestListener) {
        super(IMCMD.MARK_MESSAGE.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (z3(requestItem) && requestItem.p3()) {
            final Long l = requestItem.e.body.mark_message_body.server_message_id;
            n3(l);
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14dp
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    String conversationId;
                    final MarkMessageHandler markMessageHandler = this.a;
                    Message messageLJJZZI = markMessageHandler.getIMMsgDaoDelegate().LJJZZI(l.longValue(), markMessageHandler.d);
                    if (messageLJJZZI != null) {
                        conversationId = messageLJJZZI.getConversationId();
                    } else {
                        conversationId = "";
                    }
                    Conversation conversation = markMessageHandler.getConversationListModel().getConversation(conversationId);
                    if (conversation != null) {
                        markMessageHandler.getIMHandlerCenter().pullMarkMessage(conversation.getConversationId(), conversation.getConversationShortId(), conversation.getConversationType(), 0L, 5, false, ActionType.CONV_TOP_MSG, new IRequestListener<MarkMessageListModel>() { // from class: com.bytedance.im.core.internal.link.handler.msg.MarkMessageHandler.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String string;
                                MarkMessageHandler markMessageHandler2 = MarkMessageHandler.this;
                                if (iMError != null) {
                                    string = iMError.toString();
                                } else {
                                    string = "";
                                }
                                markMessageHandler2.loge(string);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(MarkMessageListModel markMessageListModel) {
                                MarkMessageHandler markMessageHandler2 = MarkMessageHandler.this;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pull mark success: ");
                                sb.append(markMessageListModel);
                                markMessageHandler2.logi(StringBuilderCache.release(sb));
                            }
                        });
                        return null;
                    }
                    return null;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14do
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("MarkMessageHandler_handleResponse", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mark success, msgId: ");
            sb.append(l);
            logi(StringBuilderCache.release(sb));
        }
    }
}
