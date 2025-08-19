package com.bytedance.im.core.internal.link.handler.notify.utils;

import android.os.SystemClock;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.conversation.MarkConversationReadHandler;
import com.bytedance.im.core.internal.link.handler.notify.UpdateConversationParams;
import com.bytedance.im.core.internal.link.handler.notify.utils.BaseUpdateConversationUtils;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.MuteMessageType;
import com.bytedance.im.core.proto.MuteReadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadReadBadgeCountInfo;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.aggregation.AggregationManager;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class BaseUpdateConversationUtils extends MultiInstanceBaseObject {
    public BaseUpdateConversationUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k3(com.bytedance.im.core.model.Conversation r22) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.utils.BaseUpdateConversationUtils.k3(com.bytedance.im.core.model.Conversation):void");
    }

    public final boolean l3(final Conversation conversation, UpdateConversationParams updateConversationParams) {
        Map<String, String> map = updateConversationParams.LJIIL;
        Map<String, Long> map2 = updateConversationParams.LJIIJ;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Long l = (Long) executeReadBlock("updateUnreadCountQuery", DbType.CONV, DbExePriority.NORMAL, 0L, new ITaskRunnable() { // from class: X.14l3
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                BaseUpdateConversationUtils baseUpdateConversationUtils = this.a;
                return Long.valueOf(baseUpdateConversationUtils.getIMConversationDaoDelegate().computeUnreadCount(conversation));
            }
        });
        if (l != null) {
            conversation.setUnreadCount(l.longValue());
            if (getCommonUtil().h3()) {
                getConversationListModel().m3(conversation, "NewMsgNotify.syncUpdateConversation", false);
            }
            ConversationExtUtilKt.LJJIII(conversation);
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId=");
            sb.append(conversation.getConversationId());
            sb.append(", totalThreadImportantUnreadBadgeCount=");
            sb.append(conversation.getTotalThreadImportantUnreadBadgeCount());
            sb.append(", threadImportantUnreadBadgeCount=");
            sb.append(conversation.getThreadImportantUnreadBadgeCount());
            logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        }
        if (conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            ConversationExtUtilKt.LJJIIJZLJL(conversation, this.imSdkContext);
        }
        if (map2 != null) {
            map2.put("isConversationBackground", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
        if (map == null || map.isEmpty()) {
            return false;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        localExt.putAll(map);
        conversation.setLocalExt(new HashMap(localExt));
        return true;
    }

    public final boolean m3(final Conversation conversation, UpdateConversationParams updateConversationParams) {
        boolean z;
        boolean z2;
        long msgId;
        boolean z3 = updateConversationParams.LJIIIIZZ;
        Map<String, Long> map = updateConversationParams.LJIIJ;
        Message message = updateConversationParams.LJFF;
        ThreadBadgeCountInfo threadBadgeCountInfo = updateConversationParams.LJII;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (conversation.getReadIndex() <= conversation.getLastMessageIndex()) {
            z = true;
        } else {
            z = false;
        }
        conversation.setReadIndex(conversation.getLastMessageIndex());
        conversation.setReadIndexV2(conversation.getMaxIndexV2());
        conversation.setReadBadgeCount(conversation.getBadgeCount());
        conversation.setUnreadCount(0L);
        ThreadReadBadgeCountInfo threadReadBadgeCountInfo = null;
        if (threadBadgeCountInfo != null) {
            ConversationExtUtilKt.LJJII(conversation, new ThreadReadBadgeCountInfo(threadBadgeCountInfo.total_thread_important_badge_count, threadBadgeCountInfo.thread_important_badge_count));
            ConversationExtUtilKt.LJJIII(conversation);
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversationId=");
            sb.append(conversation.getConversationId());
            sb.append(", totalThreadImportantUnreadBadgeCount=");
            sb.append(conversation.getTotalThreadImportantUnreadBadgeCount());
            sb.append(", threadImportantUnreadBadgeCount=");
            sb.append(conversation.getThreadImportantUnreadBadgeCount());
            logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        }
        if (conversation.getConvUnreadCountInfo() != null) {
            conversation.getConvUnreadCountInfo().LIZ();
        }
        conversation.setBizUnreadCount(0L);
        if (conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            IMSdkContext imSdkContext = this.imSdkContext;
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            for (MuteMessageType muteMessageType : MuteMessageType.values()) {
                imSdkContext.LIZLLL().getClass();
                String strX3 = ConvertUtils.x3(muteMessageType);
                if (!Intrinsics.areEqual(strX3, "") && ConversationExtUtilKt.LIZ(conversation, strX3)) {
                    String conversationId = conversation.getConversationId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strX3);
                    sb2.append("_read_badge_count");
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strX3);
                    sb3.append("_badge_count");
                    ((AggregationManager) imSdkContext.LJIILJJIL(AggregationManager.class)).g3(new ConvKvWriteTask(conversationId, strRelease, conversation.getLocalKV(StringBuilderCache.release(sb3)), false, null, null, false));
                }
            }
            ConversationExtUtilKt.LJJIIJZLJL(conversation, imSdkContext);
        }
        executeDB(new DbTaskParams("deleteMention", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable() { // from class: X.14l2
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Boolean.valueOf(this.a.getIMMentionDaoDelegate().deleteAll(conversation.getConversationId()));
            }
        }));
        conversation.setUnreadSelfMentionedMessages(null);
        conversation.setUnreadGroupOwnerMessages(null);
        conversation.setB2cInfoMessage(null);
        if (getIMClient().getOptions().markReadOnline) {
            if (!z3 && z && (!conversation.isSingleChat() || !message.isSelf())) {
                long totalUnreadCount = getUnReadCountHelper().getTotalUnreadCount(conversation);
                MarkConversationReadHandler markConversationReadHandler = new MarkConversationReadHandler(this.imSdkContext);
                long readIndex = conversation.getReadIndex();
                long readIndexV2 = conversation.getReadIndexV2();
                int readBadgeCount = conversation.getReadBadgeCount();
                if (conversation.getLastMessage() != null) {
                    msgId = conversation.getLastMessage().getMsgId();
                } else {
                    msgId = 0;
                }
                List<MuteReadBadgeCountInfo> listLJIIIZ = ConversationExtUtilKt.LJIIIZ(conversation, markConversationReadHandler.imSdkContext);
                if (conversation.getTotalThreadImportantReadBadgeCount() > 0 || conversation.getThreadImportantReadBadgeCount() > 0) {
                    threadReadBadgeCountInfo = new ThreadReadBadgeCountInfo(Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()), Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
                }
                markConversationReadHandler.F3(conversation, readIndex, readIndexV2, readBadgeCount, totalUnreadCount, msgId, listLJIIIZ, threadReadBadgeCountInfo);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (map != null) {
            map.put("isConversationForeground", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
        return z2;
    }

    public final void i3(String str, ITaskRunnable iTaskRunnable, ITaskCallback iTaskCallback) {
        Executor executorLLLLZLLIL = getExecutorFactory().LLLLZLLIL();
        DbTaskParams dbTaskParams = new DbTaskParams(str, DbType.MSG, DbAction.WRITE, DbExePriority.HIGH, iTaskRunnable);
        dbTaskParams.LJII = true;
        dbTaskParams.LJFF = iTaskCallback;
        dbTaskParams.LJI = executorLLLLZLLIL;
        executeDB(dbTaskParams);
    }

    public final void j3(Conversation conversation, int i, Map<String, Long> map) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i != 7 && conversation.isStranger()) {
            StrangerManager strangerManager = getStrangerManager();
            int inboxType = conversation.getInboxType();
            String conversationId = conversation.getConversationId();
            strangerManager.j3(inboxType, conversation.getConversationType(), conversation.getConversationShortId(), null, conversationId);
            if (map != null) {
                map.put("handleStrangerTransfer", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        }
    }

    public final void g3(Conversation conversation, boolean z, Map<String, Long> map) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (z) {
            if (conversation.isFromDB()) {
                Conversation conversation2 = getConversationListModel().getConversation(conversation.getConversationId());
                if (conversation2 != null) {
                    conversation.setDraftContent(conversation2.getDraftContent());
                    conversation.setDraftTime(conversation2.getDraftTime());
                }
                getConversationListModel().z3(conversation, "NewMsgNotifyHandler");
            }
            if (map != null) {
                map.put("afterUpdateConversationWhenRecvMsg", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        }
    }

    public final void h3(int i, Message message, boolean z) {
        HashMap map = new HashMap();
        map.put("is_new", String.valueOf(z));
        map.put("msg_source", String.valueOf(i));
        map.put("msg_invalid", String.valueOf(message.invalid()));
        getReportManager().h3(ClientMetricType.COUNTER, "save_msg_fail", map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveMessage fail, svrId:");
        sb.append(message.getMsgId());
        sb.append(", uuid:");
        sb.append(message.getUuid());
        sb.append(", invalid:");
        sb.append(message.invalid());
        sb.append(", isNew:");
        sb.append(z);
        sb.append(", source:");
        sb.append(i);
        loge(StringBuilderCache.release(sb));
    }
}
