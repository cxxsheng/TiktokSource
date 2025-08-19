package com.bytedance.im.core.repair.handler;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.ConversationRequestHelper;
import com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor;
import com.bytedance.im.core.internal.manager.ConversationLastMsgInfoUpdateManager;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.ConversationMessage;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessagesInConversationRequestBody;
import com.bytedance.im.core.proto.MessagesInConversationResponseBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class PullConversationMsgHandler extends IMBaseHandler<MessageBody> {
    public String d;
    public long e;
    public int f;
    public int g;
    public final int h;
    public int i;
    public boolean j;
    public final int k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final long f7866m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public int r;
    public List<Long> s;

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
        if (getCommonUtil().useHandlerExecutor(268435456)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void y3(RequestItem requestItem) {
        requestItem.x = ConversationRequestHelper.LIZ("pull_conv");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    public final Pair<MessageBody, List<Message>> F3(List<MessageBody> list) {
        ArrayList arrayList = new ArrayList();
        MessageBody messageBody = null;
        for (MessageBody messageBody2 : list) {
            if (getMessageUtils().r3(messageBody2, 0L)) {
                SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.g, messageBody2, true, 1);
                if (saveMsgResultO3 != null && saveMsgResultO3.message != null) {
                    MessageUtils messageUtils = getMessageUtils();
                    int svrStatus = saveMsgResultO3.message.getSvrStatus();
                    messageUtils.getClass();
                    if (svrStatus == 0) {
                        arrayList.add(saveMsgResultO3.message);
                        messageBody = messageBody2;
                    }
                }
                if (this.q && saveMsgResultO3 != null && saveMsgResultO3.message != null && saveMsgResultO3.LIZ) {
                    MessageUtils messageUtils2 = getMessageUtils();
                    int svrStatus2 = saveMsgResultO3.message.getSvrStatus();
                    messageUtils2.getClass();
                    if (svrStatus2 == 0 && saveMsgResultO3.message.getIndex() >= this.l && saveMsgResultO3.message.getIndex() <= this.f7866m) {
                        this.r++;
                        if (this.s == null) {
                            this.s = new ArrayList();
                        }
                        if (this.r <= 50) {
                            ((ArrayList) this.s).add(Long.valueOf(saveMsgResultO3.message.getMsgId()));
                        }
                    }
                }
            }
        }
        return new Pair<>(messageBody, arrayList);
    }

    public PullConversationMsgHandler(IMSdkContext iMSdkContext, IRequestListener<MessageBody> iRequestListener) {
        this(iMSdkContext, false, 0, 0, 0L, 0L, 0L, false, false, iRequestListener);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) throws NumberFormatException {
        boolean z;
        Pair<MessageBody, List<Message>> pairF3;
        String json;
        if (requestItem.p3() && z3(requestItem)) {
            MessagesInConversationResponseBody messagesInConversationResponseBody = requestItem.e.body.messages_in_conversation_body;
            final List<MessageBody> list = messagesInConversationResponseBody.messages;
            List<ConversationMessage> list2 = messagesInConversationResponseBody.thread_messages;
            if (list != null && !list.isEmpty()) {
                if (!getIMClient().getOptions().adjustConversationCheck && this.i == 0) {
                    this.j = true;
                    n3(list.get(list.size() - 1));
                }
                int size = this.i + list.size();
                this.i = size;
                if (size < this.h && messagesInConversationResponseBody.has_more.booleanValue()) {
                    G3(this.g, this.e, this.f, list.get(0).index_in_conversation.longValue(), this.d);
                    z = false;
                } else {
                    z = true;
                }
                if (getIMDBManager().o3()) {
                    pairF3 = (Pair) getIMMessageDBProxy().v3(this.d, "pull_conv_msg_split", new Function0() { // from class: X.14fI
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return this.a.F3(list);
                        }
                    });
                } else {
                    pairF3 = F3(list);
                }
                Object obj = pairF3.first;
                List list3 = (List) pairF3.second;
                if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                    ConversationThreadMessageProcessor conversationThreadMessageProcessor = (ConversationThreadMessageProcessor) getInstance(ConversationThreadMessageProcessor.class);
                    int i = this.g;
                    conversationThreadMessageProcessor.getClass();
                    ConversationThreadMessageProcessor.i3(conversationThreadMessageProcessor, i, list2, "PullConversationMsgHandler");
                }
                if (getIMClient().getOptions().adjustConversationCheck && ((!this.j && obj != null) || z)) {
                    this.j = true;
                    n3(obj);
                }
                ((ConversationLastMsgInfoUpdateManager) getInstance(ConversationLastMsgInfoUpdateManager.class)).g3(this.d, "PullConversationMsgHandler", list3);
                if (this.s != null && this.r > 0) {
                    try {
                        json = GsonUtil.getGson().toJson(this.s);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.rep6.ha.pul6", "afprmebo", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("report repaired_msg_count", th);
                    }
                } else {
                    json = "";
                }
                if (z) {
                    if (this.q && this.r > 0) {
                        HashMap map = new HashMap();
                        map.put("conversation_id", this.d);
                        map.put("repaired_msg_count", String.valueOf(this.r));
                        if (this.s != null) {
                            try {
                                map.put("repaired_msg_ids", json);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.i.co.rep6.ha.pul6", "rrep1per10", "java/lang/Throwable", ProfileManager.VERSION);
                                loge("report repaired_msg_count", th2);
                            }
                        }
                        getReportManager().h3(ClientMetricType.COUNTER, "msg_repair_performed", map);
                    }
                    if (this.q) {
                        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
                        String str = this.d;
                        iMPerfMonitor.R3(this.k, this.r, System.currentTimeMillis() - this.n, str, json, null, this.o, this.p);
                        return;
                    }
                    return;
                }
                return;
            }
            n3(null);
            return;
        }
        k3(requestItem);
    }

    public final void G3(int i, long j, int i2, long j2, String str) {
        if (TextUtils.isEmpty(str)) {
            l3(IMError.LIZ(RequestItem.g3(this.imSdkContext, -1015)));
            return;
        }
        if (j2 < 0) {
            j2 = 0;
        }
        this.d = str;
        this.e = j;
        this.f = i2;
        this.g = i;
        MessagesInConversationRequestBody.Builder builder = new MessagesInConversationRequestBody.Builder();
        builder.conversation_id(this.d);
        builder.conversation_short_id(Long.valueOf(this.e));
        builder.conversation_type(Integer.valueOf(this.f));
        builder.direction(MessageDirection.OLDER);
        builder.anchor_index(Long.valueOf(j2));
        MessagesInConversationRequestBody messagesInConversationRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.messages_in_conversation_body(messagesInConversationRequestBodyBuild);
        B3(i, builder2.build(), new Object[0]);
    }

    public PullConversationMsgHandler(IMSdkContext iMSdkContext, boolean z, int i, int i2, long j, long j2, long j3, boolean z2, boolean z3, IRequestListener<MessageBody> iRequestListener) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
        this.o = z;
        this.h = i;
        this.q = z2;
        this.k = i2;
        this.l = j;
        this.f7866m = j2;
        this.n = j3;
        this.p = z3;
    }
}
