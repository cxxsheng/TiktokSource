package com.bytedance.im.core.internal.link.handler.notify;

import X.InterfaceC20391414jt;
import android.os.SystemClock;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.utils.AsyncUpdateConversationUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.BaseUpdateConversationUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.DbWriteAsyncUpdateConversationUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.NormalAsyncUpdateConversationUtils;
import com.bytedance.im.core.internal.link.handler.notify.utils.SyncUpdateConversationUtils;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.IAspectWrapper$FilterMsgParam$Builder$build$1;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.ReceiveMsgMetrics;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MsgTrace;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.bytedance.im.core.proto.MuteReadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadReadBadgeCountInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class NewMsgNotifyHandlerMultiInstanceExt extends MultiInstanceBaseObject implements INewMsgNotifyHandlerMultiInstanceExt {
    public NewMsgNotifyHandlerMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void h3(UpdateConversationParams updateConversationParams) {
        if (isPigeon()) {
            ((AsyncUpdateConversationUtils) getInstance(NormalAsyncUpdateConversationUtils.class)).n3(updateConversationParams);
        } else {
            ((AsyncUpdateConversationUtils) getInstance(DbWriteAsyncUpdateConversationUtils.class)).n3(updateConversationParams);
        }
    }

    public final void l3(final ProcessNotifyResult processNotifyResult) {
        Message message = processNotifyResult.LJII;
        if (message == null) {
            return;
        }
        getIMConversationDaoReadDelegate().l3(message.getConversationId(), new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt.1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                NewMsgNotifyHandlerMultiInstanceExt newMsgNotifyHandlerMultiInstanceExt = NewMsgNotifyHandlerMultiInstanceExt.this;
                ProcessNotifyResult processNotifyResult2 = processNotifyResult;
                newMsgNotifyHandlerMultiInstanceExt.getClass();
                Message message2 = processNotifyResult2.LJII;
                boolean z = processNotifyResult2.LJ;
                ArrayList arrayList = new ArrayList();
                arrayList.add(message2);
                if (z) {
                    ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
                    receiveMsgExtra.metrics = ReceiveMsgMetrics.LIZ(processNotifyResult2.LJIIJJI, processNotifyResult2.LJIIL, processNotifyResult2.LJIILIIL, processNotifyResult2.LJIILL);
                    receiveMsgExtra.LIZIZ = SystemClock.uptimeMillis();
                    newMsgNotifyHandlerMultiInstanceExt.getObserverUtils().onGetMessage(arrayList, 0, receiveMsgExtra);
                    Message messageL3 = newMsgNotifyHandlerMultiInstanceExt.getMessageUtils().l3(message2);
                    if (messageL3 != null) {
                        newMsgNotifyHandlerMultiInstanceExt.getIMClient().getBridge().onLocalPush(Collections.singletonList(messageL3));
                    }
                } else {
                    if (newMsgNotifyHandlerMultiInstanceExt.getTaskCheckerManager().l.LJI(message2.getUuid())) {
                        newMsgNotifyHandlerMultiInstanceExt.getObserverUtils().onSendMessageAsyncResp(message2, processNotifyResult2.LJFF);
                    }
                    newMsgNotifyHandlerMultiInstanceExt.getObserverUtils().onUpdateMessage(arrayList, -1);
                }
                ConversationListModel conversationListModel = newMsgNotifyHandlerMultiInstanceExt.getConversationListModel();
                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                builder.withConversation(conversation2);
                builder.withOldReason(2);
                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                builder.from("NewMsgNotifyHandler");
                builder.LIZ.LIZJ = true;
                conversationListModel.k1(builder.build());
            }
        });
    }

    public final void m3(ProcessNotifyResult processNotifyResult) {
        Message message = processNotifyResult.LJII;
        boolean z = processNotifyResult.LJ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(message);
        if (z) {
            ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
            receiveMsgExtra.metrics = ReceiveMsgMetrics.LIZ(processNotifyResult.LJIIJJI, processNotifyResult.LJIIL, processNotifyResult.LJIILIIL, processNotifyResult.LJIILL);
            receiveMsgExtra.LIZIZ = SystemClock.uptimeMillis();
            getObserverUtils().onGetMessage(arrayList, 0, receiveMsgExtra);
            Message messageL3 = getMessageUtils().l3(message);
            if (messageL3 != null) {
                getIMClient().getBridge().onLocalPush(Collections.singletonList(messageL3));
                return;
            }
            return;
        }
        if (getTaskCheckerManager().l.LJI(message.getUuid())) {
            getObserverUtils().onSendMessageAsyncResp(message, processNotifyResult.LJFF);
        }
        getObserverUtils().onUpdateMessage(arrayList, -1);
    }

    public final void q3(UpdateConversationParams updateConversationParams) {
        int iIntValue;
        boolean zL3;
        boolean zM3;
        boolean z;
        BaseUpdateConversationUtils baseUpdateConversationUtils = (BaseUpdateConversationUtils) getInstance(SyncUpdateConversationUtils.class);
        baseUpdateConversationUtils.getClass();
        Conversation conversation = updateConversationParams.LJ;
        Message message = updateConversationParams.LJFF;
        Integer num = updateConversationParams.LJI;
        ThreadBadgeCountInfo threadBadgeCountInfo = updateConversationParams.LJII;
        int i = updateConversationParams.LJIIIZ;
        Map<String, Long> map = updateConversationParams.LJIIJ;
        List<MuteBadgeCountInfo> list = updateConversationParams.LJIIJJI;
        ConvUnreadUnion convUnreadUnion = updateConversationParams.LJIILIIL;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jJ3 = baseUpdateConversationUtils.getMessageUtils().j3(message);
        if (jJ3 > conversation.getUpdatedTime()) {
            conversation.setUpdatedTime(jJ3);
        }
        if (jJ3 > conversation.getDeleteTime()) {
            conversation.setDeleted(0);
            conversation.setDeleteTime(0L);
        }
        baseUpdateConversationUtils.getMessageUtils().getClass();
        conversation.setLastMessageIndex(MessageUtils.n3(message));
        baseUpdateConversationUtils.k3(conversation);
        baseUpdateConversationUtils.getMessageUtils().getClass();
        conversation.setMaxIndexV2(MessageUtils.o3(message));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        conversation.setBadgeCount(iIntValue);
        if (threadBadgeCountInfo != null) {
            ConversationExtUtilKt.LJJI(conversation, threadBadgeCountInfo);
        }
        ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
        String conversationId = conversation.getConversationId();
        factory.getClass();
        ConversationUnreadCountInfo conversationUnreadCountInfoLIZ = ConversationUnreadCountInfo.Factory.LIZ(conversationId, convUnreadUnion);
        if (conversationUnreadCountInfoLIZ != null) {
            conversation.setConvUnreadCountInfo(conversationUnreadCountInfoLIZ);
        }
        if (list != null) {
            ConversationExtUtilKt.LJIL(conversation, baseUpdateConversationUtils.imSdkContext, list);
        }
        if (map != null) {
            map.put("sync_update_conv_1", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
        if (baseUpdateConversationUtils.getConversationListModel().isConversationForeground(conversation.getConversationId())) {
            zM3 = baseUpdateConversationUtils.m3(conversation, updateConversationParams);
            zL3 = false;
        } else {
            zL3 = baseUpdateConversationUtils.l3(conversation, updateConversationParams);
            zM3 = false;
        }
        if (ImSdkHighFreqSqlOpt1AB.LIZ(baseUpdateConversationUtils.imSdkContext)) {
            conversation.setSortOrder(baseUpdateConversationUtils.getAspectWrapper().l(conversation, "SyncUpdateConversationUtils.syncUpdateConversation"));
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        InterfaceC20391414jt iMConversationDaoDelegate = baseUpdateConversationUtils.getIMConversationDaoDelegate();
        if (i == 7) {
            z = true;
        } else {
            z = false;
        }
        boolean zUpdateConversationWhenRecvMsg = iMConversationDaoDelegate.updateConversationWhenRecvMsg(conversation, zM3, z, zL3);
        baseUpdateConversationUtils.getIMConversationUnreadCountDaoDelegate().LJJJJIZL(conversation);
        if (map != null) {
            map.put("updateConversationWhenRecvMsg", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(conversation.getConversationId());
        sb.append(", result:");
        sb.append(zUpdateConversationWhenRecvMsg);
        baseUpdateConversationUtils.logi(StringBuilderCache.release(sb));
        baseUpdateConversationUtils.g3(conversation, zUpdateConversationWhenRecvMsg, map);
        baseUpdateConversationUtils.j3(conversation, i, map);
    }

    public final TraceStruct g3(TraceStruct traceStruct, MsgTrace msgTrace) {
        Map<Integer, Long> map;
        if (traceStruct == null) {
            return null;
        }
        if (msgTrace == null || (map = msgTrace.metrics) == null) {
            return traceStruct;
        }
        for (Map.Entry<Integer, Long> entry : map.entrySet()) {
            traceStruct.LIZ(entry.getKey().intValue(), entry.getValue().longValue());
        }
        return traceStruct;
    }

    public final boolean i3(String str, boolean z) {
        final Conversation conversation;
        boolean conversationHasMore = getIMConversationDaoDelegate().setConversationHasMore(str, z);
        if (conversationHasMore && (conversation = getConversationListModel().getConversation(str)) != null) {
            boolean zHasMore = conversation.hasMore();
            conversation.setHasMore(z);
            if (z != zHasMore) {
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14l5
                    @Override // java.lang.Runnable
                    public final void run() {
                        NewMsgNotifyHandlerMultiInstanceExt newMsgNotifyHandlerMultiInstanceExt = this.a;
                        newMsgNotifyHandlerMultiInstanceExt.getObserverUtils().onUpdateConversationInternal(conversation, 11);
                    }
                });
            }
        }
        return conversationHasMore;
    }

    public final Map<String, String> k3(Conversation conversation, Message message) {
        HashMap map = new HashMap();
        IAspectWrapper.FilterMsgParam.Builder builder = new IAspectWrapper.FilterMsgParam.Builder();
        builder.LIZ = conversation;
        builder.LIZIZ = message;
        builder.LIZJ = map;
        builder.LIZLLL = "NewMsgNotifyHandlerMultiInstanceExt.msgFilter";
        getAspectWrapper().K0(new IAspectWrapper$FilterMsgParam$Builder$build$1(builder));
        return map;
    }

    public final <T> void n3(String str, ITaskRunnable<T> iTaskRunnable, final ITaskCallback<T> iTaskCallback) {
        if (ThreadUtils.LIZIZ()) {
            execute(str, iTaskRunnable, iTaskCallback, getExecutorFactory().b1());
            return;
        }
        final T tLJLJLLL = iTaskRunnable.LJLJLLL();
        if (iTaskCallback == null) {
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14l7
            @Override // java.lang.Runnable
            public final void run() {
                iTaskCallback.LLIIJI(tLJLJLLL);
            }
        });
    }

    public final SaveMsgResult o3(int i, MessageBody messageBody, boolean z, int i2) {
        return p3(i, messageBody, z, null, i2);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.14iv] */
    public final boolean j3(MessageBody messageBody, final int i, MuteBadgeCountInfo muteBadgeCountInfo, ThreadBadgeCountInfo threadBadgeCountInfo) {
        final Conversation conversation;
        ThreadReadBadgeCountInfo threadReadBadgeCountInfo;
        Long l;
        if (getIMClient().getOptions().markReadOnline && getIMClient().getOptions().markReadFastOnline) {
            MessageBody messageBodyB0 = getAspectWrapper().b0(messageBody, 0, "NewMsgNotifyHandlerMultiInstanceExt.markReadFastOnline");
            if (getMessageUtils().t3(messageBodyB0) && !getCommandMessageHandler().z3(messageBodyB0)) {
                CommonUtil commonUtil = getCommonUtil();
                commonUtil.getClass();
                if (messageBodyB0 == null || (l = messageBodyB0.sender) == null || l.longValue() != commonUtil.getUid()) {
                    String str = messageBodyB0.conversation_id;
                    if (getConversationListModel().isConversationForeground(str) && (conversation = getConversationListModel().getConversation(str)) != null && !conversation.isTemp() && !conversation.isWaitingInfo() && messageBodyB0.server_message_id != null && messageBodyB0.index_in_conversation != null && messageBodyB0.index_in_conversation_v2 != null && conversation.getLastMessageIndex() < messageBodyB0.index_in_conversation.longValue() && conversation.getReadIndex() < messageBodyB0.index_in_conversation.longValue() && conversation.getReadBadgeCount() < i) {
                        final ArrayList arrayList = new ArrayList();
                        if (muteBadgeCountInfo != null) {
                            arrayList.add(new MuteReadBadgeCountInfo(muteBadgeCountInfo.message_type, muteBadgeCountInfo.badge_count));
                        }
                        final long jLongValue = messageBodyB0.index_in_conversation.longValue();
                        final long jLongValue2 = messageBodyB0.index_in_conversation_v2.longValue();
                        final long totalUnreadCount = getUnReadCountHelper().getTotalUnreadCount(conversation);
                        final long jLongValue3 = messageBodyB0.server_message_id.longValue();
                        if (threadBadgeCountInfo != null) {
                            threadReadBadgeCountInfo = new ThreadReadBadgeCountInfo(threadBadgeCountInfo.total_thread_important_badge_count, threadBadgeCountInfo.thread_important_badge_count);
                        } else {
                            threadReadBadgeCountInfo = null;
                        }
                        final ThreadReadBadgeCountInfo threadReadBadgeCountInfo2 = threadReadBadgeCountInfo;
                        final ?? r8 = new Runnable() { // from class: X.14iv
                            @Override // java.lang.Runnable
                            public final void run() {
                                NewMsgNotifyHandlerMultiInstanceExt newMsgNotifyHandlerMultiInstanceExt = this.a;
                                Conversation conversation2 = conversation;
                                long j = jLongValue;
                                long j2 = jLongValue2;
                                int i2 = i;
                                long j3 = totalUnreadCount;
                                long j4 = jLongValue3;
                                List<MuteReadBadgeCountInfo> list = arrayList;
                                ThreadReadBadgeCountInfo threadReadBadgeCountInfo3 = threadReadBadgeCountInfo2;
                                newMsgNotifyHandlerMultiInstanceExt.getClass();
                                new MarkConversationReadHandler(newMsgNotifyHandlerMultiInstanceExt.imSdkContext).F3(conversation2, j, j2, i2, j3, j4, list, threadReadBadgeCountInfo3);
                            }
                        };
                        execute2("NewMsgNotifyHandlerMultiInstanceExt_markReadFastOnline", new ITaskRunnable() { // from class: X.14l6
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                r8.run();
                                return null;
                            }
                        }, getExecutorFactory().LLIIIZ());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.SaveMsgResult p3(int r21, com.bytedance.im.core.proto.MessageBody r22, boolean r23, android.util.Pair<java.lang.String, java.lang.String> r24, int r25) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt.p3(int, com.bytedance.im.core.proto.MessageBody, boolean, android.util.Pair, int):com.bytedance.im.core.model.SaveMsgResult");
    }
}
