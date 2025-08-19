package com.bytedance.im.core.rollback;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.GetConversationMessagesByTimeRequestBody;
import com.bytedance.im.core.proto.GetConversationMessagesByTimeResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageInfo;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RollbackMsgListByTimeHandler extends IMBaseHandler<GetMsgByTimeResult> {
    public final int d;
    public final long e;
    public final int f;
    public final long g;
    public final long h;
    public final GetMsgByTimeResult i;
    public long j;
    public long k;
    public long l;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem == null || !requestItem.p3()) {
            return false;
        }
        return true;
    }

    public final void F3(List<MessageInfo> list) {
        for (MessageInfo messageInfo : list) {
            if (messageInfo != null && messageInfo.body != null) {
                MessageUtils messageUtils = getMessageUtils();
                MessageStatus messageStatus = messageInfo.status;
                messageUtils.getClass();
                if (messageStatus == MessageStatus.AVAILABLE) {
                    MessageBody messageBody = messageInfo.body;
                    long j = this.g;
                    long j2 = this.h;
                    Long create_time = messageBody.create_time;
                    Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
                    long jLongValue = create_time.longValue();
                    if (j <= jLongValue && jLongValue < j2) {
                        SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.d, messageBody, true, 6);
                        Range range = this.i.LIZLLL;
                        Long index_in_conversation_v2 = messageBody.index_in_conversation_v2;
                        Intrinsics.checkNotNullExpressionValue(index_in_conversation_v2, "index_in_conversation_v2");
                        range.start = Math.min(index_in_conversation_v2.longValue(), range.start);
                        Long index_in_conversation_v22 = messageBody.index_in_conversation_v2;
                        Intrinsics.checkNotNullExpressionValue(index_in_conversation_v22, "index_in_conversation_v2");
                        range.end = Math.max(index_in_conversation_v22.longValue(), range.end);
                        if (saveMsgResultO3 != null) {
                            this.i.LIZJ++;
                        }
                    }
                }
            }
        }
    }

    public final void H3(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pullPage() cursor:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        this.j = System.currentTimeMillis();
        GetConversationMessagesByTimeRequestBody.Builder builder = new GetConversationMessagesByTimeRequestBody.Builder();
        builder.conv_short_id(Long.valueOf(this.e));
        builder.limit(Integer.valueOf(this.f));
        builder.earliest_timestamp(Long.valueOf(this.g));
        builder.cursor(Long.valueOf(j));
        GetConversationMessagesByTimeRequestBody getConversationMessagesByTimeRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_messages_by_time_body(getConversationMessagesByTimeRequestBodyBuild);
        B3(this.d, builder2.build(), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a1 A[PHI: r6
      0x00a1: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:7:0x001e, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G3(com.bytedance.im.core.internal.queue.RequestItem r12, boolean r13) {
        /*
            r11 = this;
            com.bytedance.im.core.rollback.RollbackMonitor r5 = com.bytedance.im.core.rollback.RollbackMonitor.LIZ
            com.bytedance.im.core.mi.IMSdkContext r7 = r11.imSdkContext
            long r0 = r11.k
            long r2 = r11.l
            com.bytedance.im.core.rollback.GetMsgByTimeResult r4 = r11.i
            int r8 = r4.LIZJ
            r5.getClass()
            java.lang.String r4 = "imSdkContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            if (r12 == 0) goto L1c
            java.lang.String r6 = r12.LJLLI()
            if (r6 != 0) goto La1
        L1c:
            java.lang.String r6 = ""
            if (r12 != 0) goto La1
            r5 = 0
        L21:
            com.bytedance.im.core.internal.utils.IMLogInternal r9 = r7.getIMLogInternal()
            java.lang.StringBuilder r10 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "monitorGetMsgByTime timeServer:"
            r10.append(r4)
            r10.append(r0)
            java.lang.String r4 = " timeLocal:"
            r10.append(r4)
            r10.append(r2)
            java.lang.String r4 = " msgCount:"
            r10.append(r4)
            r10.append(r8)
            java.lang.String r4 = " statusCode:"
            r10.append(r4)
            r10.append(r5)
            java.lang.String r4 = " isSuccess:"
            r10.append(r4)
            r10.append(r13)
            java.lang.String r4 = " logId:"
            r10.append(r4)
            r10.append(r6)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r10)
            r9.i(r4)
            com.bytedance.im.core.metric.TeaEventMonitorBuilder r4 = new com.bytedance.im.core.metric.TeaEventMonitorBuilder
            r4.<init>(r7)
            java.lang.String r7 = com.bytedance.im.core.rollback.RollbackMonitor.LJIIIIZZ
            r4.LIZ = r7
            java.lang.String r7 = com.bytedance.im.core.rollback.RollbackMonitor.LJIIIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.LIZ(r0, r7)
            java.lang.String r1 = com.bytedance.im.core.rollback.RollbackMonitor.LJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r4.LIZ(r0, r1)
            java.lang.String r1 = com.bytedance.im.core.rollback.RollbackMonitor.LJIIJ
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r4.LIZ(r0, r1)
            java.lang.String r0 = com.bytedance.im.core.rollback.RollbackMonitor.LJIIL
            r4.LIZ(r6, r0)
            java.lang.String r1 = com.bytedance.im.core.rollback.RollbackMonitor.LJIIJJI
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r4.LIZ(r0, r1)
            java.lang.String r1 = com.bytedance.im.core.rollback.RollbackMonitor.LJII
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            r4.LIZ(r0, r1)
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.LJ(r0)
            return
        La1:
            int r5 = r12.getStatus()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.rollback.RollbackMsgListByTimeHandler.G3(com.bytedance.im.core.internal.queue.RequestItem, boolean):void");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem item, Runnable runnable) {
        ResponseBody responseBody;
        GetConversationMessagesByTimeResponseBody getConversationMessagesByTimeResponseBody;
        Object next;
        String str;
        MessageBody messageBody;
        Intrinsics.checkNotNullParameter(item, "item");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
        this.k += jCurrentTimeMillis;
        boolean zZ3 = z3(item);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResponse() isSuccess: ");
        sb.append(zZ3);
        sb.append(" eachPageTimeCost:");
        sb.append(jCurrentTimeMillis);
        sb.append(" serverTimeCost:");
        sb.append(this.k);
        sb.append(" code: ");
        sb.append(IMError.LIZ(item));
        sb.append(' ');
        logi(StringBuilderCache.release(sb));
        if (zZ3) {
            Response response = item.e;
            if (response != null && (responseBody = response.body) != null && (getConversationMessagesByTimeResponseBody = responseBody.get_conversation_messages_by_time_body) != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                List<MessageInfo> list = getConversationMessagesByTimeResponseBody.message_list;
                if (list != null && !list.isEmpty()) {
                    ISQLiteDatabase iSQLiteDatabaseG3 = null;
                    try {
                        try {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((MessageInfo) next) != null) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            MessageInfo messageInfo = (MessageInfo) next;
                            if (messageInfo != null && (messageBody = messageInfo.body) != null) {
                                str = messageBody.conversation_id;
                            } else {
                                str = null;
                            }
                            if (getIMDBManager().o3() && str != null && str.length() != 0) {
                                getIMMessageDBProxy().v3(str, "GetMsgListByTimeHandler.saveMessage", new ALambdaS566S0200000_41(this, (RollbackMsgListByTimeHandler) list, (List<MessageInfo>) 51));
                            } else {
                                iSQLiteDatabaseG3 = getTransactionDelegate().g3("GetMsgListByTimeHandler.saveMessage");
                                F3(list);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("processed progress page:");
                            sb2.append(this.i.LIZIZ);
                            sb2.append(" msgCount:");
                            sb2.append(this.i.LIZJ);
                            logi(StringBuilderCache.release(sb2));
                            getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetMsgListByTimeHandler.saveMessage", true);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.rol.rol4", "prme", "java/lang/Exception", ProfileManager.VERSION);
                            loge("saveMsg failed", e);
                            getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetMsgListByTimeHandler.saveMessage", false);
                        }
                    } catch (Throwable th) {
                        getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetMsgListByTimeHandler.saveMessage", false);
                        throw th;
                    }
                } else {
                    logi("info list invalid return!");
                }
                this.l = System.currentTimeMillis() - jCurrentTimeMillis2;
                this.i.LIZIZ++;
                if (getConversationMessagesByTimeResponseBody.has_more.booleanValue() && this.i.LIZIZ <= this.imSdkContext.getOptions().rollBackMsgConfig.LIZJ()) {
                    Long l = getConversationMessagesByTimeResponseBody.next_cursor;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("nextCursor:");
                    sb3.append(l);
                    logi(StringBuilderCache.release(sb3));
                    if (l != null) {
                        Long next_cursor = getConversationMessagesByTimeResponseBody.next_cursor;
                        Intrinsics.checkNotNullExpressionValue(next_cursor, "next_cursor");
                        H3(next_cursor.longValue());
                        return;
                    }
                    return;
                }
                GetMsgByTimeResult getMsgByTimeResult = this.i;
                getMsgByTimeResult.LIZ = true;
                n3(getMsgByTimeResult);
                G3(item, true);
                return;
            }
            GetMsgByTimeResult getMsgByTimeResult2 = this.i;
            getMsgByTimeResult2.LIZ = true;
            n3(getMsgByTimeResult2);
            G3(item, false);
            return;
        }
        GetMsgByTimeResult getMsgByTimeResult3 = this.i;
        getMsgByTimeResult3.LIZ = false;
        n3(getMsgByTimeResult3);
        G3(item, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RollbackMsgListByTimeHandler(IMSdkContext iMSdkContext, int i, long j, int i2, long j2, long j3, IRequestListener<GetMsgByTimeResult> listener) {
        super(IMCMD.GET_CONVERSATION_MESSAGES_BY_TIME.getValue(), iMSdkContext, listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = i;
        this.e = j;
        this.f = i2;
        this.g = j2;
        this.h = j3;
        this.i = new GetMsgByTimeResult(true, 0, 0, new Range(Long.MAX_VALUE, Long.MIN_VALUE), 0, new Range(Long.MAX_VALUE, Long.MIN_VALUE));
    }
}
