package com.bytedance.im.core.internal.link.handler.sendmsg;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.OptRequestManagerOptions;
import com.bytedance.im.core.abtest.SendMsgWsRetryIntervalConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkSendMsgZTAuthCacheAB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.sendmsg.SendMsgHandler;
import com.bytedance.im.core.internal.manager.ConversationLastMsgInfoUpdateManager;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.im.core.internal.mi.RetryMessageCenter$mHandler$2$1;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task_manage.task_checker.SendMsgKvTaskExistChecker;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.SendMsgCache;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MetricsInfo;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.cache.SendMsgZTAuthCacheManager;
import com.bytedance.im.core.proto.ClientMetricType;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.SendMessageResponseBody;
import com.bytedance.im.core.proto.SendMessageStatus;
import com.bytedance.im.core.search.split.FtsMsgUpdateHelper;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SendMsgHandler extends IMBaseHandler<Message> {
    public final SendMsgMetrics d;
    public int e;
    public Message f;
    public volatile boolean g;
    public volatile SendMsgNetworkInterceptor h;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final int v3() {
        return 1;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.HIGH, DbType.MSG);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(1)) {
            return ExecutorType.SEND_MESSAGE;
        }
        return null;
    }

    public final String H3() {
        if (this.f == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append(this.f.getUuid());
        sb.append(", ");
        sb.append(this.f.getMsgStatus());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final int w3() {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        SendMsgWsRetryIntervalConfig sendMsgWsRetryIntervalConfig = new SendMsgWsRetryIntervalConfig(1000);
        aBSettingsManager.getClass();
        return ((SendMsgWsRetryIntervalConfig) ABSettingsManager.LIZLLL(context, "imsdk_send_msg_ws_retry", sendMsgWsRetryIntervalConfig, false)).LIZIZ();
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.send_message_body != null) {
            return true;
        }
        return false;
    }

    public SendMsgHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.SEND_MESSAGE.getValue(), iMSdkContext);
        this.d = new SendMsgMetrics();
        this.g = false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void y3(RequestItem requestItem) {
        if (!this.imSdkContext.getOptions().imSdkTraceConfig.enableNetworkTrace) {
            return;
        }
        SendMsgNetworkInterceptor sendMsgNetworkInterceptor = new SendMsgNetworkInterceptor(this.imSdkContext, this.d);
        sendMsgNetworkInterceptor.d = requestItem;
        this.h = sendMsgNetworkInterceptor;
        SendMsgNetworkInterceptor sendMsgNetworkInterceptor2 = this.h;
        if (requestItem.imSdkContext.getOptions().imSdkTraceConfig.enableNetworkTrace) {
            requestItem.A = sendMsgNetworkInterceptor2;
        }
    }

    public final void K3(final Message message) {
        final ReferenceInfo referenceInfo = message.getReferenceInfo();
        if (referenceInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key ref_");
            sb.append(referenceInfo.referenced_message_id);
            logi(StringBuilderCache.release(sb));
            Message messageLJJZZI = getIMMsgDaoDelegate().LJJZZI(referenceInfo.referenced_message_id.longValue(), message.getConversationId());
            if (messageLJJZZI != null) {
                if (messageLJJZZI.isDeleted()) {
                    ReferenceInfo.Builder builderNewBuilder = referenceInfo.newBuilder();
                    builderNewBuilder.referenced_message_status(MessageStatus.DELETED);
                    referenceInfo = builderNewBuilder.build();
                } else if (messageLJJZZI.isRecalled()) {
                    ReferenceInfo.Builder builderNewBuilder2 = referenceInfo.newBuilder();
                    builderNewBuilder2.referenced_message_status(MessageStatus.RECALLED);
                    referenceInfo = builderNewBuilder2.build();
                }
            }
            writeKvDB("SendMsgHandler.updateReference", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14jn
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    SendMsgHandler sendMsgHandler = this.a;
                    Message message2 = message;
                    ReferenceInfo referenceInfo2 = referenceInfo;
                    InterfaceC20381214iF iMMsgKvDaoDelegate = sendMsgHandler.getIMMsgKvDaoDelegate();
                    message2.getConversationId();
                    String uuid = message2.getUuid();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ref_");
                    sb2.append(referenceInfo2.referenced_message_id);
                    return Boolean.valueOf(iMMsgKvDaoDelegate.Z2(uuid, StringBuilderCache.release(sb2), GsonProtectorUtils.toJson(GsonUtil.getGson(), referenceInfo2)));
                }
            });
        }
    }

    public SendMsgHandler(IMSdkContext iMSdkContext, IRequestListener<Message> iRequestListener) {
        super(IMCMD.SEND_MESSAGE.getValue(), iMSdkContext, iRequestListener);
        this.d = new SendMsgMetrics();
        this.g = false;
    }

    public final void F3(Message message, Map<String, String> map) {
        this.d.LJIIIZ = SystemClock.uptimeMillis();
        SendMsgMetrics sendMsgMetrics = this.d;
        sendMsgMetrics.LJIIIIZZ = sendMsgMetrics.LJIIIZ - this.d.LIZ;
        G3(message, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x031d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G3(final com.bytedance.im.core.model.Message r14, java.util.Map<java.lang.String, java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.sendmsg.SendMsgHandler.G3(com.bytedance.im.core.model.Message, java.util.Map):void");
    }

    public final void J3(final Message message, final Map<String, String> map) {
        long index;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOptSendMsgHandler=");
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        OptRequestManagerOptions optRequestManagerOptions = new OptRequestManagerOptions();
        optRequestManagerOptions.LIZIZ();
        sb.append(optRequestManagerOptions.LIZ());
        logd(StringBuilderCache.release(sb));
        if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
            if (message == null) {
                k3(RequestItem.g3(this.imSdkContext, -1015));
                return;
            }
            this.d.LIZ = SystemClock.uptimeMillis();
            message.setMsgStatus(1);
            message.getLocalExt().put("s:wait_for_send", ProfileManager.VERSION);
            this.d.LIZ = SystemClock.uptimeMillis();
            getSendMsgCache().g3(message);
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14gd
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final SendMsgHandler sendMsgHandler = this.a;
                    Message message2 = message;
                    boolean zUpdateMessage = sendMsgHandler.getIMMsgDaoDelegate().updateMessage(message2, false, true);
                    sendMsgHandler.K3(message2);
                    final Conversation conversationI3 = sendMsgHandler.getIMConversationDaoReadDelegate().i3(message2.getConversationId());
                    if (conversationI3 == null) {
                        return null;
                    }
                    ((ConversationLastMsgInfoUpdateManager) sendMsgHandler.getInstance(ConversationLastMsgInfoUpdateManager.class)).h3(conversationI3, Collections.singletonList(message2));
                    conversationI3.setUpdatedTime(Math.max(conversationI3.getUpdatedTime(), conversationI3.getLastMessageCreateTime()));
                    conversationI3.setDisplayed(0);
                    DbUpdateConversationParam.Builder builder = new DbUpdateConversationParam.Builder();
                    builder.LIZJ = true;
                    builder.LIZLLL = true;
                    builder.LJ = true;
                    builder.LJFF = true;
                    builder.LJI = true;
                    builder.LJII = true;
                    builder.LIZIZ = true;
                    builder.LJIIIIZZ = true;
                    final DbUpdateConversationParam dbUpdateConversationParamLIZ = builder.LIZ();
                    sendMsgHandler.executeWrite("updateLastMsgToConversation", DbType.CONV, DbExePriority.HIGH, new ITaskRunnable() { // from class: X.14ge
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                            return Boolean.valueOf(sendMsgHandler2.getIMConversationDaoDelegate().LJJIJIL(conversationI3, dbUpdateConversationParamLIZ));
                        }
                    });
                    sendMsgHandler.getSPUtils().w4(message2.getConversationId(), false);
                    if (!zUpdateMessage) {
                        return conversationI3;
                    }
                    ((FtsMsgUpdateHelper) sendMsgHandler.getInstance(FtsMsgUpdateHelper.class)).h3(message2);
                    return conversationI3;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14gi
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    SendMsgHandler sendMsgHandler = this.a;
                    Conversation conversation = (Conversation) obj;
                    if (conversation == null) {
                        sendMsgHandler.getClass();
                        return;
                    }
                    ConversationListModel conversationListModel = sendMsgHandler.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(conversation);
                    builder.withOldReason(2);
                    builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                    builder.from("SendMsgHandler afterSaveMessageAndUpdateConversation");
                    conversationListModel.k1(builder.build());
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("SendMsgHandler_saveMessageAsync", DbType.MSG, DbAction.WRITE, DbExePriority.HIGH, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            dbTaskParams.LJI = getExecutorFactory().I0();
            executeDB(dbTaskParams);
            this.d.LIZIZ = SystemClock.uptimeMillis();
            long jUptimeMillis = SystemClock.uptimeMillis();
            SendMsgMetrics sendMsgMetrics = this.d;
            sendMsgMetrics.LIZJ = jUptimeMillis - sendMsgMetrics.LIZIZ;
            SendMsgMetrics sendMsgMetrics2 = this.d;
            sendMsgMetrics2.LIZLLL = jUptimeMillis - sendMsgMetrics2.LIZ;
            this.d.LJ = SystemClock.uptimeMillis() - jUptimeMillis;
            this.d.LJFF = SystemClock.uptimeMillis();
            getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14kt
                @Override // java.lang.Runnable
                public final void run() {
                    SendMsgHandler sendMsgHandler = this.a;
                    sendMsgHandler.getObserverUtils().onSendMessage(IMEnum.StatusCode.OK, message, sendMsgHandler.d);
                }
            });
            F3(message, map);
            return;
        }
        IMSdkContext context2 = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context2, "context");
        OptRequestManagerOptions optRequestManagerOptions2 = new OptRequestManagerOptions();
        optRequestManagerOptions2.LIZIZ();
        if (optRequestManagerOptions2.LIZ()) {
            if (message == null) {
                k3(RequestItem.g3(this.imSdkContext, -1015));
                return;
            }
            this.d.LIZ = SystemClock.uptimeMillis();
            message.setMsgStatus(1);
            message.getLocalExt().put("s:wait_for_send", ProfileManager.VERSION);
            this.d.LIZ = SystemClock.uptimeMillis();
            getSendMsgCache().g3(message);
            ITaskRunnable iTaskRunnable2 = new ITaskRunnable() { // from class: X.14gf
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final SendMsgHandler sendMsgHandler = this.a;
                    final Message message2 = message;
                    boolean zUpdateMessage = sendMsgHandler.getIMMsgDaoDelegate().updateMessage(message2, false, true);
                    sendMsgHandler.K3(message2);
                    sendMsgHandler.executeWrite("updateLastMsgToConversation", DbType.CONV, DbExePriority.HIGH, new ITaskRunnable() { // from class: X.14gg
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                            return Boolean.valueOf(sendMsgHandler2.getIMConversationDaoDelegate().updateLastMsgToConversation(message2));
                        }
                    });
                    sendMsgHandler.getSPUtils().w4(message2.getConversationId(), false);
                    if (zUpdateMessage) {
                        ((FtsMsgUpdateHelper) sendMsgHandler.getInstance(FtsMsgUpdateHelper.class)).h3(message2);
                    }
                    return Boolean.valueOf(zUpdateMessage);
                }
            };
            ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14kx
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    SendMsgHandler sendMsgHandler = this.a;
                    sendMsgHandler.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("saveMessageAsync result:");
                    sb2.append(obj);
                    sendMsgHandler.logi(StringBuilderCache.release(sb2));
                }
            };
            DbTaskParams dbTaskParams2 = new DbTaskParams("SendMsgHandler_saveMessageAsync", DbType.MSG, DbAction.WRITE, DbExePriority.HIGH, iTaskRunnable2);
            dbTaskParams2.LJFF = iTaskCallback2;
            dbTaskParams2.LJI = getExecutorFactory().I0();
            executeDB(dbTaskParams2);
            this.d.LIZIZ = SystemClock.uptimeMillis();
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            SendMsgMetrics sendMsgMetrics3 = this.d;
            sendMsgMetrics3.LIZJ = jUptimeMillis2 - sendMsgMetrics3.LIZIZ;
            SendMsgMetrics sendMsgMetrics4 = this.d;
            sendMsgMetrics4.LIZLLL = jUptimeMillis2 - sendMsgMetrics4.LIZ;
            final Conversation conversation = getConversationListModel().getConversation(message.getConversationId());
            if (conversation != null) {
                Message lastMessage = conversation.getLastMessage();
                if (lastMessage != null) {
                    index = lastMessage.getIndex();
                } else {
                    index = Long.MIN_VALUE;
                }
                if (index < message.getIndex()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zIsDisplayed = true ^ conversation.isDisplayed();
                if (z || zIsDisplayed) {
                    conversation.setLastMessage(message);
                    ConversationExtUtilKt.LJIIZILJ(conversation, this.imSdkContext);
                    conversation.setLastMessageIndex(message.getIndex());
                    conversation.setUpdatedTime(message.getCreatedAt());
                    conversation.setDisplayed(0);
                    getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14gj
                        @Override // java.lang.Runnable
                        public final void run() {
                            SendMsgHandler sendMsgHandler = this.a;
                            Conversation conversation2 = conversation;
                            ConversationListModel conversationListModel = sendMsgHandler.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation(conversation2);
                            UpdateConversationInfo updateConversationInfo = builder.LIZ;
                            updateConversationInfo.LIZJ = true;
                            updateConversationInfo.LIZIZ = true;
                            builder.withOldReason(2);
                            builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                            builder.from("SendMsgHandler afterSaveMsg");
                            conversationListModel.k1(builder.build());
                        }
                    });
                    this.d.LJ = SystemClock.uptimeMillis() - jUptimeMillis2;
                }
            }
            this.d.LJFF = SystemClock.uptimeMillis();
            getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14kw
                @Override // java.lang.Runnable
                public final void run() {
                    SendMsgHandler sendMsgHandler = this.a;
                    sendMsgHandler.getObserverUtils().onSendMessage(IMEnum.StatusCode.OK, message, sendMsgHandler.d);
                }
            });
            F3(message, map);
            return;
        }
        if (message == null) {
            k3(RequestItem.g3(this.imSdkContext, -1015));
            return;
        }
        message.setMsgStatus(1);
        message.getLocalExt().put("s:wait_for_send", ProfileManager.VERSION);
        this.d.LIZ = SystemClock.uptimeMillis();
        getSendMsgCache().g3(message);
        ITaskRunnable iTaskRunnable3 = new ITaskRunnable() { // from class: X.14gh
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                SendMsgHandler sendMsgHandler = this.a;
                Message message2 = message;
                boolean zUpdateMessage = sendMsgHandler.getIMMsgDaoDelegate().updateMessage(message2, false, true);
                sendMsgHandler.K3(message2);
                sendMsgHandler.getIMConversationDaoDelegate().updateLastMsgToConversation(message2);
                sendMsgHandler.getSPUtils().w4(message2.getConversationId(), false);
                return Boolean.valueOf(zUpdateMessage);
            }
        };
        ITaskCallback<T> iTaskCallback3 = new ITaskCallback() { // from class: X.14ky
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                SendMsgHandler sendMsgHandler = this.a;
                sendMsgHandler.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SendMsgHandler_doSaveWithOptimization result:");
                sb2.append(obj);
                sendMsgHandler.logi(StringBuilderCache.release(sb2));
            }
        };
        DbTaskParams dbTaskParams3 = new DbTaskParams("SendMsgHandler_doSaveWithOptimization", DbType.MSG, DbAction.WRITE, DbExePriority.HIGH, iTaskRunnable3);
        dbTaskParams3.LJFF = iTaskCallback3;
        dbTaskParams3.LJI = getExecutorFactory().h0();
        executeDB(dbTaskParams3);
        this.d.LIZIZ = SystemClock.uptimeMillis();
        getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14kr
            @Override // java.lang.Runnable
            public final void run() {
                long index2;
                boolean z2;
                final SendMsgHandler sendMsgHandler = this.a;
                final Message message2 = message;
                final Map<String, String> map2 = map;
                sendMsgHandler.getClass();
                long jUptimeMillis3 = SystemClock.uptimeMillis();
                SendMsgMetrics sendMsgMetrics5 = sendMsgHandler.d;
                sendMsgMetrics5.LIZJ = jUptimeMillis3 - sendMsgMetrics5.LIZIZ;
                SendMsgMetrics sendMsgMetrics6 = sendMsgHandler.d;
                sendMsgMetrics6.LIZLLL = jUptimeMillis3 - sendMsgMetrics6.LIZ;
                final Conversation conversation2 = sendMsgHandler.getConversationListModel().getConversation(message2.getConversationId());
                if (conversation2 != null) {
                    Message lastMessage2 = conversation2.getLastMessage();
                    if (lastMessage2 != null) {
                        index2 = lastMessage2.getIndex();
                    } else {
                        index2 = Long.MIN_VALUE;
                    }
                    if (index2 < message2.getIndex()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z3 = !conversation2.isDisplayed();
                    if (z2 || z3) {
                        conversation2.setLastMessage(message2);
                        ConversationExtUtilKt.LJIIZILJ(conversation2, sendMsgHandler.imSdkContext);
                        conversation2.setLastMessageIndex(message2.getIndex());
                        conversation2.setUpdatedTime(message2.getCreatedAt());
                        conversation2.setDisplayed(0);
                        sendMsgHandler.getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14gk
                            @Override // java.lang.Runnable
                            public final void run() {
                                SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                                Conversation conversation3 = conversation2;
                                ConversationListModel conversationListModel = sendMsgHandler2.getConversationListModel();
                                UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                builder.withConversation(conversation3);
                                UpdateConversationInfo updateConversationInfo = builder.LIZ;
                                updateConversationInfo.LIZJ = true;
                                updateConversationInfo.LIZIZ = true;
                                builder.withOldReason(2);
                                builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                builder.from("SendMsgHandler afterSaveMsg");
                                conversationListModel.k1(builder.build());
                            }
                        });
                        sendMsgHandler.d.LJ = SystemClock.uptimeMillis() - jUptimeMillis3;
                    }
                    if (!sendMsgHandler.getIMClient().getOptions().sendIgnoreTicket && TextUtils.isEmpty(conversation2.getTicket())) {
                        sendMsgHandler.d.LJI = true;
                        final long jUptimeMillis4 = SystemClock.uptimeMillis();
                        sendMsgHandler.getIMHandlerCenter().getConversationInfoByConvIdAndShortId(conversation2.getInboxType(), conversation2.getConversationId(), conversation2.getConversationShortId(), conversation2.getConversationType(), new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.sendmsg.SendMsgHandler.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                SendMsgHandler.this.d.LJII = SystemClock.uptimeMillis() - jUptimeMillis4;
                                SendMsgHandler.this.F3(message2, map2);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation3) {
                                SendMsgHandler.this.d.LJII = SystemClock.uptimeMillis() - jUptimeMillis4;
                                SendMsgHandler.this.F3(message2, map2);
                            }
                        });
                    } else {
                        sendMsgHandler.F3(message2, map2);
                    }
                } else {
                    sendMsgHandler.k3(RequestItem.g3(sendMsgHandler.imSdkContext, -1017));
                }
                sendMsgHandler.d.LJFF = SystemClock.uptimeMillis();
                sendMsgHandler.getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14kv
                    public final /* synthetic */ boolean b = true;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                        boolean z4 = this.b;
                        Message message3 = message2;
                        ObserverUtils observerUtils = sendMsgHandler2.getObserverUtils();
                        if (z4) {
                            i = IMEnum.StatusCode.OK;
                        } else {
                            i = -3001;
                        }
                        observerUtils.onSendMessage(i, message3, sendMsgHandler2.d);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        final boolean z;
        boolean z2;
        boolean z3 = true;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        final Message message = (Message) requestItem.k3(0);
        if (requestItem.e != null && requestItem.e.body != null && requestItem.e.body.send_message_body != null && requestItem.e.body.send_message_body.status != null && SendMessageStatus.USER_NOT_IN_CONVERSATION.getValue() == requestItem.e.body.send_message_body.status.intValue() && message.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT && getIMClient().getBridge().isWsConnected()) {
            logi("status is user not in conv, disconnect ws");
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_ws_switch_error";
            teaEventMonitorBuilder.LJ(1.0f);
            getIMClient().getBridge().disconnectWs();
        }
        this.d.LJIIJ = SystemClock.uptimeMillis();
        SendMsgMetrics sendMsgMetrics = this.d;
        sendMsgMetrics.LJIIJJI = sendMsgMetrics.LJIIJ - this.d.LJIIIZ;
        this.g = true;
        SendMsgKvTaskExistChecker sendMsgKvTaskExistChecker = getTaskCheckerManager().o;
        String uuid = message.getUuid();
        sendMsgKvTaskExistChecker.getClass();
        if (!TextUtils.isEmpty(uuid)) {
            ((ConcurrentHashMap) sendMsgKvTaskExistChecker.LIZ).remove(uuid);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        sb.append(", isSuccess:");
        sb.append(z);
        sb.append(", msg_uuid:");
        sb.append(message.getUuid());
        sb.append(", push_msg:");
        sb.append(H3());
        sb.append(", isAutoRetry:");
        sb.append(this.d.LJIJI);
        logi(StringBuilderCache.release(sb));
        RetryMessageCenter retryMessageCenter = getRetryMessageCenter();
        if (!z && this.f == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = this.d.LJIJI;
        int i = requestItem.h;
        retryMessageCenter.getClass();
        if (retryMessageCenter.imSdkContext.LJIIIZ.getOptions().autoRetrySend) {
            IMLogInternal iMLogInternal = retryMessageCenter.imSdkContext.getIMLogInternal();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("msg:{");
            sb2.append(message.getUuid());
            sb2.append(", ");
            sb2.append(z2);
            sb2.append(", ");
            sb2.append(z4);
            sb2.append(", ");
            sb2.append(i);
            sb2.append("}, retryingUuid:");
            sb2.append(retryMessageCenter.d);
            iMLogInternal.i(StringBuilderCache.release(sb2));
            synchronized (retryMessageCenter) {
                if (Intrinsics.areEqual(message.getUuid(), retryMessageCenter.d)) {
                    retryMessageCenter.d = null;
                }
                if (!z2 && i == -1000) {
                    if (!z4) {
                        if (!retryMessageCenter.j3().contains(message.getUuid())) {
                            retryMessageCenter.j3().add(message.getUuid());
                        }
                    } else {
                        retryMessageCenter.n3(retryMessageCenter.b * 3);
                    }
                    RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I3 = retryMessageCenter.i3();
                    if (retryMessageCenter$mHandler$2$1I3 != null && !QmiHandler.hasMessages2(retryMessageCenter$mHandler$2$1I3, 1)) {
                        retryMessageCenter$mHandler$2$1I3.sendEmptyMessageDelayed(1, retryMessageCenter.b);
                    }
                    IMLogInternal iMLogInternal2 = retryMessageCenter.imSdkContext.getIMLogInternal();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("intercept, retryUuidQueue:");
                    sb3.append(retryMessageCenter.j3());
                    sb3.append(", nextBeatPeriodWs:");
                    sb3.append(retryMessageCenter.b);
                    iMLogInternal2.i(StringBuilderCache.release(sb3));
                } else {
                    retryMessageCenter.n3(retryMessageCenter.h3());
                    retryMessageCenter.j3().remove(message.getUuid());
                    if (z4 && (!retryMessageCenter.j3().isEmpty())) {
                        RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I32 = retryMessageCenter.i3();
                        if (retryMessageCenter$mHandler$2$1I32 != null) {
                            QmiHandler.removeMessages2(retryMessageCenter$mHandler$2$1I32, 1);
                        }
                        RetryMessageCenter$mHandler$2$1 retryMessageCenter$mHandler$2$1I33 = retryMessageCenter.i3();
                        if (retryMessageCenter$mHandler$2$1I33 != null) {
                            retryMessageCenter$mHandler$2$1I33.sendEmptyMessage(1);
                        }
                    }
                    IMLogInternal iMLogInternal3 = retryMessageCenter.imSdkContext.getIMLogInternal();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("pass, retryUuidQueue:");
                    sb4.append(retryMessageCenter.j3());
                    sb4.append(", nextBeatPeriodWs:");
                    sb4.append(retryMessageCenter.b);
                    iMLogInternal3.i(StringBuilderCache.release(sb4));
                    z3 = false;
                }
            }
            if (z3) {
                logi("SendMsgHandler ", "handleResponse retry in the future");
                getSendMsgCache().h3(message);
                return;
            }
        }
        final Message messageI3 = I3(requestItem, message, z);
        getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14kq
            @Override // java.lang.Runnable
            public final void run() {
                final boolean z5;
                SendMessageResponseBody sendMessageResponseBody;
                final String str;
                final String conversationId;
                final Conversation conversation;
                String uuid2;
                ResponseBody responseBody;
                SendMessageResponseBody sendMessageResponseBody2;
                final ConversationInfoV2 conversationInfoV2;
                final SendMsgHandler sendMsgHandler = this.a;
                final RequestItem requestItem2 = requestItem;
                Message message2 = message;
                final Message message3 = messageI3;
                boolean z6 = z;
                sendMsgHandler.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                SendMsgMetrics sendMsgMetrics2 = sendMsgHandler.d;
                sendMsgMetrics2.LJIILIIL = jUptimeMillis - sendMsgMetrics2.LJIIJ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onCallback, seqId:");
                sb5.append(requestItem2.a);
                sb5.append(", msg_uuid:");
                sb5.append(message2.getUuid());
                sendMsgHandler.logi(StringBuilderCache.release(sb5));
                if (message3 != null) {
                    final Conversation conversation2 = sendMsgHandler.getConversationListModel().getConversation(message3.getConversationId());
                    if (conversation2 != null) {
                        Message lastMessage = conversation2.getLastMessage();
                        if (lastMessage != null) {
                            uuid2 = lastMessage.getUuid();
                        } else {
                            uuid2 = message3.getUuid();
                        }
                        boolean zEquals = TextUtils.equals(uuid2, message3.getUuid());
                        if (z6 && conversation2.isThreadChat() && conversation2.isLocal() && requestItem2.e != null && (responseBody = requestItem2.e.body) != null && (sendMessageResponseBody2 = responseBody.send_message_body) != null && (conversationInfoV2 = sendMessageResponseBody2.conversation) != null) {
                            conversation2.setConversationShortId(conversationInfoV2.conversation_short_id.longValue());
                            final long createdAt = message3.getCreatedAt();
                            sendMsgHandler.executeDB(new DbTaskParams("saveThreadAsync", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14iZ
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    final SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                                    Conversation conversation3 = conversation2;
                                    final Conversation conversation4 = sendMsgHandler2.getConvertUtils().j3("update_thread_info", conversation3.getInboxType(), conversation3, conversationInfoV2, createdAt).LIZ;
                                    boolean zUpdateConversation = sendMsgHandler2.getIMConversationDaoDelegate().updateConversation(conversation4, false);
                                    sendMsgHandler2.getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14gn
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            SendMsgHandler sendMsgHandler3 = sendMsgHandler2;
                                            Conversation conversation5 = conversation4;
                                            ConversationListModel conversationListModel = sendMsgHandler3.getConversationListModel();
                                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                            builder.withConversation(conversation5);
                                            builder.from("saveThread");
                                            conversationListModel.k1(builder.build());
                                        }
                                    });
                                    final Message messageT2 = sendMsgHandler2.getIMMsgDaoDelegate().T2(conversation4.getRootMessageClientId());
                                    if (messageT2 != null) {
                                        messageT2.addExt("a:thread_id", conversation4.getConversationId());
                                        messageT2.addExt("a:is_thread_root_msg", ProfileManager.VERSION);
                                        if (!sendMsgHandler2.getIMMsgDaoDelegate().updateMessage(messageT2, false, false)) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("update thread root msg failed ");
                                            sb6.append(messageT2.getUuid());
                                            sendMsgHandler2.loge(StringBuilderCache.release(sb6));
                                        }
                                        sendMsgHandler2.getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14ia
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                SendMsgHandler sendMsgHandler3 = sendMsgHandler2;
                                                Message message4 = messageT2;
                                                ObserverUtils observerUtils = sendMsgHandler3.getObserverUtils();
                                                observerUtils.getClass();
                                                observerUtils.onUpdateMessage(Collections.singletonList(message4), 11);
                                            }
                                        });
                                    }
                                    return Boolean.valueOf(zUpdateConversation);
                                }
                            }));
                        }
                        if (zEquals) {
                            conversation2.setLastMessage(message3);
                            ConversationExtUtilKt.LJIIZILJ(conversation2, sendMsgHandler.imSdkContext);
                            ConversationListModel conversationListModel = sendMsgHandler.getConversationListModel();
                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                            builder.withConversation(conversation2);
                            UpdateConversationInfo updateConversationInfo = builder.LIZ;
                            updateConversationInfo.LIZJ = zEquals;
                            updateConversationInfo.LIZIZ = zEquals;
                            builder.withOldReason(2);
                            builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                            builder.from("SendMsgHandler afterProcess");
                            conversationListModel.k1(builder.build());
                            sendMsgHandler.d.LJIILJJIL = SystemClock.uptimeMillis() - jUptimeMillis;
                        }
                    }
                    message3.addLocalExt("s:log_id", requestItem2.LJLLI());
                    sendMsgHandler.d.LJIILLIIL = SystemClock.uptimeMillis();
                    SendMsgMetrics sendMsgMetrics3 = sendMsgHandler.d;
                    sendMsgMetrics3.LJIILL = sendMsgMetrics3.LJIILLIIL - sendMsgHandler.d.LJIIJ;
                    SendMsgMetrics sendMsgMetrics4 = sendMsgHandler.d;
                    sendMsgMetrics4.sdk_cost_time = sendMsgMetrics4.LJIILLIIL - sendMsgHandler.d.LIZ;
                    sendMsgHandler.getIMHandlerCenter().runInMainThread(new Runnable() { // from class: X.14ku
                        @Override // java.lang.Runnable
                        public final void run() {
                            SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                            sendMsgHandler2.getObserverUtils().onSendMessage(IMEnum.StatusCode.OK, message3, sendMsgHandler2.d);
                        }
                    });
                    if (message3.getMsgStatus() != 2 && message3.getMsgStatus() != 5) {
                        sendMsgHandler.k3(requestItem2);
                        z5 = false;
                    } else {
                        sendMsgHandler.n3(message3);
                        z5 = true;
                    }
                } else {
                    z5 = false;
                }
                SendMsgCache sendMsgCache = sendMsgHandler.getSendMsgCache();
                sendMsgCache.getClass();
                if (message3 != null && !TextUtils.isEmpty(message3.getUuid())) {
                    sendMsgCache.a.remove(message3.getUuid());
                }
                if (sendMsgHandler.getIMClient().getOptions().sendIgnoreTicket && z6 && requestItem2.e != null && requestItem2.e.body != null && requestItem2.e.body.send_message_body != null && (sendMessageResponseBody = requestItem2.e.body.send_message_body) != null && (str = sendMessageResponseBody.new_ticket) != null && !TextUtils.isEmpty(str) && (conversation = sendMsgHandler.getConversationListModel().getConversation((conversationId = message2.getConversationId()))) != null && !TextUtils.equals(conversation.getTicket(), str)) {
                    ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14k1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                            sendMsgHandler2.getIMConversationDaoDelegate().updateConversationTicket(conversationId, str);
                            return Boolean.TRUE;
                        }
                    };
                    ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14kz
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            conversation.setTicket(str);
                        }
                    };
                    DbTaskParams dbTaskParams = new DbTaskParams("SendMsgHandler_updateTicket", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
                    dbTaskParams.LJFF = iTaskCallback;
                    sendMsgHandler.executeDB(dbTaskParams);
                }
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, z6);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", message2.getConversationId());
                iMEventMonitorBuilderLJI.LIZJ.put(PushMessageHelper.MESSAGE_TYPE, Integer.valueOf(message2.getMsgType()));
                iMEventMonitorBuilderLJI.LIZJ.put("message_uuid", message2.getUuid());
                iMEventMonitorBuilderLJI.LIZJ.put("queue_wait_time", Long.valueOf(requestItem2.f7851t - requestItem2.s));
                iMEventMonitorBuilderLJI.LIZJ.put("logid", requestItem2.LJLLI());
                iMEventMonitorBuilderLJI.LIZ();
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                map.put("success", String.valueOf(z5));
                map.put("code", String.valueOf(requestItem2.h));
                map.put("status", String.valueOf(requestItem2.getStatus()));
                map.put("check_code", String.valueOf(requestItem2.getCheckCode()));
                map.put("is_ws", String.valueOf(requestItem2.p));
                map.put("queue_wait_time", String.valueOf(requestItem2.f7851t - requestItem2.s));
                arrayList.add(new MetricsInfo(ClientMetricType.COUNTER, "send_msg_result", 1L, map));
                arrayList.add(new MetricsInfo(ClientMetricType.TIMER, "queue_wait_time", requestItem2.f7851t - requestItem2.s, null));
                sendMsgHandler.getReportManager().i3(arrayList);
                MergePigeonHelper.LIZ(sendMsgHandler, new Runnable() { // from class: X.14ks
                    @Override // java.lang.Runnable
                    public final void run() {
                        SendMsgHandler sendMsgHandler2 = sendMsgHandler;
                        boolean z7 = z5;
                        RequestItem requestItem3 = requestItem2;
                        Message message4 = message3;
                        if (message4 == null) {
                            sendMsgHandler2.getClass();
                            return;
                        }
                        TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(sendMsgHandler2.imSdkContext);
                        teaEventMonitorBuilder2.LIZ = "imsdk_send_msg";
                        teaEventMonitorBuilder2.LIZ(Integer.valueOf(z7 ? 1 : 0), "imsdk_result");
                        teaEventMonitorBuilder2.LIZ(Integer.valueOf(z7 ? 1 : 0), "result");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LIZ), "sdk_start_time");
                        sendMsgHandler2.d.getClass();
                        teaEventMonitorBuilder2.LIZ(0L, "bs_save_switch_thread_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LIZIZ), "bs_db_operation_finish_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LIZJ), "bs_save_switch_thread_cost_time_2");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LIZLLL), "bs_save_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJ), "bs_notify_conversation_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJFF), "bs_notify_msg_sending_start_time");
                        teaEventMonitorBuilder2.LIZ(Boolean.valueOf(sendMsgHandler2.d.LJI), "bs_has_fetch_conversation_info");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJII), "bs_fetch_conversation_info_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIIIIZZ), "bs_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIIIZ), "handler_send_request_start_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIIJ), "handler_response_start_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIIJJI), "handler_send_request_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIIL), "afs_switch_thread_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIILIIL), "afs_update_msg_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIILJJIL), "afs_notify_conversation_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIILL), "afs_cost_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIILLIIL), "sdk_end_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.sdk_cost_time), "sdk_cost_time");
                        teaEventMonitorBuilder2.LIZ(Boolean.valueOf(sendMsgHandler2.d.LJIIZILJ), "push_before_response");
                        teaEventMonitorBuilder2.LIZ(Boolean.valueOf(sendMsgHandler2.d.LJIJ), "from_push");
                        teaEventMonitorBuilder2.LIZ(Boolean.valueOf(sendMsgHandler2.d.is_ws), "is_ws");
                        teaEventMonitorBuilder2.LIZ(Boolean.valueOf(sendMsgHandler2.d.LJIJJLI), "is_async_send");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(requestItem3.f7851t - requestItem3.s), "im_queue_wait_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LIZ), "send_start_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.LJIILLIIL), "send_end_time");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(sendMsgHandler2.d.sdk_cost_time), "send_cost_time");
                        teaEventMonitorBuilder2.LIZ(Integer.valueOf(requestItem3.h), "error_code");
                        teaEventMonitorBuilder2.LIZ(message4.getUuid(), "msg_uuid");
                        teaEventMonitorBuilder2.LIZ(Integer.valueOf(message4.getMsgType()), "msg_type");
                        teaEventMonitorBuilder2.LIZ(Long.valueOf(requestItem3.getCheckCode()), "im_check_code");
                        teaEventMonitorBuilder2.LIZ(Integer.valueOf(requestItem3.getStatus()), "im_status_code");
                        teaEventMonitorBuilder2.LIZ(message4.getConversationId(), "conversation_id");
                        teaEventMonitorBuilder2.LIZ(message4.getUuid(), UserBox.TYPE);
                        if (sendMsgHandler2.isPigeon()) {
                            teaEventMonitorBuilder2.LIZ(message4.getExtValue("type"), "msg_type_in_ext");
                        }
                        teaEventMonitorBuilder2.LIZLLL();
                    }
                });
                if (sendMsgHandler.getIMClient().getOptions().debuggable) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("SendMsgMetrics = ");
                    sb6.append(sendMsgHandler.d.LIZ());
                    sendMsgHandler.logd(StringBuilderCache.release(sb6));
                }
            }
        });
    }

    public final Message I3(RequestItem requestItem, Message message, boolean z) {
        int iIntValue;
        int iIntValue2;
        boolean z2;
        this.d.is_ws = requestItem.p;
        long jUptimeMillis = SystemClock.uptimeMillis();
        SendMsgMetrics sendMsgMetrics = this.d;
        sendMsgMetrics.LJIIL = jUptimeMillis - sendMsgMetrics.LJIIJ;
        Message messageT2 = getSendMsgCache().T2(message.getUuid());
        if (messageT2 != null || (messageT2 = getIMMsgDaoDelegate().LLLII(message.getConversationId(), message.getUuid())) != null) {
            message = messageT2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task onRun, seqId:");
        sb.append(requestItem.a);
        sb.append(", msg_uuid:");
        sb.append(message.getUuid());
        sb.append(", push_msg:");
        sb.append(H3());
        logi(StringBuilderCache.release(sb));
        Response response = requestItem.e;
        if (response != null) {
            iIntValue = response.status_code.intValue();
        } else {
            iIntValue = -1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iIntValue);
        sb2.append("");
        message.addLocalExt("s:status_code", StringBuilderCache.release(sb2));
        if (z) {
            SendMessageResponseBody sendMessageResponseBody = requestItem.e.body.send_message_body;
            Integer num = sendMessageResponseBody.status;
            if (num != null) {
                message.addLocalExt("s:send_response_extra_code", String.valueOf(num));
            }
            if (!TextUtils.isEmpty(sendMessageResponseBody.filtered_content)) {
                message.setContent(sendMessageResponseBody.filtered_content);
            }
            String str = sendMessageResponseBody.extra_info;
            if (str != null) {
                message.addLocalExt("s:send_response_extra_msg", str);
            } else {
                message.clearLocalExt("s:send_response_extra_msg");
            }
            Long l = sendMessageResponseBody.check_code;
            if (l != null) {
                message.addLocalExt("s:send_response_check_code", String.valueOf(l));
            } else {
                message.clearLocalExt("s:send_response_check_code");
            }
            String str2 = sendMessageResponseBody.check_message;
            if (str2 != null) {
                message.addLocalExt("s:send_response_check_msg", str2);
            } else {
                message.clearLocalExt("s:send_response_check_msg");
            }
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            if (ImSdkSendMsgZTAuthCacheAB.LIZ(context).LJ()) {
                SendMsgZTAuthCacheManager sendMsgZTAuthCacheManager = (SendMsgZTAuthCacheManager) getInstance(SendMsgZTAuthCacheManager.class);
                String str3 = sendMessageResponseBody.check_message;
                sendMsgZTAuthCacheManager.getClass();
                boolean z3 = false;
                if (str3 != null && str3.length() != 0) {
                    try {
                        JSONObject jSONObject = (JSONObject) GsonUtil.getGson().fromJson(str3, JSONObject.class);
                        String strOptString = jSONObject.optString("im_callback_status_code", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString);
                        if (intOrNull != null) {
                            iIntValue2 = intOrNull.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        if (iIntValue2 != 10702 && iIntValue2 != 10703 && iIntValue2 != 10704) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        int iOptInt = jSONObject.optInt("status_code", 0);
                        if (iOptInt == 10702 || iOptInt == 10703 || iOptInt == 10704) {
                            z3 = true;
                        }
                        if (z2 || z3) {
                            synchronized (sendMsgZTAuthCacheManager) {
                                sendMsgZTAuthCacheManager.logI(ImsdkModuleTag.IMSDK_GENERAL, "SendMsgZTAuthCacheManager refreshIfNeed refreshCache imCallbackStatusCode=" + iIntValue2 + ", statusCode=" + iOptInt, null);
                                sendMsgZTAuthCacheManager.b = sendMsgZTAuthCacheManager.g3();
                            }
                            sendMsgZTAuthCacheManager.i3();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.mo.ca.sen57", "refifnee", "java/lang/Throwable", ProfileManager.VERSION);
                        sendMsgZTAuthCacheManager.loge("refreshIfNeed", th);
                    }
                }
            }
            Map<String, String> map = sendMessageResponseBody.msg_tags;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    message.addLocalExt(entry.getKey(), entry.getValue());
                }
            }
            Boolean bool = sendMessageResponseBody.is_async_send;
            if (bool != null && bool.booleanValue()) {
                this.d.LJIJJLI = true;
                getTaskCheckerManager().l.LJ(message.getUuid());
            }
            Integer num2 = sendMessageResponseBody.status;
            if (num2 != null && (num2.intValue() == SendMessageStatus.SEND_SUCCEED.getValue() || sendMessageResponseBody.status.intValue() == SendMessageStatus.CHECK_MSG_NOT_PASS_BUT_SELF_VISIBLE.getValue())) {
                message.setMsgStatus(2);
                Long l2 = sendMessageResponseBody.server_message_id;
                if (l2 != null && l2.longValue() >= message.getMsgId()) {
                    message.setMsgId(sendMessageResponseBody.server_message_id.longValue());
                }
                message.clearLocalExt("s:err_code");
                message.clearLocalExt("s:err_msg");
            } else {
                message.setMsgStatus(3);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(requestItem.h);
                sb3.append("");
                message.addLocalExt("s:err_code", StringBuilderCache.release(sb3));
                message.addLocalExt("s:err_msg", requestItem.i3());
            }
        } else {
            Message message2 = this.f;
            if (message2 != null) {
                message2.setMsgStatus(2);
                this.d.LJIJ = true;
                logi("use push msg");
                message = message2;
            } else {
                message.setMsgStatus(3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(requestItem.h);
            sb4.append("");
            message.addLocalExt("s:err_code", StringBuilderCache.release(sb4));
            message.addLocalExt("s:err_msg", requestItem.i3());
        }
        message.clearLocalExt("s:wait_for_send");
        getSendMsgCache().h3(message);
        IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(this.imSdkContext);
        iMEventMonitorBuilderLIZIZ.LIZ = "core";
        iMEventMonitorBuilderLIZIZ.LIZIZ = "send_insert";
        iMEventMonitorBuilderLIZIZ.LIZJ.put("duration", Long.valueOf(SystemClock.uptimeMillis() - requestItem.i));
        iMEventMonitorBuilderLIZIZ.LIZJ.put("create_time", Long.valueOf(message.getCreatedAt()));
        iMEventMonitorBuilderLIZIZ.LIZJ.put("conversation_id", message.getConversationId());
        iMEventMonitorBuilderLIZIZ.LIZJ.put(PushMessageHelper.MESSAGE_TYPE, Integer.valueOf(message.getMsgType()));
        iMEventMonitorBuilderLIZIZ.LIZJ.put("message_uuid", message.getUuid());
        iMEventMonitorBuilderLIZIZ.LIZ();
        return message;
    }
}
