package com.bytedance.im.core.stranger.handler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MarkStrangerConversationReadRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.stranger.handler.StrangerMarkReadHandler;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class StrangerMarkReadHandler extends IMBaseHandler<Boolean> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        return true;
    }

    public StrangerMarkReadHandler(IMSdkContext iMSdkContext) {
        this(iMSdkContext, null);
    }

    public final void F3(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation == null) {
            k3(RequestItem.g3(this.imSdkContext, -1017));
            return;
        }
        MarkStrangerConversationReadRequestBody.Builder builder = new MarkStrangerConversationReadRequestBody.Builder();
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        MarkStrangerConversationReadRequestBody markStrangerConversationReadRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.mark_stranger_conversation_read_body(markStrangerConversationReadRequestBodyBuild);
        B3(conversation.getInboxType(), builder2.build(), new Object[0]);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14ik
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                StrangerMarkReadHandler strangerMarkReadHandler = this.a;
                String str2 = str;
                Conversation conversationJ3 = strangerMarkReadHandler.getIMConversationDaoReadDelegate().j3(str2, "StrangerMark");
                if (conversationJ3 != null && conversationJ3.getUnreadCount() > 0) {
                    long readIndex = conversationJ3.getReadIndex();
                    conversationJ3.setUnreadCount(0L);
                    conversationJ3.setBizUnreadCount(0L);
                    conversationJ3.setReadIndex(conversationJ3.getLastMessageIndex());
                    conversationJ3.setReadIndexV2(conversationJ3.getMaxIndexV2());
                    conversationJ3.setReadBadgeCount(conversationJ3.getBadgeCount());
                    conversationJ3.setUnreadSelfMentionedMessages(null);
                    conversationJ3.setB2cInfoMessage(null);
                    if (strangerMarkReadHandler.getIMConversationDaoDelegate().updateConversationRead(conversationJ3)) {
                        strangerMarkReadHandler.getIMMentionDaoDelegate().deleteAll(str2);
                        strangerMarkReadHandler.getIMMsgDaoDelegate().markLocalMsgRead(str2, readIndex, conversationJ3.getReadIndex());
                        return conversationJ3;
                    }
                }
                return null;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14im
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                StrangerMarkReadHandler strangerMarkReadHandler = this.a;
                String str2 = str;
                Conversation conversation2 = (Conversation) obj;
                if (conversation2 != null) {
                    Conversation conversation3 = strangerMarkReadHandler.getConversationListModel().getConversation(str2);
                    if (conversation3 != null) {
                        conversation3.setUnreadCount(conversation2.getUnreadCount());
                        conversation3.setBizUnreadCount(conversation2.getBizUnreadCount());
                        conversation3.setReadIndex(conversation2.getReadIndex());
                        conversation3.setReadIndexV2(conversation2.getReadIndexV2());
                        conversation3.setReadBadgeCount(conversation2.getReadBadgeCount());
                        if (conversation3.getReadBadgeCount() > 0) {
                            conversation3.getLocalExt().put("s:read_badge_count_update", ProfileManager.VERSION);
                        }
                        conversation3.setUnreadSelfMentionedMessages(conversation2.getUnreadSelfMentionedMessages());
                        conversation3.setB2cInfoMessage(conversation2.getB2cInfoMessage());
                        ConversationListModel conversationListModel = strangerMarkReadHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder3 = new UpdateConversationInfo.Builder();
                        builder3.withConversation(conversation3);
                        builder3.withOldReason(3);
                        builder3.withNewReason(IMEnum.ConversationChangeReason.MARK_READ);
                        builder3.from("StrangerMarkReadHandler mark");
                        builder3.LIZ.LIZJ = true;
                        conversationListModel.k1(builder3.build());
                        return;
                    }
                    return;
                }
                strangerMarkReadHandler.getClass();
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("StrangerMarkReadHandler_mark", DbType.MSG, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    public StrangerMarkReadHandler(IMSdkContext iMSdkContext, IRequestListener<Boolean> iRequestListener) {
        super(IMCMD.MARK_STRANGER_CONVERSATION_READ.getValue(), iMSdkContext, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        if (requestItem.p3()) {
            n3(Boolean.TRUE);
            IMMonitor.LJI(requestItem, true).LIZ();
        } else {
            k3(requestItem);
            IMMonitor.LJI(requestItem, false).LIZ();
        }
    }
}
