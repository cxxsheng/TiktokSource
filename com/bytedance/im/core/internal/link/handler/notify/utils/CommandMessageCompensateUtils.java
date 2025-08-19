package com.bytedance.im.core.internal.link.handler.notify.utils;

import X.C20365614fj;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.link.handler.GetCmdMessageByRangeHandler;
import com.bytedance.im.core.internal.link.handler.GetConversationSettingInfoHandler;
import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LoadMsgByIndexV2RangeResult;
import com.bytedance.im.core.model.MarkCommandMessage;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.UpdateMinIndexMessage;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.ConversationSettingInfo;
import com.bytedance.im.core.proto.Direction;
import com.bytedance.im.core.proto.GetCmdMessageRangeRequestBody;
import com.bytedance.im.core.proto.GetCmdMessageRangeResponseBody;
import com.bytedance.im.core.proto.GetConversationInfoListV2RequestBody;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class CommandMessageCompensateUtils extends MultiInstanceBaseObject {
    public static final /* synthetic */ int d = 0;
    public final ConcurrentHashMap<Long, MessageBody> a;
    public Handler b;
    public int c;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void n3() {
        if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            p3(1);
            return;
        }
        List listG3 = g3(getSPUtils().z3(), getSPUtils().l3(1), getCmdAsyncExecutedVersionRangeManager().g3());
        if (listG3.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listG3.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            MessageBody messageBody = this.a.get(Long.valueOf(jLongValue));
            if (messageBody == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommandMessageCompensateUtils obtain msg from local failed! cmdIndex:");
                sb.append(jLongValue);
                logw(StringBuilderCache.release(sb));
                arrayList.add(Long.valueOf(jLongValue));
            } else {
                h3(messageBody, false);
            }
        }
        if (!ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            getWaitChecker().n3(false);
        } else {
            getWaitChecker().o3();
        }
        this.a.clear();
        execute("CommandMessageCompensateUtils_getMessageBodyFromNet", new CommandMessageCompensateUtils$getMessageBodyFromNet$1(arrayList, this, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandMessageCompensateUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }

    /* loaded from: classes21.dex */
    public final class CompensateHandler extends TransmitHandler {
        public final /* synthetic */ CommandMessageCompensateUtils r;

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            try {
                StackCarrier.replay(msg);
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    this.r.n3();
                }
            } finally {
                StackCarrier.restore();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CompensateHandler(CommandMessageCompensateUtils commandMessageCompensateUtils, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.r = commandMessageCompensateUtils;
        }
    }

    public final void p3(int i) {
        execute("CommandMessageCompensateUtils_getMessageBodyFromNet", new CommandMessageCompensateUtils$getMessageBodyFromNet$1(g3(getCmdMsgChainV2ExecuteVersionRangeManager().q3(i), getCmdMessageChainV2Helper().g3(i), getCmdMsgChainV2ExecuteVersionRangeManager().h3(i)), this, true));
    }

    public final void o3(MessageBody messageBody) {
        if (this.imSdkContext.isPigeon()) {
            return;
        }
        Handler compensateHandler = this.b;
        if (compensateHandler == null) {
            logw("CommandMessageCompensateUtils mWorkerHandler is null!");
            Looper looperI3 = getExecutorFactory().i3();
            if (looperI3 != null) {
                compensateHandler = new CompensateHandler(this, looperI3);
                QmiHandler.setName2(compensateHandler, "CommandMessageCompensateUtils_tryStartCompensate");
                this.b = compensateHandler;
            } else {
                logw("CommandMessageCompensateUtils looper is null!");
                return;
            }
        }
        if (messageBody != null && messageBody.cmd_message_index != null && !IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            this.a.put(messageBody.cmd_message_index, messageBody);
        }
        if (!QmiHandler.hasMessages2(compensateHandler, 1)) {
            compensateHandler.sendEmptyMessageDelayed(1, 5000L);
        } else {
            QmiHandler.removeMessages2(compensateHandler, 1);
            compensateHandler.sendEmptyMessageDelayed(1, 5000L);
        }
    }

    public final void i3(String str, boolean z) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "get_cmd_msg_by_range_result";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "result");
        teaEventMonitorBuilder.LIZ(str, "error_msg");
        teaEventMonitorBuilder.LJ(0.01f);
    }

    public final void h3(final MessageBody messageBody, final boolean z) {
        boolean z2;
        long minIndexV2;
        Map<String, String> map;
        Integer num = messageBody.message_type;
        int value = MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_EXT.getValue();
        if (num != null && num.intValue() == value) {
            l3(messageBody, null, null, z, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateMessageExt$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    this.a.j3(messageBody, false, z, 0);
                    CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommandMessageCompensateUtils compensateMessageExt failed! cmdIndex:");
                    sb.append(messageBody.cmd_message_index);
                    commandMessageCompensateUtils.logw(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                    this.a.j3(messageBody, true, z, 0);
                    CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommandMessageCompensateUtils compensateMessageExt success! cmdIndex:");
                    sb.append(messageBody.cmd_message_index);
                    commandMessageCompensateUtils.logi(StringBuilderCache.release(sb));
                }
            });
            return;
        }
        int value2 = MessageType.MESSAGE_TYPE_CONVERSATION_DESTROY.getValue();
        if (num != null && num.intValue() == value2) {
            executeWrite("compensateDissolveConversation", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateDissolveConversation$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    this.a.j3(messageBody, this.a.getCommandMessageHandler().k3(messageBody), z, 0);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        int value3 = MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY.getValue();
        if (num != null && num.intValue() == value3) {
            l3(messageBody, null, null, z, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateMessageProperty$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    this.a.j3(messageBody, false, z, 0);
                    CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommandMessageCompensateUtils compensateMessageProperty failed! cmdIndex:");
                    sb.append(messageBody.cmd_message_index);
                    commandMessageCompensateUtils.logw(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                    this.a.j3(messageBody, true, z, 0);
                    CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommandMessageCompensateUtils compensateMessageProperty success! cmdIndex:");
                    sb.append(messageBody.cmd_message_index);
                    commandMessageCompensateUtils.logi(StringBuilderCache.release(sb));
                }
            });
            return;
        }
        int value4 = MessageType.MESSAGE_TYPE_BLOCK_COMMAND.getValue();
        if (num == null || num.intValue() != value4) {
            int value5 = MessageType.MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS.getValue();
            if (num == null || num.intValue() != value5) {
                int value6 = MessageType.MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND.getValue();
                if (num == null || num.intValue() != value6) {
                    int value7 = MessageType.MESSAGE_TYPE_MARK_COMMAND.getValue();
                    int i = 0;
                    if (num != null && num.intValue() == value7) {
                        if (getBridge().canSeeTopMsg(messageBody.conversation_id)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CommandMessageCompensateUtils compensateMarkCommand canSeeTop cmdIndex:");
                            sb.append(messageBody.cmd_message_index);
                            logi(StringBuilderCache.release(sb));
                            try {
                                String str = messageBody.content;
                                if (str == null || str.length() == 0) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("CommandMessageCompensateUtils messageBody content invalid: ");
                                    sb2.append(messageBody.content);
                                    logi(StringBuilderCache.release(sb2));
                                    j3(messageBody, false, z, 0);
                                }
                                int i2 = C20365614fj.LIZ[((MarkCommandMessage) GsonUtil.getGson().fromJson(messageBody.content, MarkCommandMessage.class)).getActionType().ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                                        j3(messageBody, true, z, 0);
                                        return;
                                    } else {
                                        j3(messageBody, true, z, 0);
                                        return;
                                    }
                                }
                                final String str2 = messageBody.conversation_id;
                                if (str2 == null) {
                                    str2 = null;
                                }
                                Long l = messageBody.conversation_short_id;
                                if (l == null) {
                                    l = null;
                                }
                                Integer num2 = messageBody.conversation_type;
                                if (num2 == null) {
                                    num2 = null;
                                }
                                if (str2 != null && str2.length() != 0 && l != null && num2 != null) {
                                    getIMHandlerCenter().pullMarkMessage(str2, l.longValue(), num2.intValue(), 0L, 5, false, ActionType.CONV_TOP_MSG, new IRequestListener<MarkMessageListModel>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateMarkCommand$1
                                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                                        public final void onFailure(IMError error) {
                                            Intrinsics.checkNotNullParameter(error, "error");
                                            this.a.j3(messageBody, false, z, 0);
                                            CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("CommandMessageCompensateUtils cid: ");
                                            sb3.append(str2);
                                            sb3.append(", pullMarkMessage fail: ");
                                            sb3.append(error);
                                            commandMessageCompensateUtils.logi(StringBuilderCache.release(sb3));
                                        }

                                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                                        public final void onSuccess(MarkMessageListModel markMessageListModel) {
                                            CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("CommandMessageCompensateUtils cid: ");
                                            sb3.append(str2);
                                            sb3.append(", pullMarkMessage success: ");
                                            sb3.append(markMessageListModel);
                                            commandMessageCompensateUtils.logi(StringBuilderCache.release(sb3));
                                            this.a.j3(messageBody, true, z, 0);
                                        }
                                    });
                                    return;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("params invalid, cid: ");
                                sb3.append(str2);
                                sb3.append(", shortCid: ");
                                sb3.append(l);
                                sb3.append(", conversationType");
                                sb3.append(num2);
                                logi(StringBuilderCache.release(sb3));
                                j3(messageBody, false, z, 0);
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.not2.ut.com111", "com28marcom5", "java/lang/Throwable", ProfileManager.VERSION);
                                j3(messageBody, false, z, 0);
                                loge(th.getMessage());
                                return;
                            }
                        }
                        l3(messageBody, null, null, z, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateMarkCommand$2
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                this.a.j3(messageBody, false, z, 0);
                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("CommandMessageCompensateUtils compensateMarkCommand failed! cmdIndex:");
                                sb4.append(messageBody.cmd_message_index);
                                commandMessageCompensateUtils.logw(StringBuilderCache.release(sb4));
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                                this.a.j3(messageBody, true, z, 0);
                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("CommandMessageCompensateUtils compensateMarkCommand success! cmdIndex:");
                                sb4.append(messageBody.cmd_message_index);
                                commandMessageCompensateUtils.logi(StringBuilderCache.release(sb4));
                            }
                        });
                        return;
                    }
                    int value8 = MessageType.MESSAGE_TYPE_SEND_FAILED_RESP.getValue();
                    if (num != null && num.intValue() == value8) {
                        try {
                            if (!TextUtils.isEmpty(messageBody.content) && (map = messageBody.ext) != null) {
                                final String str3 = map.get("s:fail_ref_client_msg_id");
                                if (TextUtils.isEmpty(str3)) {
                                    loge("CommandMessageCompensateUtils handleSendFailedResp uuid invalid");
                                    j3(messageBody, true, z, 0);
                                    return;
                                } else {
                                    executeRead("compensateSendFailedResp", DbType.MSG, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateSendFailedResp$task$1
                                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                        public final Object LJLJLLL() {
                                            com.bytedance.im.core.model.Message messageLLLII = this.a.getIMMsgDaoDelegate().LLLII(messageBody.conversation_id, str3);
                                            if (messageLLLII == null) {
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("CommandMessageCompensateUtils handleSendFailedResp no local msg, uuid:");
                                                sb4.append(str3);
                                                commandMessageCompensateUtils.loge(StringBuilderCache.release(sb4));
                                                this.a.j3(messageBody, true, z, 0);
                                            } else {
                                                final CommandMessageCompensateUtils commandMessageCompensateUtils2 = this.a;
                                                final MessageBody messageBody2 = messageBody;
                                                final boolean z3 = z;
                                                commandMessageCompensateUtils2.l3(messageBody2, null, messageLLLII, z3, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateSendFailedResp$task$1.1
                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                    public final void onFailure(IMError iMError) {
                                                        commandMessageCompensateUtils2.j3(messageBody2, false, z3, 0);
                                                        CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("CommandMessageCompensateUtils compensateSendFailedResp failed! cmdIndex:");
                                                        sb5.append(messageBody2.cmd_message_index);
                                                        commandMessageCompensateUtils3.logi(StringBuilderCache.release(sb5));
                                                    }

                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                    public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                                                        commandMessageCompensateUtils2.j3(messageBody2, true, z3, 0);
                                                        CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("CommandMessageCompensateUtils compensateSendFailedResp success! cmdIndex:");
                                                        sb5.append(messageBody2.cmd_message_index);
                                                        commandMessageCompensateUtils3.logi(StringBuilderCache.release(sb5));
                                                    }
                                                });
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    return;
                                }
                            }
                            loge("CommandMessageCompensateUtils handleSendFailedResp content or ext invalid");
                            j3(messageBody, false, z, 0);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.com111", "com28senfaires11", "java/lang/Exception", ProfileManager.VERSION);
                            j3(messageBody, false, z, 0);
                            return;
                        }
                    }
                    int value9 = MessageType.MESSAGE_TYPE_UPDATE_MIN_INDEX.getValue();
                    if (num != null && num.intValue() == value9) {
                        try {
                            final UpdateMinIndexMessage updateMinIndexMessage = (UpdateMinIndexMessage) GsonUtil.getGson().fromJson(messageBody.content, UpdateMinIndexMessage.class);
                            if (!updateMinIndexMessage.LIZLLL()) {
                                loge("the update minIndex cmd msg is in valid");
                            }
                            final String strLIZ = updateMinIndexMessage.LIZ();
                            if (strLIZ != null && strLIZ.length() != 0) {
                                executeRead("compensateUpdateMinIndex.getConversation", DbType.CONV, DbExePriority.NORMAL, new CommandMessageCompensateUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new Function0<Unit>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateUpdateMinIndex$task$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        Conversation conversation = this.this$0.getIMConversationDaoDelegate().getConversation(strLIZ);
                                        if (conversation == null) {
                                            this.this$0.j3(messageBody, true, z, 0);
                                        } else {
                                            final CommandMessageCompensateUtils commandMessageCompensateUtils = this.this$0;
                                            IMSdkContext iMSdkContext = commandMessageCompensateUtils.imSdkContext;
                                            final MessageBody messageBody2 = messageBody;
                                            final boolean z3 = z;
                                            final UpdateMinIndexMessage updateMinIndexMessage2 = updateMinIndexMessage;
                                            GetConversationSettingInfoHandler getConversationSettingInfoHandler = new GetConversationSettingInfoHandler(iMSdkContext, new IRequestListener<ConversationSettingInfo>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateUpdateMinIndex$task$1.1
                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onFailure(IMError iMError) {
                                                    boolean z4;
                                                    if (iMError != null && iMError.getCode() == 10086) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    commandMessageCompensateUtils.j3(messageBody2, z4, z3, 0);
                                                }

                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onSuccess(ConversationSettingInfo conversationSettingInfo) {
                                                    ConversationSettingInfo conversationSettingInfo2 = conversationSettingInfo;
                                                    if (conversationSettingInfo2 == null) {
                                                        commandMessageCompensateUtils.j3(messageBody2, false, z3, 0);
                                                        return;
                                                    }
                                                    long jLIZJ = updateMinIndexMessage2.LIZJ();
                                                    Long l2 = conversationSettingInfo2.min_index;
                                                    if (l2 != null && l2.longValue() == jLIZJ) {
                                                        ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(commandMessageCompensateUtils, messageBody2, 39);
                                                        final CommandMessageCompensateUtils commandMessageCompensateUtils2 = commandMessageCompensateUtils;
                                                        final MessageBody messageBody3 = messageBody2;
                                                        final boolean z4 = z3;
                                                        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateUpdateMinIndex$task$1$1$onSuccess$callback$1
                                                            @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                                            public final void LLIIJI(Object obj) {
                                                                Boolean bool = (Boolean) obj;
                                                                CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                                                                MessageBody messageBody4 = messageBody3;
                                                                Intrinsics.checkNotNull(bool);
                                                                commandMessageCompensateUtils3.j3(messageBody4, bool.booleanValue(), z4, 0);
                                                            }
                                                        };
                                                        CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils;
                                                        DbTaskParams dbTaskParams = new DbTaskParams("compensateUpdateMinIndex", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new CommandMessageCompensateUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS566S0200000_41));
                                                        dbTaskParams.LJFF = iTaskCallback;
                                                        commandMessageCompensateUtils3.executeDB(dbTaskParams);
                                                        return;
                                                    }
                                                    commandMessageCompensateUtils.j3(messageBody2, true, z3, 0);
                                                }
                                            });
                                            int iLIZIZ = updateMinIndexMessage.LIZIZ();
                                            String convId = strLIZ;
                                            long conversationShortId = conversation.getConversationShortId();
                                            int conversationType = conversation.getConversationType();
                                            Intrinsics.checkNotNullParameter(convId, "convId");
                                            ArrayList arrayList = new ArrayList();
                                            GetConversationInfoV2RequestBody.Builder builder = new GetConversationInfoV2RequestBody.Builder();
                                            builder.conversation_id(convId);
                                            builder.conversation_short_id(Long.valueOf(conversationShortId));
                                            builder.conversation_type(Integer.valueOf(conversationType));
                                            builder.member_param(getConversationSettingInfoHandler.getGroupMemberHelper().k3(conversationType, convId, "GetConversationSettingInfoHandler"));
                                            arrayList.add(builder.build());
                                            RequestBody.Builder builder2 = new RequestBody.Builder();
                                            builder2.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody(arrayList));
                                            getConversationSettingInfoHandler.B3(iLIZIZ, builder2.build(), new Object[0]);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }));
                                return;
                            } else {
                                j3(messageBody, false, z, 0);
                                logw("CommandMessageCompensateUtils server return invalid");
                                return;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.not2.ut.com111", "com28uminind", "java/lang/Exception", ProfileManager.VERSION);
                            j3(messageBody, false, z, 0);
                            return;
                        }
                    }
                    int value10 = MessageType.MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE.getValue();
                    if (num != null && num.intValue() == value10) {
                        try {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("CommandMessageCompensateUtils_命令消息处理_start=");
                            sb4.append(ImsdkModuleTag.Recover_Msg.getTag());
                            sb4.append("_msg=");
                            sb4.append(messageBody);
                            logi(StringBuilderCache.release(sb4));
                            JSONObject jSONObject = new JSONObject(messageBody.content);
                            ArrayList arrayList = new ArrayList();
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("message_ids");
                            long j = -1;
                            if (jSONArrayOptJSONArray != null) {
                                int length = jSONArrayOptJSONArray.length();
                                while (i < length) {
                                    long jOptLong = jSONArrayOptJSONArray.optLong(i, j);
                                    if (jOptLong != j) {
                                        arrayList.add(Long.valueOf(jOptLong));
                                    }
                                    i++;
                                    j = -1;
                                }
                            }
                            String strOptString = jSONObject.optString("conversation_id");
                            long jOptLong2 = jSONObject.optLong("conversation_short_id", -1L);
                            int iOptInt = jSONObject.optInt("conversation_type", -1);
                            try {
                                if (jOptLong2 != -1 && iOptInt != -1 && strOptString != null) {
                                    if (strOptString.length() != 0) {
                                        long jOptLong3 = jSONObject.optLong("min_index", -1L);
                                        if (jOptLong3 != -1) {
                                            getSPUtils().K4(jOptLong3, strOptString);
                                        }
                                        Conversation conversation = getConversationListModel().getConversation(strOptString);
                                        if (conversation != null && jOptLong3 != -1) {
                                            conversation.setMinIndexWithOutCheck(jOptLong3, "compensateRestoreDeletedConv");
                                        }
                                        if (conversation != null && conversation.isRestoring) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("CommandMessageCompensateUtils_命令消息处理_");
                                            sb5.append(ImsdkModuleTag.Recover_Msg.getTag());
                                            sb5.append("_cid=");
                                            sb5.append(strOptString);
                                            sb5.append("_已有恢复逻辑正在执行中");
                                            logi(StringBuilderCache.release(sb5));
                                            j3(messageBody, true, z, 0);
                                            return;
                                        }
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("CommandMessageCompensateUtils_命令消息处理_");
                                        sb6.append(ImsdkModuleTag.Recover_Msg.getTag());
                                        sb6.append("_cid=");
                                        sb6.append(strOptString);
                                        sb6.append("_hasConvInLocal=");
                                        if (conversation != null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        sb6.append(z2);
                                        sb6.append("_恢复ing");
                                        logi(StringBuilderCache.release(sb6));
                                        RestoreDeletedConvListHandler restoreDeletedConvListHandler = new RestoreDeletedConvListHandler(this.imSdkContext, null);
                                        if (conversation == null) {
                                            minIndexV2 = 0;
                                        } else {
                                            minIndexV2 = conversation.getMinIndexV2();
                                        }
                                        restoreDeletedConvListHandler.J3(strOptString, jOptLong2, iOptInt, minIndexV2, true, arrayList, new Function1<Boolean, Unit>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateRestoreDeletedConv$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                this.this$0.j3(messageBody, bool.booleanValue(), z, 0);
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        return;
                                    }
                                }
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("CommandMessageCompensateUtils_命令消息处理_start=");
                                sb7.append(ImsdkModuleTag.Recover_Msg.getTag());
                                sb7.append("_err=参数错误");
                                logi(StringBuilderCache.release(sb7));
                                j3(messageBody, false, z, 0);
                                return;
                            } catch (Exception e3) {
                                e = e3;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.com111", "compensateRestoreDeletedConv", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("CommandMessageCompensateUtils_命令消息处理_start=");
                                sb8.append(ImsdkModuleTag.Recover_Msg.getTag());
                                sb8.append("_err=");
                                sb8.append(e);
                                logi(StringBuilderCache.release(sb8));
                                j3(messageBody, false, z, 0);
                                return;
                            }
                        } catch (Exception e4) {
                            e = e4;
                        }
                    } else {
                        int value11 = MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue();
                        if (num != null && num.intValue() == value11) {
                            if (messageBody.ext != null) {
                                final String conversation_id = messageBody.conversation_id;
                                Intrinsics.checkNotNullExpressionValue(conversation_id, "conversation_id");
                                final String safeString = getCommonUtil().getSafeString(messageBody.ext.get("s:target_client_message_id"));
                                executeRead("compensateRecallMsgCommand", DbType.MSG, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateRecallMsgCommand$1
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        com.bytedance.im.core.model.Message messageLLLII = this.a.getIMMsgDaoDelegate().LLLII(conversation_id, safeString);
                                        if (messageLLLII == null) {
                                            this.a.j3(messageBody, true, z, 0);
                                        } else {
                                            final CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                            final MessageBody messageBody2 = messageBody;
                                            final boolean z3 = z;
                                            commandMessageCompensateUtils.l3(messageBody2, null, messageLLLII, z3, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateRecallMsgCommand$1.1
                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onFailure(IMError iMError) {
                                                    commandMessageCompensateUtils.j3(messageBody2, false, z3, 0);
                                                    CommandMessageCompensateUtils commandMessageCompensateUtils2 = commandMessageCompensateUtils;
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append("CommandMessageCompensateUtils compensateRecallMsgCommand failed! cmdIndex:");
                                                    sb9.append(messageBody2.cmd_message_index);
                                                    commandMessageCompensateUtils2.logw(StringBuilderCache.release(sb9));
                                                }

                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                                                    commandMessageCompensateUtils.j3(messageBody2, true, z3, 0);
                                                    CommandMessageCompensateUtils commandMessageCompensateUtils2 = commandMessageCompensateUtils;
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append("CommandMessageCompensateUtils compensateRecallMsgCommand success! cmdIndex:");
                                                    sb9.append(messageBody2.cmd_message_index);
                                                    commandMessageCompensateUtils2.logi(StringBuilderCache.release(sb9));
                                                }
                                            });
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                            j3(messageBody, false, z, 0);
                            return;
                        }
                        int value12 = MessageType.MESSAGE_TYPE_COMMAND.getValue();
                        if (num != null && num.intValue() == value12) {
                            String str4 = messageBody.content;
                            if (str4 != null && str4.length() != 0) {
                                final CommandMessage commandMessage = (CommandMessage) GsonProtectorUtils.fromJson(GsonUtil.getGson(), messageBody.content, CommandMessage.class);
                                switch (commandMessage.LIZ) {
                                    case 1:
                                        j3(messageBody, true, z, 0);
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("CommandMessageCompensateUtils default success! cmdIndex:");
                                        sb9.append(messageBody.cmd_message_index);
                                        logi(StringBuilderCache.release(sb9));
                                        break;
                                    case 2:
                                        Intrinsics.checkNotNull(commandMessage);
                                        l3(messageBody, commandMessage, null, z, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateDeleteMessage$1
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError iMError) {
                                                this.a.j3(messageBody, false, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("CommandMessageCompensateUtils compensateDeleteMessage onFailure! cmdIndex:");
                                                sb10.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils.logw(StringBuilderCache.release(sb10));
                                            }

                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                                                this.a.j3(messageBody, true, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("CommandMessageCompensateUtils compensateDeleteMessage success! cmdIndex:");
                                                sb10.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils.logi(StringBuilderCache.release(sb10));
                                            }
                                        });
                                        break;
                                    case 3:
                                        Intrinsics.checkNotNull(commandMessage);
                                        executeWrite("compensateDeleteConversation", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateDeleteConversation$1
                                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                            public final Object LJLJLLL() {
                                                this.a.j3(messageBody, this.a.getCommandMessageHandler().h3(commandMessage), z, 0);
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        break;
                                    case 4:
                                    case 6:
                                    case 7:
                                    case 15:
                                        k3(commandMessage.LIZIZ, messageBody, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$handleCommandMsgCompensate$1
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onSuccess(Conversation conversation2) {
                                                this.a.j3(messageBody, true, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("CommandMessageCompensateUtils compensate ");
                                                sb10.append(commandMessage.LIZ);
                                                sb10.append(" success");
                                                commandMessageCompensateUtils.logi(StringBuilderCache.release(sb10));
                                            }

                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError iMError) {
                                                boolean z3;
                                                if (iMError != null && iMError.getCode() == -1018) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (z3 || (iMError != null && iMError.getCode() == -1017)) {
                                                    this.a.j3(messageBody, true, z, 0);
                                                    CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                    StringBuilder sb10 = StringBuilderCache.get();
                                                    sb10.append("CommandMessageCompensateUtils compensate ");
                                                    sb10.append(commandMessage.LIZ);
                                                    sb10.append(" success!");
                                                    commandMessageCompensateUtils.logi(StringBuilderCache.release(sb10));
                                                    return;
                                                }
                                                this.a.j3(messageBody, false, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils2 = this.a;
                                                StringBuilder sb11 = StringBuilderCache.get();
                                                sb11.append("CommandMessageCompensateUtils compensate ");
                                                sb11.append(commandMessage.LIZ);
                                                sb11.append(" failed! cmdIndex:");
                                                sb11.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils2.logw(StringBuilderCache.release(sb11));
                                            }
                                        });
                                        break;
                                    case 5:
                                    case 10:
                                    case 11:
                                    case 12:
                                    default:
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("CommandMessageCompensateUtils msg type not support compensate! msgType:");
                                        sb10.append(messageBody.message_type);
                                        sb10.append(" - ");
                                        sb10.append(commandMessage.LIZ);
                                        logi(StringBuilderCache.release(sb10));
                                        j3(messageBody, false, z, 1);
                                        break;
                                    case 8:
                                    case 9:
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append("out of use ");
                                        sb11.append(commandMessage.LIZ);
                                        sb11.append(" default success");
                                        logi(StringBuilderCache.release(sb11));
                                        j3(messageBody, true, z, 0);
                                        break;
                                    case 13:
                                        Intrinsics.checkNotNull(commandMessage);
                                        k3(commandMessage.LIZIZ, messageBody, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateMarkConversationLoadMore$1
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onSuccess(Conversation conversation2) {
                                                this.a.j3(messageBody, true, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb12 = StringBuilderCache.get();
                                                sb12.append("CommandMessageCompensateUtils compensateMarkConversationLoadMore success! cmdIndex:");
                                                sb12.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils.logi(StringBuilderCache.release(sb12));
                                            }

                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError iMError) {
                                                if (iMError != null && (iMError.getCode() == -1018 || iMError.getCode() == -1017)) {
                                                    this.a.j3(messageBody, true, z, 0);
                                                    this.a.logi("CommandMessageCompensateUtils compensateMarkConversationLoadMore success!");
                                                    return;
                                                }
                                                this.a.j3(messageBody, false, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb12 = StringBuilderCache.get();
                                                sb12.append("CommandMessageCompensateUtils compensateMarkConversationLoadMore failed! cmdIndex:");
                                                sb12.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils.logw(StringBuilderCache.release(sb12));
                                            }
                                        });
                                        break;
                                    case 14:
                                        Intrinsics.checkNotNull(commandMessage);
                                        k3(commandMessage.LIZIZ, messageBody, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensateMarkConversationOptimize$1
                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onSuccess(Conversation conversation2) {
                                                this.a.j3(messageBody, true, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb12 = StringBuilderCache.get();
                                                sb12.append("CommandMessageCompensateUtils compensateMarkConversationOptimize success! cmdIndex:");
                                                sb12.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils.logi(StringBuilderCache.release(sb12));
                                            }

                                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                                            public final void onFailure(IMError iMError) {
                                                if (iMError != null && (iMError.getCode() == -1018 || iMError.getCode() == -1017)) {
                                                    this.a.j3(messageBody, true, z, 0);
                                                    this.a.logi("CommandMessageCompensateUtils compensateMarkConversationLoadMore success!");
                                                    return;
                                                }
                                                this.a.j3(messageBody, false, z, 0);
                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                StringBuilder sb12 = StringBuilderCache.get();
                                                sb12.append("CommandMessageCompensateUtils compensateMarkConversationLoadMore failed! cmdIndex:");
                                                sb12.append(messageBody.cmd_message_index);
                                                commandMessageCompensateUtils.logw(StringBuilderCache.release(sb12));
                                            }
                                        });
                                        break;
                                }
                                return;
                            }
                            logw("CommandMessageCompensateUtils msg content is null or empty, ignore compensate");
                            return;
                        }
                        int value13 = MessageType.MESSAGE_TYPE_NOT_USED.getValue();
                        if (num == null || num.intValue() != value13) {
                            int value14 = MessageType.MESSAGE_TYPE_NOTIFY_COMMAND.getValue();
                            if (num == null || num.intValue() != value14) {
                                int value15 = MessageType.MESSAGE_TYPE_BATCH_UNMARK_COMMAND.getValue();
                                if (num == null || num.intValue() != value15) {
                                    int value16 = MessageType.MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND.getValue();
                                    if (num == null || num.intValue() != value16) {
                                        int value17 = MessageType.MESSAGE_TYPE_NOTIFY_VOIP_COMMAND.getValue();
                                        if (num == null || num.intValue() != value17) {
                                            int value18 = MessageType.MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND.getValue();
                                            if (num == null || num.intValue() != value18) {
                                                int value19 = MessageType.MESSAGE_TYPE_IM_SYNC_COMMAND.getValue();
                                                if (num == null || num.intValue() != value19) {
                                                    int value20 = MessageType.MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND.getValue();
                                                    if (num == null || num.intValue() != value20) {
                                                        int value21 = MessageType.MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND.getValue();
                                                        if (num == null || num.intValue() != value21) {
                                                            int value22 = MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA.getValue();
                                                            if (num == null || num.intValue() != value22) {
                                                                int value23 = MessageType.MESSAGE_TYPE_MODE_CHANGE.getValue();
                                                                if (num != null && num.intValue() == value23) {
                                                                    executeRead("compensatePullConversation", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensatePullConversation$task$1
                                                                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                                                        public final Object LJLJLLL() {
                                                                            IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a.getIMConversationDaoReadDelegate();
                                                                            MessageBody messageBody2 = messageBody;
                                                                            String str5 = messageBody2.conversation_id;
                                                                            Integer conversation_type = messageBody2.conversation_type;
                                                                            Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
                                                                            conversation_type.intValue();
                                                                            StringBuilder sb12 = StringBuilderCache.get();
                                                                            sb12.append("CommandCompensate_");
                                                                            sb12.append(messageBody.message_type);
                                                                            StringBuilderCache.release(sb12);
                                                                            Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str5);
                                                                            if (conversationK3 != null && conversationK3.getCoreInfo() != null) {
                                                                                CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                                                                                int inboxType = conversationK3.getInboxType();
                                                                                final MessageBody messageBody3 = messageBody;
                                                                                final CommandMessageCompensateUtils commandMessageCompensateUtils2 = this.a;
                                                                                final boolean z3 = z;
                                                                                commandMessageCompensateUtils.k3(inboxType, messageBody3, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensatePullConversation$task$1.1
                                                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                                                    public final void onSuccess(Conversation conversation2) {
                                                                                        commandMessageCompensateUtils2.j3(messageBody3, true, z3, 0);
                                                                                        CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                                                                                        StringBuilder sb13 = StringBuilderCache.get();
                                                                                        sb13.append("CommandMessageCompensateUtils compensate ");
                                                                                        sb13.append(messageBody3.message_type);
                                                                                        sb13.append(" success! cmdIndex:");
                                                                                        sb13.append(messageBody3.cmd_message_index);
                                                                                        commandMessageCompensateUtils3.logi(StringBuilderCache.release(sb13));
                                                                                    }

                                                                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                                                    public final void onFailure(IMError iMError) {
                                                                                        boolean z4;
                                                                                        if (iMError != null && iMError.getCode() == -1018) {
                                                                                            z4 = true;
                                                                                        } else {
                                                                                            z4 = false;
                                                                                        }
                                                                                        if (z4 || (iMError != null && iMError.getCode() == -1017)) {
                                                                                            commandMessageCompensateUtils2.j3(messageBody3, true, z3, 0);
                                                                                            CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                                                                                            StringBuilder sb13 = StringBuilderCache.get();
                                                                                            sb13.append("CommandMessageCompensateUtils compensate ");
                                                                                            sb13.append(messageBody3.message_type);
                                                                                            sb13.append(" success!");
                                                                                            commandMessageCompensateUtils3.logi(StringBuilderCache.release(sb13));
                                                                                            return;
                                                                                        }
                                                                                        commandMessageCompensateUtils2.j3(messageBody3, false, z3, 0);
                                                                                        CommandMessageCompensateUtils commandMessageCompensateUtils4 = commandMessageCompensateUtils2;
                                                                                        StringBuilder sb14 = StringBuilderCache.get();
                                                                                        sb14.append("CommandMessageCompensateUtils compensate ");
                                                                                        sb14.append(messageBody3.message_type);
                                                                                        sb14.append(" failed! cmdIndex:");
                                                                                        sb14.append(messageBody3.cmd_message_index);
                                                                                        commandMessageCompensateUtils4.logw(StringBuilderCache.release(sb14));
                                                                                    }
                                                                                });
                                                                            } else {
                                                                                this.a.j3(messageBody, true, z, 0);
                                                                            }
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    });
                                                                    return;
                                                                }
                                                                StringBuilder sb12 = StringBuilderCache.get();
                                                                sb12.append("CommandMessageCompensateUtils msg type not support compensate! msgType:");
                                                                sb12.append(messageBody.message_type);
                                                                logi(StringBuilderCache.release(sb12));
                                                                j3(messageBody, false, z, 1);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("CommandMessageCompensateUtils out of use ");
                        sb13.append(messageBody.message_type);
                        sb13.append(", default success");
                        logi(StringBuilderCache.release(sb13));
                        j3(messageBody, true, z, 0);
                        return;
                    }
                }
            }
        }
        executeRead("compensatePullConversation", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensatePullConversation$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a.getIMConversationDaoReadDelegate();
                MessageBody messageBody2 = messageBody;
                String str5 = messageBody2.conversation_id;
                Integer conversation_type = messageBody2.conversation_type;
                Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
                conversation_type.intValue();
                StringBuilder sb122 = StringBuilderCache.get();
                sb122.append("CommandCompensate_");
                sb122.append(messageBody.message_type);
                StringBuilderCache.release(sb122);
                Conversation conversationK3 = iMConversationDaoReadDelegate.k3(str5);
                if (conversationK3 != null && conversationK3.getCoreInfo() != null) {
                    CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                    int inboxType = conversationK3.getInboxType();
                    final MessageBody messageBody3 = messageBody;
                    final CommandMessageCompensateUtils commandMessageCompensateUtils2 = this.a;
                    final boolean z3 = z;
                    commandMessageCompensateUtils.k3(inboxType, messageBody3, new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$compensatePullConversation$task$1.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation2) {
                            commandMessageCompensateUtils2.j3(messageBody3, true, z3, 0);
                            CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                            StringBuilder sb132 = StringBuilderCache.get();
                            sb132.append("CommandMessageCompensateUtils compensate ");
                            sb132.append(messageBody3.message_type);
                            sb132.append(" success! cmdIndex:");
                            sb132.append(messageBody3.cmd_message_index);
                            commandMessageCompensateUtils3.logi(StringBuilderCache.release(sb132));
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            boolean z4;
                            if (iMError != null && iMError.getCode() == -1018) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 || (iMError != null && iMError.getCode() == -1017)) {
                                commandMessageCompensateUtils2.j3(messageBody3, true, z3, 0);
                                CommandMessageCompensateUtils commandMessageCompensateUtils3 = commandMessageCompensateUtils2;
                                StringBuilder sb132 = StringBuilderCache.get();
                                sb132.append("CommandMessageCompensateUtils compensate ");
                                sb132.append(messageBody3.message_type);
                                sb132.append(" success!");
                                commandMessageCompensateUtils3.logi(StringBuilderCache.release(sb132));
                                return;
                            }
                            commandMessageCompensateUtils2.j3(messageBody3, false, z3, 0);
                            CommandMessageCompensateUtils commandMessageCompensateUtils4 = commandMessageCompensateUtils2;
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("CommandMessageCompensateUtils compensate ");
                            sb14.append(messageBody3.message_type);
                            sb14.append(" failed! cmdIndex:");
                            sb14.append(messageBody3.cmd_message_index);
                            commandMessageCompensateUtils4.logw(StringBuilderCache.release(sb14));
                        }
                    });
                } else {
                    this.a.j3(messageBody, true, z, 0);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void k3(int i, MessageBody messageBody, IRequestListener<Conversation> iRequestListener) {
        if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
            getDelayTaskWrapperManager().a.k3(i, 500L, iRequestListener, messageBody);
        } else {
            getWaitChecker().j3(i, messageBody, iRequestListener);
        }
    }

    public final List g3(long j, long j2, List rangeList) {
        Intrinsics.checkNotNullParameter(rangeList, "rangeList");
        ArrayList arrayList = new ArrayList();
        Iterator it = rangeList.iterator();
        while (it.hasNext()) {
            Range range = (Range) it.next();
            if (range.end + 1 >= j || range.start >= j) {
                arrayList.add(range);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandMessageCompensateUtils compensate lastVersion:");
        sb.append(j);
        sb.append(", rangeList:");
        sb.append(((ArrayList) rangeList).size());
        sb.append(" needCheckRangeList size ");
        sb.append(arrayList.size());
        sb.append(" detail ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(rangeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        logi(StringBuilderCache.release(sb));
        if (arrayList.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size() - 1;
        int i = 0;
        while (i < size) {
            Range range2 = (Range) arrayList.get(i);
            i++;
            Range range3 = new Range(range2.end + 1, ((Range) arrayList.get(i)).start - 1);
            if (range3.isValid()) {
                arrayList2.add(range3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Range range4 = (Range) it2.next();
            long j3 = range4.start;
            long j4 = range4.end;
            if (j3 <= j4) {
                while (true) {
                    arrayList3.add(Long.valueOf(j3));
                    if (j3 != j4) {
                        j3++;
                    }
                }
            }
        }
        long j5 = ((Range) CollectionsKt___CollectionsKt.last((List) arrayList)).end;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CommandMessageCompensateUtils local cmd index:");
        sb2.append(j2);
        sb2.append(", rangeMaxIndex:");
        sb2.append(j5);
        logi(StringBuilderCache.release(sb2));
        if (j2 - 1 > j5) {
            while (true) {
                j5++;
                if (j5 >= j2) {
                    break;
                }
                arrayList3.add(Long.valueOf(j5));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CommandMessageCompensateUtils leak cmd index ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
        logi(StringBuilderCache.release(sb3));
        return arrayList3;
    }

    public final void j3(final MessageBody messageBody, final boolean z, final boolean z2, final int i) {
        execute("CommandMessageCompensateUtils_onCompensateResult", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$onCompensateResult$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                Long l;
                Long l2;
                Integer num = null;
                if (z2) {
                    CmdMsgIntegrityManager cmdMsgIntegrityManager = this.getCmdMsgIntegrityManager();
                    MessageBody messageBody2 = messageBody;
                    CmdResult cmdResult = new CmdResult(z, false, "");
                    cmdMsgIntegrityManager.getClass();
                    if (messageBody2 != null && (l2 = messageBody2.cmd_message_chain_v2_index) != null && l2.longValue() >= 1 && cmdResult.LIZ) {
                        cmdMsgIntegrityManager.j3(1, l2.longValue());
                    }
                } else {
                    CmdMsgIntegrityManager cmdMsgIntegrityManager2 = this.getCmdMsgIntegrityManager();
                    MessageBody messageBody3 = messageBody;
                    boolean z3 = z;
                    cmdMsgIntegrityManager2.getClass();
                    if (messageBody3 != null && (l = messageBody3.cmd_message_index) != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue >= 1 && z3) {
                            cmdMsgIntegrityManager2.m3(jLongValue);
                            cmdMsgIntegrityManager2.i3(jLongValue);
                        }
                    }
                }
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "leak_cmd_msg_compensate_result";
                if (i == 1) {
                    teaEventMonitorBuilder.LIZ(1, "not_support_cmd");
                }
                MessageBody messageBody4 = messageBody;
                if (messageBody4 != null) {
                    num = messageBody4.message_type;
                }
                teaEventMonitorBuilder.LIZ(num, PushMessageHelper.MESSAGE_TYPE);
                teaEventMonitorBuilder.LIZ(Integer.valueOf(z2 ? 1 : 0), "cmd_msg_is_from_chain_v2");
                MessageBody messageBody5 = messageBody;
                if (messageBody5 != null) {
                    Integer num2 = messageBody5.message_type;
                    int value = MessageType.MESSAGE_TYPE_COMMAND.getValue();
                    if (num2 != null && num2.intValue() == value) {
                        try {
                            teaEventMonitorBuilder.LIZ(Integer.valueOf(((CommandMessage) GsonUtil.getGson().fromJson(messageBody.content, CommandMessage.class)).LIZ), "message_sub_type");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.lin.ha.not2.ut.CommandMessageCompensateUtils$onCompensateResult$1", "oru", "java/lang/Exception", ProfileManager.VERSION);
                            CommandMessageCompensateUtils commandMessageCompensateUtils = this;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CommandMessageCompensateUtils parse error ");
                            sb.append(e);
                            commandMessageCompensateUtils.loge(StringBuilderCache.release(sb));
                        }
                    }
                }
                if (z) {
                    teaEventMonitorBuilder.LIZ(1, "result");
                    teaEventMonitorBuilder.LJ(0.01f);
                } else {
                    teaEventMonitorBuilder.LIZ(0, "result");
                    teaEventMonitorBuilder.LJFF();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void m3(long j, long j2, final Set<Long> set, final boolean z) {
        GetCmdMessageByRangeHandler getCmdMessageByRangeHandler = new GetCmdMessageByRangeHandler(this.imSdkContext, new IRequestListener<GetCmdMessageRangeResponseBody>() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$requestRange$1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                this.a.logw("CommandMessageCompensateUtils pullCmdMessageFromServer failed!");
                this.a.i3(String.valueOf(iMError), false);
                this.a.j3(null, false, z, 0);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody) {
                final GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody2 = getCmdMessageRangeResponseBody;
                final CommandMessageCompensateUtils commandMessageCompensateUtils = this.a;
                final boolean z2 = z;
                final Set<Long> set2 = set;
                commandMessageCompensateUtils.execute("CommandMessageCompensateUtils_pullCmdMessageFromServer", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$requestRange$1$onSuccess$1
                    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LJLJLLL() {
                        /*
                            r8 = this;
                            com.bytedance.im.core.proto.GetCmdMessageRangeResponseBody r0 = r1
                            r4 = 0
                            r5 = 0
                            java.lang.String r3 = "CommandMessageCompensateUtils pullCmdMessageFromServer failed!"
                            if (r0 != 0) goto L17
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r0 = r2
                            r0.logw(r3)
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r1 = r2
                            boolean r0 = r3
                            r1.j3(r4, r5, r0, r5)
                        L14:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L17:
                            java.util.List<com.bytedance.im.core.proto.MessageBody> r1 = r0.messages
                            r2 = 1
                            if (r1 == 0) goto L86
                            boolean r0 = r1.isEmpty()
                            if (r0 != 0) goto L86
                            java.util.Iterator r7 = r1.iterator()
                        L26:
                            boolean r0 = r7.hasNext()
                            if (r0 == 0) goto L61
                            java.lang.Object r6 = r7.next()
                            com.bytedance.im.core.proto.MessageBody r6 = (com.bytedance.im.core.proto.MessageBody) r6
                            boolean r0 = r3
                            if (r0 == 0) goto L55
                            java.lang.Long r0 = r6.cmd_message_chain_v2_index
                            if (r0 == 0) goto L5e
                            long r3 = r0.longValue()
                        L3e:
                            java.util.Set<java.lang.Long> r1 = r4
                            java.lang.Long r0 = java.lang.Long.valueOf(r3)
                            boolean r0 = r1.contains(r0)
                            if (r0 == 0) goto L26
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r1 = r2
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                            boolean r0 = r3
                            r1.h3(r6, r0)
                            goto L26
                        L55:
                            java.lang.Long r0 = r6.cmd_message_index
                            if (r0 == 0) goto L5e
                            long r3 = r0.longValue()
                            goto L3e
                        L5e:
                            r3 = -1
                            goto L3e
                        L61:
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r0 = r2
                            com.bytedance.im.core.mi.IMSdkContext r0 = r0.imSdkContext
                            boolean r0 = com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB.LIZ(r0)
                            if (r0 != 0) goto L7c
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r0 = r2
                            com.bytedance.im.core.internal.link.mi.WaitChecker r0 = r0.getWaitChecker()
                            r0.n3(r5)
                        L74:
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r1 = r2
                            java.lang.String r0 = ""
                            r1.i3(r0, r2)
                            goto L14
                        L7c:
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r0 = r2
                            com.bytedance.im.core.internal.link.mi.WaitChecker r0 = r0.getWaitChecker()
                            r0.o3()
                            goto L74
                        L86:
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r0 = r2
                            r0.logw(r3)
                            com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils r1 = r2
                            boolean r0 = r3
                            r1.j3(r4, r5, r0, r5)
                            goto L14
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$requestRange$1$onSuccess$1.LJLJLLL():java.lang.Object");
                    }
                });
            }
        });
        GetCmdMessageRangeRequestBody.Builder builder = new GetCmdMessageRangeRequestBody.Builder();
        builder.size(Long.valueOf(j2));
        builder.direction(Direction.ASC);
        if (z) {
            builder.cmd_message_chain_v2_index(Long.valueOf(j));
        } else {
            builder.cmd_index_v2(Long.valueOf(j));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_cmd_message_range_body(builder.build());
        getCmdMessageByRangeHandler.C3(builder2.build(), new Object[0]);
    }

    public final void l3(final MessageBody messageBody, final CommandMessage commandMessage, final com.bytedance.im.core.model.Message message, final boolean z, final IRequestListener<LoadMsgByIndexV2RangeResult> iRequestListener) {
        executeRead("getLocalMsgFromMessageBody", DbType.MSG, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$pullMsgFromNetById$task$1
            /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00e0 A[PHI: r7
              0x00e0: PHI (r7v1 java.lang.String) = 
              (r7v0 java.lang.String)
              (r7v2 java.lang.String)
              (r7v2 java.lang.String)
              (r7v2 java.lang.String)
              (r7v2 java.lang.String)
             binds: [B:31:0x00dc, B:10:0x0032, B:12:0x003e, B:14:0x0057, B:16:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 321
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils$pullMsgFromNetById$task$1.LJLJLLL():java.lang.Object");
            }
        });
    }
}
