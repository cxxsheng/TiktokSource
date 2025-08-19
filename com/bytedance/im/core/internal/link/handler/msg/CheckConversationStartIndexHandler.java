package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessagesInConversationRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CheckConversationStartIndexHandler extends IMBaseHandler<Unit> {
    public Conversation d;
    public long e;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getOptions().loadHistoryMsgUseSendExecutor) {
            if (getCommonUtil().useHandlerExecutor(4096)) {
                return ExecutorType.SEND_MESSAGE;
            }
            return null;
        }
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckConversationStartIndexHandler(IMSdkContext imSdkContext) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.messages_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    public final void F3(String str) {
        final Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation != null && !conversation.isLocal()) {
            String conversationId = conversation.getConversationId();
            SPUtils sPUtils = getSPUtils();
            sPUtils.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start_index_check_time_");
            sb.append(conversationId);
            String strRelease = StringBuilderCache.release(sb);
            long j = sPUtils.a.getLong(strRelease, 0L);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils getCheckStartIndexTime key=");
            sb2.append(strRelease);
            sb2.append(", value=");
            sb2.append(j);
            sPUtils.logi(StringBuilderCache.release(sb2));
            if (System.currentTimeMillis() - j > 86400000) {
                execute("CheckConversationStartIndexHandler_check", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.msg.CheckConversationStartIndexHandler$check$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        long jMax;
                        CheckConversationStartIndexHandler checkConversationStartIndexHandler = this.a;
                        Conversation conversation2 = conversation;
                        checkConversationStartIndexHandler.getClass();
                        String conversationId2 = conversation2.getConversationId();
                        long jF3 = checkConversationStartIndexHandler.getSPUtils().F3(conversationId2);
                        long minIndex = conversation2.getMinIndex();
                        if (!checkConversationStartIndexHandler.imSdkContext.isPigeon()) {
                            jMax = Math.max(jF3, minIndex);
                        } else {
                            jMax = minIndex;
                        }
                        long jLJIIJ = ConversationExtUtilKt.LJIIJ(conversation2);
                        if (jLJIIJ <= jMax) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("CheckConversationStartIndexHandler do not need check, startIndex=");
                            sb3.append(jLJIIJ);
                            sb3.append(", convMinIndex=");
                            sb3.append(minIndex);
                            sb3.append(", spMinIndex=");
                            sb3.append(jF3);
                            checkConversationStartIndexHandler.logi(StringBuilderCache.release(sb3));
                            checkConversationStartIndexHandler.G3(conversation2, jLJIIJ, jLJIIJ, false, "");
                        } else {
                            checkConversationStartIndexHandler.e = jLJIIJ;
                            checkConversationStartIndexHandler.d = conversation2;
                            MessagesInConversationRequestBody.Builder builder = new MessagesInConversationRequestBody.Builder();
                            builder.conversation_id(conversationId2);
                            builder.conversation_short_id(Long.valueOf(conversation2.getConversationShortId()));
                            builder.conversation_type(Integer.valueOf(conversation2.getConversationType()));
                            builder.direction(MessageDirection.OLDER);
                            builder.anchor_index(Long.valueOf(jLJIIJ));
                            builder.limit(20);
                            MessagesInConversationRequestBody messagesInConversationRequestBodyBuild = builder.build();
                            RequestBody.Builder builder2 = new RequestBody.Builder();
                            builder2.messages_in_conversation_body(messagesInConversationRequestBodyBuild);
                            checkConversationStartIndexHandler.B3(conversation2.getInboxType(), builder2.build(), new Object[0]);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CheckConversationStartIndexHandler check conversation is null or local, conversationId=");
        sb3.append(str);
        logi(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r23, java.lang.Runnable r24) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.msg.CheckConversationStartIndexHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void G3(Conversation conversation, long j, long j2, boolean z, String str) {
        int i;
        final String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        long minIndex = conversation.getMinIndex();
        if (!this.imSdkContext.isPigeon()) {
            minIndex = Math.min(minIndex, getSPUtils().F3(conversationId));
        }
        Long l = (Long) executeReadBlock("monitorCheckStartIndex", DbType.MSG, DbExePriority.LOW, -1L, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.msg.CheckConversationStartIndexHandler$monitorCheckStartIndex$convMsgMinIndex$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Long.valueOf(this.a.getIMMsgDaoDelegate().getLegalOldestIndex(conversationId));
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckConversationStartIndexHandler monitorCheckStartIndex conversationId=");
        sb.append(conversationId);
        sb.append(", oldStartIndex=");
        sb.append(j);
        sb.append(", newStartIndex=");
        sb.append(j2);
        sb.append(", convMinIndex=");
        sb.append(minIndex);
        sb.append(", convMsgMinIndex=");
        sb.append(l);
        sb.append(", hasMore=");
        sb.append(z);
        sb.append(", logId=");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        iMPerfMonitor.getClass();
        if (j == j2) {
            i = 1;
        } else {
            i = 0;
        }
        if (i == 1 && !IMMonitor.LIZIZ(iMPerfMonitor.imSdkContext, "conv_start_index_check", 0.001f)) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
        teaEventMonitorBuilder.LIZ = "conv_start_index_check";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "isSuccess");
        teaEventMonitorBuilder.LIZ(conversationId, "convId");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "oldStartIndex");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "newStartIndex");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "minIndex");
        teaEventMonitorBuilder.LIZ(Long.valueOf(minIndex), "convMinIndex");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "hasMore");
        teaEventMonitorBuilder.LIZ(str, "logId");
        teaEventMonitorBuilder.LJFF();
    }
}
