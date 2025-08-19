package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class VisibleMessageCmdProcessor$getMsgAndNotify$1 implements IRequestListener<Message> {
    public final /* synthetic */ VisibleMessageCmdProcessor a;

    public VisibleMessageCmdProcessor$getMsgAndNotify$1(VisibleMessageCmdProcessor visibleMessageCmdProcessor) {
        this.a = visibleMessageCmdProcessor;
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        VisibleMessageCmdProcessor visibleMessageCmdProcessor = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisibleMessageCmdProcessorhandleMsgVisible GetMessageById 失败 = ");
        sb.append(error);
        visibleMessageCmdProcessor.logi(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Message message) {
        final Message message2 = message;
        VisibleMessageCmdProcessor visibleMessageCmdProcessor = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisibleMessageCmdProcessorhandleMsgVisible GetMessageById 成功 = ");
        sb.append(message2);
        visibleMessageCmdProcessor.logi(StringBuilderCache.release(sb));
        if (message2 != null) {
            ObserverUtils observerUtils = this.a.getObserverUtils();
            observerUtils.getClass();
            observerUtils.onUpdateMessage(Collections.singletonList(message2), 9);
            final VisibleMessageCmdProcessor visibleMessageCmdProcessor2 = this.a;
            visibleMessageCmdProcessor2.executeWrite("UPDATE_MSG_BY_SINGLE_PULL", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.VisibleMessageCmdProcessor$getMsgAndNotify$1$onSuccess$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final boolean z;
                    final VisibleMessageCmdProcessor visibleMessageCmdProcessor3 = visibleMessageCmdProcessor2;
                    final Message message3 = message2;
                    final boolean zH3 = visibleMessageCmdProcessor3.getCmdMsgProcessorProvider().h3().h3(message3);
                    final Conversation conversation = visibleMessageCmdProcessor3.getIMConversationDaoDelegate().getConversation(message3.getConversationId());
                    if (conversation != null && conversation.getLastMessage() != null) {
                        long jComputeUnreadCount = visibleMessageCmdProcessor3.getIMConversationDaoDelegate().computeUnreadCount(conversation);
                        if (jComputeUnreadCount != conversation.getUnreadCount()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        conversation.setUnreadCount(jComputeUnreadCount);
                        if (Intrinsics.areEqual(message3.getUuid(), conversation.getLastMessage().getUuid()) && message3.getIndex() > conversation.getLastMessageIndex()) {
                            conversation.setLastMessage(message3);
                            conversation.setLastMessageIndex(message3.getIndex());
                            z = true;
                        }
                        if (ImSdkHighFreqSqlOpt2AB.LIZ(visibleMessageCmdProcessor3.imSdkContext)) {
                            DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                            builder.LJIILJJIL = true;
                            builder.LJIILL = true;
                            builder.LIZIZ();
                            visibleMessageCmdProcessor3.getIMConversationDaoDelegate().LJJIJIL(conversation, builder.LIZ());
                        } else {
                            visibleMessageCmdProcessor3.getIMConversationDaoDelegate().updateConversation(conversation);
                        }
                        visibleMessageCmdProcessor3.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.VisibleMessageCmdProcessor$updateMsgBySinglePullInner$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                visibleMessageCmdProcessor3.getObserverUtils().onUpdateMessage(CollectionsKt__CollectionsJVMKt.listOf(message3), -1);
                                if (z || zH3) {
                                    ConversationListModel conversationListModel = visibleMessageCmdProcessor3.getConversationListModel();
                                    UpdateConversationInfo.Builder builder2 = new UpdateConversationInfo.Builder();
                                    builder2.LIZ.conversations = new Conversation[]{conversation};
                                    builder2.withOldReason(2);
                                    builder2.from("CommandMessage_updateMsgBySinglePull");
                                    conversationListModel.k1(builder2.build());
                                }
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        this.a.logi("VisibleMessageCmdProcessorhandleMsgVisible 消息入库失败");
    }
}
