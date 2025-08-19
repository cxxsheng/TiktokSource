package com.bytedance.im.core.internal.link.handler;

import X.C20363214fL;
import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.LoadMessageHandler;
import com.bytedance.im.core.internal.link.handler.conversation.ConversationRequestHelper;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LoadMessageMetrics;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessagesInConversationRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LoadMessageHandler extends IMBaseHandler<List<Message>> {
    public int d;
    public final LoadMessageMetrics e;
    public Function1<JSONObject, Unit> f;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void y3(RequestItem requestItem) {
        requestItem.x = ConversationRequestHelper.LIZ("init_handler");
        if (!this.imSdkContext.getOptions().imSdkTraceConfig.enableNetworkTrace) {
            return;
        }
        SdkNetworkTraceInterceptor sdkNetworkTraceInterceptor = new SdkNetworkTraceInterceptor(this.imSdkContext, this.e);
        if (requestItem.imSdkContext.getOptions().imSdkTraceConfig.enableNetworkTrace) {
            requestItem.A = sdkNetworkTraceInterceptor;
        }
    }

    public LoadMessageHandler(IMSdkContext iMSdkContext, IRequestListener<List<Message>> iRequestListener) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
        this.e = new LoadMessageMetrics();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:9|(3:52|13|(1:15)(11:16|53|18|19|(1:21)|22|50|23|37|38|39))|17|19|(0)|22|50|23|37|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0093, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: all -> 0x0095, Exception -> 0x0098, TryCatch #5 {Exception -> 0x0098, all -> 0x0095, blocks: (B:19:0x0069, B:21:0x0071, B:22:0x0081, B:18:0x0066), top: B:53:0x0066 }] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(final com.bytedance.im.core.internal.queue.RequestItem r15, java.lang.Runnable r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.LoadMessageHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void F3(long j, List list, List list2) {
        SaveMsgResult saveMsgResultO3;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessageBody messageBody = (MessageBody) it.next();
            if (getMessageUtils().r3(messageBody, j) && (saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.d, messageBody, true, 1)) != null && saveMsgResultO3.message != null) {
                MessageUtils messageUtils = getMessageUtils();
                int svrStatus = saveMsgResultO3.message.getSvrStatus();
                messageUtils.getClass();
                if (svrStatus == 0) {
                    list2.add(saveMsgResultO3.message);
                }
            }
        }
    }

    public final void G3(Conversation conversation, final int i, final String str, final long j, final MessageDirection messageDirection, final long j2, final int i2) {
        final int conversationType;
        if (!TextUtils.isEmpty(str) && j > 0 && j2 >= 0) {
            if (isPigeon() && conversation != null) {
                conversationType = conversation.getConversationType();
            } else {
                conversationType = IMEnum.ConversationType.SINGLE_CHAT;
                if (TextUtils.equals(String.valueOf(j), str)) {
                    conversationType = IMEnum.ConversationType.GROUP_CHAT;
                }
            }
            this.e.LJIIIIZZ = System.currentTimeMillis();
            execute("LoadMessageHandler_pull", new ITaskRunnable() { // from class: X.14fJ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    LoadMessageHandler loadMessageHandler = this.a;
                    int i3 = i;
                    String str2 = str;
                    long j3 = j;
                    int i4 = conversationType;
                    MessageDirection messageDirection2 = messageDirection;
                    long j4 = j2;
                    int i5 = i2;
                    loadMessageHandler.e.LJIIIZ = System.currentTimeMillis();
                    if (!loadMessageHandler.isPigeon()) {
                        i3 = 0;
                    }
                    loadMessageHandler.d = i3;
                    MessagesInConversationRequestBody.Builder builder = new MessagesInConversationRequestBody.Builder();
                    builder.conversation_id(str2);
                    builder.conversation_short_id(Long.valueOf(j3));
                    builder.conversation_type(Integer.valueOf(i4));
                    builder.direction(messageDirection2);
                    builder.anchor_index(Long.valueOf(j4));
                    if (i5 <= 0) {
                        i5 = 20;
                    }
                    builder.limit(Integer.valueOf(i5));
                    MessagesInConversationRequestBody messagesInConversationRequestBodyBuild = builder.build();
                    RequestBody.Builder builder2 = new RequestBody.Builder();
                    builder2.messages_in_conversation_body(messagesInConversationRequestBodyBuild);
                    loadMessageHandler.B3(i3, builder2.build(), str2);
                    return null;
                }
            }, new C20363214fL());
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "params invalid";
        l3(iMError);
    }
}
