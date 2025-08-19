package com.bytedance.im.core.stranger.handler;

import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.GetStrangerConversationListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.StrangerConversation;
import com.bytedance.im.core.stranger.handler.StrangerConversationHandler;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class StrangerConversationHandler extends IMBaseHandler<List<Conversation>> {
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(536870912)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_stranger_conversation_body != null) {
            return true;
        }
        return false;
    }

    public StrangerConversationHandler(IMSdkContext iMSdkContext, IPageRequestListener<List<Conversation>> iPageRequestListener) {
        super(IMCMD.GET_STRANGER_CONVERSATION_LIST.getValue(), iMSdkContext, iPageRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        final long jLongValue;
        final boolean z;
        if (requestItem.p3() && z3(requestItem)) {
            GetStrangerConversationListResponseBody getStrangerConversationListResponseBody = requestItem.e.body.get_stranger_conversation_body;
            List<StrangerConversation> list = getStrangerConversationListResponseBody.conversation_list;
            Long l = getStrangerConversationListResponseBody.next_cursor;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            Boolean bool = getStrangerConversationListResponseBody.has_more;
            if (bool != null && bool.booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            int iIntValue = requestItem.e.inbox_type.intValue();
            long jLIZ = KtUtils.LIZ(requestItem);
            if (list != null && !list.isEmpty()) {
                final ArrayList arrayList = new ArrayList();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveStrangerConversation start:");
                sb.append(list.size());
                logi(StringBuilderCache.release(sb));
                for (StrangerConversation strangerConversation : list) {
                    if (strangerConversation != null && !TextUtils.isEmpty(strangerConversation.conversation_id)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("saveStrangerConversation:");
                        sb2.append(strangerConversation.conversation_id);
                        sb2.append(", inbox:");
                        sb2.append(iIntValue);
                        logi(StringBuilderCache.release(sb2));
                        Conversation conversation = getIMConversationDaoDelegate().getConversation(strangerConversation.conversation_id, false);
                        SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(iIntValue, strangerConversation.last_message, true, 1);
                        if (conversation == null) {
                            logi("strangerConversation is new, insert");
                            conversation = getStrangerUtil().convertStrangerConversation(iIntValue, strangerConversation);
                            if (saveMsgResultO3 != null && saveMsgResultO3.message != null) {
                                getStrangerUtil().updateConversationWithLastMsg(conversation, saveMsgResultO3.message);
                            }
                            if (conversation != null) {
                                conversation.setLegalUid(jLIZ);
                                if (getDebugConfigUtils().isDebug()) {
                                    conversation.setLegalFrom("StrangerConversationHandler");
                                }
                            }
                            getIMConversationDaoDelegate().insertConversation(conversation);
                            if (conversation != null) {
                            }
                        } else {
                            logi("strangerConversation already exist, update");
                            getStrangerUtil().updateConversationWithLastMsg(conversation, getIMMsgDaoDelegate().getLastShowMsgOpt(conversation));
                            conversation.setUnreadCount(strangerConversation.unread.intValue());
                            conversation.setStranger(true);
                            getStrangerUtil().updateConversationWithExt(conversation, strangerConversation);
                            getIMConversationDaoDelegate().updateConversation(conversation, true);
                        }
                        arrayList.add(conversation);
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("saveStrangerConversation end:");
                sb3.append(arrayList.size());
                logi(StringBuilderCache.release(sb3));
                final boolean z2 = z;
                final long j = jLongValue;
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14j4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o3(arrayList, j, z2);
                    }
                });
            } else {
                logi("list empty");
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14j3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o3(null, jLongValue, z);
                    }
                });
            }
            IMMonitor.LJI(requestItem, true).LIZ();
            return;
        }
        if (ThreadUtils.LIZIZ()) {
            IMMonitor.LJI(requestItem, false).LIZ();
            k3(requestItem);
        } else {
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14j2
                @Override // java.lang.Runnable
                public final void run() {
                    StrangerConversationHandler strangerConversationHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    strangerConversationHandler.getClass();
                    IMMonitor.LJI(requestItem2, false).LIZ();
                    strangerConversationHandler.k3(requestItem2);
                }
            });
        }
    }
}
