package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.PullConversationOldestMsgHandler;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.ConversationMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.report.IMThreadInitMonitorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationThreadMessageProcessor extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationThreadMessageProcessor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void k3(final int i, final List list) {
        if (i >= 0 && i < list.size()) {
            execute("pullThreadOldestMsg", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor$pullThreadOldestMsg$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final ConversationThreadMessageProcessor conversationThreadMessageProcessor = this.a;
                    IMSdkContext iMSdkContext = conversationThreadMessageProcessor.imSdkContext;
                    final List<Conversation> list2 = list;
                    final int i2 = i;
                    new PullConversationOldestMsgHandler(iMSdkContext, new IRequestListener<List<? extends Message>>() { // from class: com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor$pullThreadOldestMsg$1.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            conversationThreadMessageProcessor.k3(i2 + 1, list2);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(List<? extends Message> list3) {
                            conversationThreadMessageProcessor.k3(i2 + 1, list2);
                        }
                    }).F3(list.get(i));
                    return Unit.INSTANCE;
                }
            }, null);
        }
    }

    public final Message j3(int i, List<MessageBody> list, List<MessageBody> list2) {
        Iterator<T> it = list.iterator();
        Message messageG3 = null;
        while (it.hasNext()) {
            messageG3 = g3(i, messageG3, (MessageBody) it.next());
        }
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                g3(i, null, (MessageBody) it2.next());
            }
        }
        return messageG3;
    }

    public final Message g3(int i, Message message, MessageBody messageBody) {
        long orderIndex;
        long orderIndex2;
        boolean z = true;
        SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(i, messageBody, true, 2);
        if (saveMsgResultO3 != null && saveMsgResultO3.LIZIZ) {
            Message message2 = saveMsgResultO3.message;
            if (message2 != null) {
                orderIndex = message2.getOrderIndex();
            } else {
                orderIndex = 0;
            }
            if (message != null) {
                orderIndex2 = message.getOrderIndex();
            } else {
                orderIndex2 = Long.MIN_VALUE;
            }
            if (orderIndex > orderIndex2) {
                message = saveMsgResultO3.message;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processMessageBody currentMessageOrderIndex lower than lastMessage or lastMsg is null?");
                if (message != null) {
                    z = false;
                }
                sb.append(z);
                sb.append(", old=");
                sb.append(orderIndex2);
                sb.append(", current=");
                sb.append(orderIndex);
                logi("ConversationThreadMessageProcessor", StringBuilderCache.release(sb));
            }
            if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                getDelayTaskWrapperManager().a.k3(i, 500L, null, messageBody);
                return message;
            }
            getWaitChecker().j3(i, messageBody, null);
            return message;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processMessageBody saveMsgResult fail, result null?");
        if (saveMsgResultO3 != null) {
            z = false;
        }
        sb2.append(z);
        logi("ConversationThreadMessageProcessor", StringBuilderCache.release(sb2));
        return message;
    }

    public static void i3(final ConversationThreadMessageProcessor conversationThreadMessageProcessor, int i, List list, String from) {
        IMThreadInitMonitorInfo iMThreadInitMonitorInfo = new IMThreadInitMonitorInfo(false, 0, 0L, 0, 0, 0L, 0L, 0L, 0L, 0L, false, false, false, false, 0L, null, "");
        conversationThreadMessageProcessor.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        if (list != null && !list.isEmpty() && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                conversationThreadMessageProcessor.h3(i, (ConversationMessage) it.next(), arrayList, -1L, iMThreadInitMonitorInfo, from);
            }
            conversationThreadMessageProcessor.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor$callbackThreadList$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getConversationListModel().l3("ConversationThreadMessageProcessor", arrayList);
                }
            });
            if (!ImSdkWaitCheckerOptAB.LIZ(conversationThreadMessageProcessor.imSdkContext)) {
                conversationThreadMessageProcessor.getWaitChecker().n3(false);
            } else {
                conversationThreadMessageProcessor.getWaitChecker().o3();
            }
        }
    }

    public final Conversation l3(int i, String str, ConversationInfoV2 conversationInfoV2, Message message, long j, String str2) {
        Conversation conversation;
        Conversation conversation2 = getIMConversationDaoDelegate().getConversation(str);
        if (conversation2 != null) {
            conversation = getConvertUtils().k3("IMThreadInitHandler_1", i, conversation2, conversationInfoV2, 0L, message, null, false).LIZ;
            if (getIMConversationDaoDelegate().updateConversation(conversation)) {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getDelayTaskWrapperManager().a.r3(i, str);
                } else {
                    getWaitChecker().s3(i, str);
                    return conversation;
                }
            }
        } else {
            conversation = getConvertUtils().k3(str2, i, null, conversationInfoV2, 0L, message, null, false).LIZ;
            if (j > 0) {
                conversation.setLegalUid(j);
            }
            if (getIMConversationDaoDelegate().insertConversation(conversation)) {
                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                    getDelayTaskWrapperManager().a.r3(i, str);
                    return conversation;
                }
                getWaitChecker().s3(i, str);
                return conversation;
            }
        }
        return conversation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0124  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, com.bytedance.im.core.model.Message] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h3(final int r32, com.bytedance.im.core.proto.ConversationMessage r33, java.util.List<com.bytedance.im.core.model.Conversation> r34, final long r35, com.bytedance.im.core.report.IMThreadInitMonitorInfo r37, final java.lang.String r38) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor.h3(int, com.bytedance.im.core.proto.ConversationMessage, java.util.List, long, com.bytedance.im.core.report.IMThreadInitMonitorInfo, java.lang.String):void");
    }
}
