package com.bytedance.im.core.internal.link.handler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.CreateSubConversationResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes37.dex */
public final class CreateSubConversationHandler extends IMBaseHandler<ConversationSubInfo> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    public CreateSubConversationHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.CREATE_SUB_CONVERSATION.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.create_sub_conversation_body != null && requestItem.e.body.create_sub_conversation_body.status != null && requestItem.e.body.create_sub_conversation_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.create_sub_conversation_body.sub_conversation != null) {
            return true;
        }
        return false;
    }

    public CreateSubConversationHandler(IMSdkContext iMSdkContext, IRequestListener<ConversationSubInfo> iRequestListener) {
        super(IMCMD.CREATE_SUB_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        if (requestItem.p3() && z3(requestItem)) {
            final CreateSubConversationResponseBody createSubConversationResponseBody = requestItem.e.body.create_sub_conversation_body;
            execute("CreateSubConversationHandler_handleResponse", new ITaskRunnable<ConversationSubInfo>() { // from class: com.bytedance.im.core.internal.link.handler.CreateSubConversationHandler.1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final ConversationSubInfo LJLJLLL() {
                    try {
                        ConversationSubInfo conversationSubInfoF3 = GetSubConversationInfoHandler.F3(CreateSubConversationHandler.this.imSdkContext, createSubConversationResponseBody.sub_conversation, "CreateSubConversationHandler");
                        if (conversationSubInfoF3 != null) {
                            return conversationSubInfoF3;
                        }
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.CreateSubConversationHandler$1", "oru", "java/lang/Exception", ProfileManager.VERSION);
                        CreateSubConversationHandler.this.loge("CreateSubConversationHandler saveConversation", e);
                        return null;
                    }
                }
            }, new ITaskCallback<ConversationSubInfo>() { // from class: com.bytedance.im.core.internal.link.handler.CreateSubConversationHandler.2
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(ConversationSubInfo conversationSubInfo) {
                    ConversationSubInfo conversationSubInfo2 = conversationSubInfo;
                    if (conversationSubInfo2 != null) {
                        CreateSubConversationHandler.this.imSdkContext.LJIIIZ().LJIILL().l3(conversationSubInfo2.getParentConversationId(), new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.CreateSubConversationHandler.2.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                CreateSubConversationHandler createSubConversationHandler = CreateSubConversationHandler.this;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("CreateSubConversationHandler getConversationAsync : ");
                                sb.append(iMError);
                                createSubConversationHandler.loge(StringBuilderCache.release(sb));
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation) {
                                Conversation conversation2 = conversation;
                                if (conversation2 != null) {
                                    ConversationListModel conversationListModel = CreateSubConversationHandler.this.getConversationListModel();
                                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                    builder.withOldReason(17);
                                    builder.withConversation(conversation2);
                                    builder.from("CreateSubConversationHandler_onSuccess");
                                    conversationListModel.k1(builder.build());
                                }
                            }
                        });
                        CreateSubConversationHandler.this.p3(conversationSubInfo2, requestItem);
                    } else {
                        CreateSubConversationHandler createSubConversationHandler = CreateSubConversationHandler.this;
                        createSubConversationHandler.k3(RequestItem.g3(createSubConversationHandler.imSdkContext, -3001));
                    }
                    runnable.run();
                }
            });
        } else {
            k3(requestItem);
            IMMonitor.LJI(requestItem, false).LIZ();
        }
    }
}
