package com.bytedance.im.core.internal.link.handler.msg;

import com.bytedance.im.core.abtest.ConvHasMoreCheckAndFixConfig;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.bean.FixHasMoreParams;
import com.bytedance.im.core.internal.link.handler.conversation.ConversationRequestHelper;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessagesInConversationRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class LoadHistoryMsgHandler extends IMBaseHandler {
    public int d;
    public long e;
    public long f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getIMClient().getOptions().loadHistoryMsgUseSendExecutor) {
            if (getCommonUtil().useHandlerExecutor(4096)) {
                return ExecutorType.SEND_MESSAGE;
            }
            return null;
        }
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    public LoadHistoryMsgHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void y3(RequestItem requestItem) {
        requestItem.x = ConversationRequestHelper.LIZ("load_history");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    public LoadHistoryMsgHandler(IMSdkContext iMSdkContext, IRequestListener<List<Message>> iRequestListener) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
    }

    public final void H3(Conversation conversation, String str) {
        String strRelease;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!new ConvHasMoreCheckAndFixConfig(true, true, TimeUnit.HOURS.toMillis(24L), TimeUnit.HOURS.toMillis(6L)).LIZIZ()) {
            return;
        }
        String conversationId = conversation.getConversationId();
        long minIndex = conversation.getMinIndex();
        if (!this.imSdkContext.isPigeon()) {
            long jF3 = getSPUtils().F3(conversationId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_minIndexInSp=");
            sb.append(jF3);
            sb.append("_convMinIndexV1=");
            sb.append(minIndex);
            strRelease = StringBuilderCache.release(sb);
            minIndex = Math.max(minIndex, jF3);
        } else {
            strRelease = null;
        }
        long minIndexV1 = getIMMsgDaoDelegate().getMinIndexV1(conversationId);
        long minIndexV2 = getIMMsgDaoDelegate().getMinIndexV2(conversationId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LoadHistoryMsgHandler monitorConversationNoMore conversationId=");
        sb2.append(conversationId);
        sb2.append(", convMinIndexV1=");
        sb2.append(minIndex);
        sb2.append(", convMsgMinIndexV1=");
        sb2.append(minIndexV1);
        sb2.append(", convMsgMinIndexV2=");
        sb2.append(minIndexV2);
        sb2.append(", indexInfo");
        sb2.append(strRelease);
        sb2.append(", logId=");
        sb2.append(str);
        logi(StringBuilderCache.release(sb2));
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
        teaEventMonitorBuilder.LIZ = "conv_set_server_hasmore";
        teaEventMonitorBuilder.LIZ(conversationId, "convId");
        teaEventMonitorBuilder.LIZ(Long.valueOf(minIndex), "convMinIndex");
        teaEventMonitorBuilder.LIZ(Long.valueOf(minIndexV1), "minIndex");
        teaEventMonitorBuilder.LIZ(Long.valueOf(minIndexV2), "minIndexV2");
        teaEventMonitorBuilder.LIZ(str, "logId");
        teaEventMonitorBuilder.LJFF();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:(8:182|14|172|(8:166|16|17|174|20|(1:22)|23|(1:25))(8:18|176|19|174|20|(0)|23|(0))|126|(3:128|(1:136)(1:132)|133)|134|135)(1:42)|161|43|(4:145|45|147|46)|151|54|(1:56)(1:58)|57|59|158|60|(13:184|70|159|71|(17:162|75|168|83|149|84|156|85|186|93|94|95|(1:97)|98|170|99|125)|92|94|95|(0)|98|170|99|125)(8:(8:168|83|149|84|156|85|186|93)(1:92)|94|95|(0)|98|170|99|125)|126|(0)|134|135) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:9|(4:180|11|178|12)|(8:182|14|172|(8:166|16|17|174|20|(1:22)|23|(1:25))(8:18|176|19|174|20|(0)|23|(0))|126|(3:128|(1:136)(1:132)|133)|134|135)(1:42)|161|43|(4:145|45|147|46)|151|54|(1:56)(1:58)|57|59|158|60|(13:184|70|159|71|(17:162|75|168|83|149|84|156|85|186|93|94|95|(1:97)|98|170|99|125)|92|94|95|(0)|98|170|99|125)(8:(8:168|83|149|84|156|85|186|93)(1:92)|94|95|(0)|98|170|99|125)|126|(0)|134|135) */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0206, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0166, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016b, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.i.co.in.lin.ha.ms.loa14", "prres1", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0174, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0175, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ee A[Catch: all -> 0x0102, Exception -> 0x0105, TryCatch #31 {Exception -> 0x0105, all -> 0x0102, blocks: (B:20:0x00e8, B:22:0x00ee, B:23:0x00f2, B:25:0x00f8), top: B:174:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f8 A[Catch: all -> 0x0102, Exception -> 0x0105, TRY_LEAVE, TryCatch #31 {Exception -> 0x0105, all -> 0x0102, blocks: (B:20:0x00e8, B:22:0x00ee, B:23:0x00f2, B:25:0x00f8), top: B:174:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01da A[Catch: Exception -> 0x0202, all -> 0x0212, TRY_ENTER, TryCatch #25 {Exception -> 0x0202, all -> 0x0212, blocks: (B:93:0x01b8, B:94:0x01d0, B:97:0x01da, B:98:0x01ec), top: B:186:0x01b8 }] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r50, java.lang.Runnable r51) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.msg.LoadHistoryMsgHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void F3(Conversation conversation, long j, int i, FixHasMoreParams fixHasMoreParams) {
        Integer numValueOf;
        if (!this.imSdkContext.isPigeon() && j != 0 && j <= Math.max(getSPUtils().F3(conversation.getConversationId()), conversation.getMinIndex())) {
            return;
        }
        MessagesInConversationRequestBody.Builder builder = new MessagesInConversationRequestBody.Builder();
        builder.conversation_id(conversation.getConversationId());
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.direction(MessageDirection.OLDER);
        builder.anchor_index(Long.valueOf(j));
        if (i > 0) {
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        builder.limit(numValueOf);
        MessagesInConversationRequestBody messagesInConversationRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.messages_in_conversation_body(messagesInConversationRequestBodyBuild);
        RequestBody requestBodyBuild = builder2.build();
        this.d = conversation.getInboxType();
        this.e = j;
        conversation.getConversationId();
        B3(this.d, requestBodyBuild, conversation.getConversationId(), fixHasMoreParams);
    }

    public final boolean G3(List<MessageBody> list, boolean z, List<Message> list2, boolean z2, Range range, boolean z3, long j, Conversation conversation, long j2) {
        SaveMsgResult saveMsgResultO3;
        long jMax = j2;
        if (conversation != null) {
            jMax = Math.max(jMax, conversation.getMinIndex());
        }
        for (MessageBody messageBody : list) {
            this.f = Math.min(this.f, messageBody.index_in_conversation.longValue());
            if (!this.imSdkContext.isPigeon() && messageBody.index_in_conversation.longValue() <= jMax) {
                z = false;
            } else if (getMessageUtils().r3(messageBody, jMax) && (saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.d, messageBody, true, 1)) != null && saveMsgResultO3.message != null) {
                MessageUtils messageUtils = getMessageUtils();
                int svrStatus = saveMsgResultO3.message.getSvrStatus();
                messageUtils.getClass();
                if (svrStatus == 0) {
                    list2.add(saveMsgResultO3.message);
                }
                long indexInConversationV2 = saveMsgResultO3.message.getIndexInConversationV2();
                if (z2 && z3 && indexInConversationV2 >= j) {
                    range.start = Math.min(range.start, indexInConversationV2);
                    range.end = Math.max(range.end, indexInConversationV2);
                }
            }
        }
        return z;
    }
}
