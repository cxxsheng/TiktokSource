package com.bytedance.im.core.internal.link.handler;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.LeakMsgRepairToOldHandler;
import com.bytedance.im.core.internal.link.handler.conversation.ConversationRequestHelper;
import com.bytedance.im.core.internal.link.handler.msg.ConversationThreadMessageProcessor;
import com.bytedance.im.core.internal.manager.ConversationLastMsgInfoUpdateManager;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LeakMsgRepairToOldInfo;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.proto.ConversationMessage;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageDirection;
import com.bytedance.im.core.proto.MessagesInConversationRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class LeakMsgRepairToOldHandler extends IMBaseHandler<LeakMsgRepairToOldInfo> {
    public final LeakMsgRepairToOldInfo d;
    public final long e;
    public String f;
    public int g;
    public int h;
    public long i;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(2048)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void y3(RequestItem requestItem) {
        requestItem.x = ConversationRequestHelper.LIZ("leak_msg_old");
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.messages_in_conversation_body != null) {
            return true;
        }
        return false;
    }

    public LeakMsgRepairToOldHandler(IMSdkContext iMSdkContext, IRequestListener<LeakMsgRepairToOldInfo> iRequestListener) {
        super(IMCMD.GET_MESSAGES_BY_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
        this.d = new LeakMsgRepairToOldInfo();
        this.e = getSPUtils().getBaseMsgIndexV2();
    }

    public final Pair<Boolean, Boolean> F3(List<MessageBody> list, Range range) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        for (MessageBody messageBody : list) {
            long jLongValue = messageBody.index_in_conversation_v2.longValue();
            if (jLongValue >= this.e) {
                range.start = Math.min(range.start, jLongValue);
                range.end = Math.max(range.end, jLongValue);
            }
            if (jLongValue <= this.e) {
                z = true;
            }
            this.d.LJ++;
            if (this.imSdkContext.isPigeon() || messageBody.index_in_conversation.longValue() > this.i) {
                SaveMsgResult saveMsgResultO3 = getNewMsgNotifyHandlerMultiInstanceExt().o3(this.h, messageBody, true, 1);
                if (saveMsgResultO3 != null && saveMsgResultO3.message != null) {
                    MessageUtils messageUtils = getMessageUtils();
                    int svrStatus = saveMsgResultO3.message.getSvrStatus();
                    messageUtils.getClass();
                    if (svrStatus == 0) {
                        arrayList.add(saveMsgResultO3.message);
                    }
                    LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = this.d;
                    leakMsgRepairToOldInfo.LJFF++;
                    if (saveMsgResultO3.LIZ) {
                        leakMsgRepairToOldInfo.LJI++;
                    }
                }
            }
            z2 = true;
        }
        ((ConversationLastMsgInfoUpdateManager) getInstance(ConversationLastMsgInfoUpdateManager.class)).g3(this.f, "LeakMsgRepairToOldHandler", arrayList);
        return new Pair<>(Boolean.valueOf(z), Boolean.valueOf(z2));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) throws Throwable {
        boolean z;
        Boolean boolValueOf;
        boolean z2 = true;
        boolean z3 = false;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSuccess:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        ISQLiteDatabase iSQLiteDatabaseG3 = null;
        if (z) {
            List<MessageBody> list = requestItem.e.body.messages_in_conversation_body.messages;
            List<ConversationMessage> list2 = requestItem.e.body.messages_in_conversation_body.thread_messages;
            if (CollectionUtils.LIZ(list)) {
                if (!requestItem.e.body.messages_in_conversation_body.has_more.booleanValue() && ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                    List<Range> list3 = getLeakMsgRepairedRangeStore().get(this.f).copy().ranges;
                    long jMax = this.e;
                    if (!CollectionUtils.LIZ(list3)) {
                        jMax = Math.max(list3.get(0).start, jMax);
                    }
                    getLeakMsgRepairModelMultiInstanceExt().h3(this.f, new Range(this.e, jMax));
                }
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fe
                    @Override // java.lang.Runnable
                    public final void run() {
                        LeakMsgRepairToOldHandler leakMsgRepairToOldHandler = this.a;
                        LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = leakMsgRepairToOldHandler.d;
                        leakMsgRepairToOldInfo.LIZ = true;
                        leakMsgRepairToOldHandler.n3(leakMsgRepairToOldInfo);
                    }
                });
                return;
            }
            try {
                iSQLiteDatabaseG3 = getTransactionDelegate().g3("LeakMsgRepairToOldHandler.handleResponse()");
                try {
                    try {
                        boolValueOf = Boolean.valueOf(H3(list, list2));
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.lea10", "prres1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("handleResponse repair error", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        boolValueOf = Boolean.FALSE;
                        getTransactionDelegate().h3(iSQLiteDatabaseG3, "LeakMsgRepairToOldHandler.handleResponse()", z2);
                        final boolean zBooleanValue = boolValueOf.booleanValue();
                        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fc
                            @Override // java.lang.Runnable
                            public final void run() {
                                LeakMsgRepairToOldHandler leakMsgRepairToOldHandler = this.a;
                                RequestItem requestItem2 = requestItem;
                                boolean z4 = zBooleanValue;
                                leakMsgRepairToOldHandler.getClass();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("result:");
                                sb2.append(z4);
                                leakMsgRepairToOldHandler.logi(StringBuilderCache.release(sb2));
                                if (!z4 && requestItem2.e.body.messages_in_conversation_body.has_more.booleanValue()) {
                                    leakMsgRepairToOldHandler.G3(requestItem2.e.body.messages_in_conversation_body.next_cursor.longValue(), leakMsgRepairToOldHandler.f);
                                } else {
                                    LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = leakMsgRepairToOldHandler.d;
                                    leakMsgRepairToOldInfo.LIZ = true;
                                    leakMsgRepairToOldHandler.n3(leakMsgRepairToOldInfo);
                                }
                            }
                        });
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    z3 = z2;
                    getTransactionDelegate().h3(iSQLiteDatabaseG3, "LeakMsgRepairToOldHandler.handleResponse()", z3);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                z2 = false;
            } catch (Throwable th2) {
                th = th2;
                getTransactionDelegate().h3(iSQLiteDatabaseG3, "LeakMsgRepairToOldHandler.handleResponse()", z3);
                throw th;
            }
            getTransactionDelegate().h3(iSQLiteDatabaseG3, "LeakMsgRepairToOldHandler.handleResponse()", z2);
            final boolean zBooleanValue2 = boolValueOf.booleanValue();
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fc
                @Override // java.lang.Runnable
                public final void run() {
                    LeakMsgRepairToOldHandler leakMsgRepairToOldHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    boolean z4 = zBooleanValue2;
                    leakMsgRepairToOldHandler.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("result:");
                    sb2.append(z4);
                    leakMsgRepairToOldHandler.logi(StringBuilderCache.release(sb2));
                    if (!z4 && requestItem2.e.body.messages_in_conversation_body.has_more.booleanValue()) {
                        leakMsgRepairToOldHandler.G3(requestItem2.e.body.messages_in_conversation_body.next_cursor.longValue(), leakMsgRepairToOldHandler.f);
                    } else {
                        LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = leakMsgRepairToOldHandler.d;
                        leakMsgRepairToOldInfo.LIZ = true;
                        leakMsgRepairToOldHandler.n3(leakMsgRepairToOldInfo);
                    }
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fd
            @Override // java.lang.Runnable
            public final void run() {
                LeakMsgRepairToOldHandler leakMsgRepairToOldHandler = this.a;
                RequestItem requestItem2 = requestItem;
                leakMsgRepairToOldHandler.d.LJII = IMError.LIZ(requestItem2);
                leakMsgRepairToOldHandler.n3(leakMsgRepairToOldHandler.d);
            }
        });
    }

    public final void G3(long j, String str) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            Conversation conversation = getConversationListModel().getConversation(str);
            if (conversation != null && !conversation.isTemp() && !conversation.isLocal()) {
                if (!this.imSdkContext.isPigeon() && j <= Math.max(getSPUtils().F3(conversation.getConversationId()), conversation.getMinIndex())) {
                    LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = this.d;
                    IMError.Builder builderLIZIZ = IMError.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid anchorIndex less than minIndex, cid:");
                    sb.append(str);
                    sb.append(", anchorIndex:");
                    sb.append(j);
                    String strRelease = StringBuilderCache.release(sb);
                    IMError iMError = builderLIZIZ.LIZ;
                    iMError.LIZJ = strRelease;
                    leakMsgRepairToOldInfo.LJII = iMError;
                    n3(this.d);
                    return;
                }
                if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                    this.i = Math.max(getSPUtils().F3(str), conversation.getMinIndex());
                } else {
                    this.i = getSPUtils().F3(str);
                }
                int i = getOptions().recentLinkConfig.maxPullToOldWhenRepair;
                int i2 = this.g;
                if (i2 >= i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pull to many times, cid:");
                    sb2.append(str);
                    loge(StringBuilderCache.release(sb2));
                    n3(this.d);
                    return;
                }
                int i3 = i2 + 1;
                this.g = i3;
                this.d.LIZLLL = i3;
                this.f = str;
                this.h = conversation.getInboxType();
                MessagesInConversationRequestBody.Builder builder = new MessagesInConversationRequestBody.Builder();
                builder.conversation_id(conversation.getConversationId());
                builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
                builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
                builder.direction(MessageDirection.OLDER);
                builder.anchor_index(Long.valueOf(j));
                MessagesInConversationRequestBody messagesInConversationRequestBodyBuild = builder.build();
                RequestBody.Builder builder2 = new RequestBody.Builder();
                builder2.messages_in_conversation_body(messagesInConversationRequestBodyBuild);
                B3(this.h, builder2.build(), conversation.getConversationId());
                return;
            }
            LeakMsgRepairToOldInfo leakMsgRepairToOldInfo2 = this.d;
            IMError.Builder builderLIZIZ2 = IMError.LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invalid conversation, cid:");
            sb3.append(str);
            String strRelease2 = StringBuilderCache.release(sb3);
            IMError iMError2 = builderLIZIZ2.LIZ;
            iMError2.LIZJ = strRelease2;
            leakMsgRepairToOldInfo2.LJII = iMError2;
            n3(this.d);
            return;
        }
        LeakMsgRepairToOldInfo leakMsgRepairToOldInfo3 = this.d;
        IMError.Builder builderLIZIZ3 = IMError.LIZIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("invalid cid or anchorIndex, cid:");
        sb4.append(str);
        sb4.append(", anchorIndex:");
        sb4.append(j);
        String strRelease3 = StringBuilderCache.release(sb4);
        IMError iMError3 = builderLIZIZ3.LIZ;
        iMError3.LIZJ = strRelease3;
        leakMsgRepairToOldInfo3.LJII = iMError3;
        n3(this.d);
    }

    public final boolean H3(final List<MessageBody> list, List<ConversationMessage> list2) {
        Pair<Boolean, Boolean> pairF3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start, cid:");
        sb.append(this.f);
        sb.append(", messages:");
        sb.append(list.size());
        logi(StringBuilderCache.release(sb));
        final Range range = new Range(Long.MAX_VALUE, Long.MIN_VALUE);
        if (getIMDBManager().o3()) {
            pairF3 = (Pair) getIMMessageDBProxy().v3(this.f, "repair_msg_to_old_split", new Function0() { // from class: X.14ff
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.a.F3(list, range);
                }
            });
        } else {
            pairF3 = F3(list, range);
        }
        boolean zBooleanValue = ((Boolean) pairF3.first).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pairF3.second).booleanValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end, cid:");
        sb2.append(this.f);
        sb2.append(", reachBase:");
        sb2.append(zBooleanValue);
        sb2.append(", reachLocal:");
        sb2.append(zBooleanValue2);
        sb2.append(", range:");
        sb2.append(range);
        logi(StringBuilderCache.release(sb2));
        if (!zBooleanValue && !zBooleanValue2) {
            if (range.isValid()) {
                getLeakMsgRepairModelMultiInstanceExt().h3(this.f, range);
            }
        } else {
            List<Range> list3 = getLeakMsgRepairedRangeStore().get(this.f).copy().ranges;
            long jMax = this.e;
            if (!CollectionUtils.LIZ(list3)) {
                jMax = Math.max(list3.get(0).start, range.end);
            } else {
                long j = range.end;
                if (j > this.e) {
                    jMax = j;
                }
            }
            getLeakMsgRepairModelMultiInstanceExt().h3(this.f, new Range(this.e, jMax));
        }
        LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = this.d;
        leakMsgRepairToOldInfo.LIZIZ = zBooleanValue;
        leakMsgRepairToOldInfo.LIZJ = zBooleanValue2;
        ((ArrayList) leakMsgRepairToOldInfo.LJIIIIZZ).add(range.copy());
        leakMsgRepairToOldInfo.LJIIIZ.merge(range.copy());
        if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
            ConversationThreadMessageProcessor conversationThreadMessageProcessor = (ConversationThreadMessageProcessor) getInstance(ConversationThreadMessageProcessor.class);
            int i = this.h;
            conversationThreadMessageProcessor.getClass();
            ConversationThreadMessageProcessor.i3(conversationThreadMessageProcessor, i, list2, "LeakMsgRepairToOldHandler ");
        }
        if (!zBooleanValue && !zBooleanValue2) {
            return false;
        }
        return true;
    }
}
