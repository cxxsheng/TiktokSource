package com.bytedance.im.core.internal.link.handler.notify.processor.user;

import X.InterfaceC20411114n4;
import X.InterfaceC20413114nO;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler;
import com.bytedance.im.core.internal.link.handler.GetRecentCmdConvHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMarkReadProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.thread.ThreadMsgProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserCommandMsgParallelProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserMsgProcessHelper;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserNewMsgProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.UserNormalMsgSerialProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.old.NewMixChainProcessor;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.old.OldMixChainProcessor;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CmdChainV1MigrateV2Helper;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.NewMessageNotifyType;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class UserNewMsgProcessor extends MultiInstanceBaseObject implements InterfaceC20411114n4 {
    public UserNewMsgProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // X.InterfaceC20411114n4
    public final boolean r0(int i, ResponseBody responseBody) {
        int[] iArrC1;
        NewMessageNotify newMessageNotify = responseBody.has_new_message_notify;
        if (newMessageNotify == null) {
            return false;
        }
        NewMessageNotifyType newMessageNotifyType = newMessageNotify.notify_type;
        if ((newMessageNotifyType != NewMessageNotifyType.PER_USER && newMessageNotifyType != NewMessageNotifyType.PER_THREAD) || (iArrC1 = getCommonUtil().c1()) == null) {
            return false;
        }
        for (int i2 : iArrC1) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC20411114n4
    public final void V2(final int i, ResponseBody responseBody, final TraceStruct traceStruct, final String str) {
        boolean z;
        int i2;
        CommandMessage commandMessage;
        final NewMessageNotify newMessageNotify = responseBody.has_new_message_notify;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyByUser:");
        sb.append(newMessageNotify);
        logi("pitaya", StringBuilderCache.release(sb));
        if (newMessageNotify == null) {
            loge("notifyByUser notify null");
            return;
        }
        if (newMessageNotify.message == null) {
            loge("notifyByUser message null");
            return;
        }
        ObserverUtils observerUtils = getObserverUtils();
        Iterator it = ((CopyOnWriteArraySet) observerUtils.h).iterator();
        while (it.hasNext()) {
            InterfaceC20413114nO interfaceC20413114nO = (InterfaceC20413114nO) it.next();
            if (interfaceC20413114nO != null && interfaceC20413114nO.LIZIZ(newMessageNotify)) {
                observerUtils.getCmdMsgIntegrityManager().l3(newMessageNotify.message, true);
                observerUtils.getCmdMsgIntegrityManager().k3(newMessageNotify.message, null, true, false, "");
                observerUtils.getCmdMsgIntegrityManager().h3(i, newMessageNotify.message, null, new CmdResult(true, false, ""), 0);
                return;
            }
        }
        if (traceStruct != null) {
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJIILIIL, SystemClock.elapsedRealtimeNanos());
        }
        if ((!isPigeon() || !useOldMixChain()) && !getOptions().useOldMixChain) {
            if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
                getCmdMessageChainV2Helper().i3(i, newMessageNotify);
            } else {
                CommandMessageHandler commandMessageHandler = getCommandMessageHandler();
                commandMessageHandler.getClass();
                if (commandMessageHandler.z3(newMessageNotify.message)) {
                    CommandMessageHandler commandMessageHandler2 = commandMessageHandler.getCommandMessageHandler();
                    MessageBody messageBody = newMessageNotify.message;
                    commandMessageHandler2.getClass();
                    if (!CommandMessageHandler.A3(messageBody)) {
                        IMPerfMonitor iMPerfMonitor = commandMessageHandler.getIMPerfMonitor();
                        MessageBody messageBody2 = newMessageNotify.message;
                        if (messageBody2 != null) {
                            if (IMMonitor.LIZIZ(iMPerfMonitor.imSdkContext, "im_cmd_received", 0.05f)) {
                                long jLongValue = messageBody2.server_message_id.longValue();
                                int iIntValue = messageBody2.message_type.intValue();
                                try {
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorCmdMsgReceived", "java/lang/Exception", ProfileManager.VERSION);
                                    iMPerfMonitor.loge("Exception when parse cmd msg content: " + e);
                                }
                                if (iIntValue == MessageType.MESSAGE_TYPE_COMMAND.getValue() && (commandMessage = (CommandMessage) GsonUtil.getGson().fromJson(messageBody2.content, CommandMessage.class)) != null) {
                                    i2 = commandMessage.LIZ;
                                } else {
                                    i2 = -1;
                                }
                                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                                teaEventMonitorBuilder.LIZ = "im_cmd_received";
                                teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "server_id");
                                teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), PushMessageHelper.MESSAGE_TYPE);
                                teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "message_subtype");
                                teaEventMonitorBuilder.LJFF();
                            }
                        } else {
                            iMPerfMonitor.getClass();
                        }
                    }
                    long jL3 = commandMessageHandler.getSPUtils().l3(i);
                    Long l = newMessageNotify.cmd_message_index;
                    if (l == null) {
                        commandMessageHandler.logi("isCmdMsgContinue() index discontinuous");
                    } else if (l.longValue() < jL3) {
                        commandMessageHandler.logi("isCmdMsgContinue(), local already exist, ignore");
                    } else if (newMessageNotify.cmd_message_index.longValue() == jL3) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("command message add to received range ");
                        sb2.append(newMessageNotify.cmd_message_index);
                        sb2.append(jL3);
                        if (newMessageNotify.cmd_message_index.longValue() == jL3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb2.append(z);
                        commandMessageHandler.logi(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ws command message add to received range: ");
                        sb3.append(newMessageNotify.message.cmd_message_index);
                        sb3.append(" msg type ");
                        sb3.append(newMessageNotify.message.message_type);
                        commandMessageHandler.logi(StringBuilderCache.release(sb3));
                        MessageBody messageBody3 = newMessageNotify.message;
                        commandMessageHandler.E3(messageBody3.cmd_message_index, i, str, messageBody3);
                    }
                }
            }
            if (getNewMsgNotifyHandlerMultiInstanceExt().getCommandMessageHandler().z3(newMessageNotify.message)) {
                CommandMessageHandler commandMessageHandler3 = getCommandMessageHandler();
                MessageBody messageBody4 = newMessageNotify.message;
                commandMessageHandler3.getClass();
                if (!CommandMessageHandler.A3(messageBody4)) {
                    StrangerManager strangerManager = getStrangerManager();
                    MessageBody messageBody5 = newMessageNotify.message;
                    strangerManager.getClass();
                    if (StrangerManager.l3(messageBody5)) {
                        getStrangerManager().k3(i, newMessageNotify.message);
                        IMHandlerCenter iMHandlerCenter = getIMHandlerCenter();
                        GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(2);
                        builder.from("notifyByUser");
                        builder.withStrange();
                        builder.withRecent();
                        builder.withMarkRead();
                        builder.withCmd();
                        iMHandlerCenter.getMessageByUser(i, builder.build());
                        return;
                    }
                    Long l2 = newMessageNotify.read_thread_version;
                    if (l2 != null && l2.longValue() > 0) {
                        ((ThreadMarkReadProcessor) getInstance(ThreadMarkReadProcessor.class)).g3(i, newMessageNotify, str);
                        return;
                    }
                    final UserCommandMsgParallelProcessor userCommandMsgParallelProcessor = (UserCommandMsgParallelProcessor) getInstance(UserCommandMsgParallelProcessor.class);
                    userCommandMsgParallelProcessor.getClass();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("notifyCommandByRecentLinkV2Parallel() inboxtype:");
                    sb4.append(i);
                    userCommandMsgParallelProcessor.logi(StringBuilderCache.release(sb4));
                    if (!userCommandMsgParallelProcessor.isPigeon()) {
                        long jG3 = userCommandMsgParallelProcessor.getRecentCmdConvHelper().g3(i);
                        long jG32 = userCommandMsgParallelProcessor.getCmdMessageChainV2Helper().g3(i);
                        if (IMSdkCmdV2ArchOpAB.LIZ(userCommandMsgParallelProcessor.imSdkContext) && jG3 != -1 && jG32 != -1) {
                            Long l3 = newMessageNotify.pre_cmd_message_conv_version;
                            if (l3 != null && l3.longValue() > 0) {
                                long jG33 = userCommandMsgParallelProcessor.getRecentCmdConvHelper().g3(i);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("processCmdConv, index detail ");
                                sb5.append(newMessageNotify.pre_cmd_message_conv_version);
                                sb5.append(" ");
                                sb5.append(newMessageNotify.cmd_message_conv_version);
                                sb5.append(" ");
                                sb5.append(jG33);
                                sb5.append(" ");
                                sb5.append(str);
                                userCommandMsgParallelProcessor.logi("UserCommandMsgParallelProcessor", StringBuilderCache.release(sb5));
                                if (newMessageNotify.pre_cmd_message_conv_version.longValue() <= jG33 && newMessageNotify.cmd_message_conv_version.longValue() <= jG33) {
                                    userCommandMsgParallelProcessor.logi("UserCommandMsgParallelProcessor", "processCmdConv has processed");
                                    return;
                                } else if (newMessageNotify.pre_cmd_message_conv_version.longValue() <= jG33) {
                                    userCommandMsgParallelProcessor.i3(i, newMessageNotify, new Runnable() { // from class: X.14i4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Long l4;
                                            UserCommandMsgParallelProcessor userCommandMsgParallelProcessor2 = userCommandMsgParallelProcessor;
                                            int i3 = i;
                                            NewMessageNotify newMessageNotify2 = newMessageNotify;
                                            userCommandMsgParallelProcessor2.getRecentCmdConvHelper().i3(i3, newMessageNotify2.cmd_message_conv_version.longValue());
                                            CmdChainV1MigrateV2Helper cmdChainV1MigrateV2Helper = userCommandMsgParallelProcessor2.getCmdChainV1MigrateV2Helper();
                                            MessageBody messageBody6 = newMessageNotify2.message;
                                            cmdChainV1MigrateV2Helper.getClass();
                                            if (messageBody6 != null && (l4 = messageBody6.cmd_message_index) != null) {
                                                l4.longValue();
                                                cmdChainV1MigrateV2Helper.l3(i3, messageBody6.cmd_message_index.longValue() + 1);
                                            }
                                        }
                                    });
                                    return;
                                } else {
                                    ((GetRecentCmdConvHandler) userCommandMsgParallelProcessor.getInstance(GetRecentCmdConvHandler.class)).F3(i, jG33);
                                    return;
                                }
                            }
                            Long l4 = newMessageNotify.readconv_version;
                            if (l4 != null && l4.longValue() > 0) {
                                userCommandMsgParallelProcessor.h3(i, newMessageNotify, str);
                                return;
                            }
                            Long l5 = newMessageNotify.cmd_message_chain_v2_index;
                            if (l5 != null && l5.longValue() > 0) {
                                long jG34 = userCommandMsgParallelProcessor.getCmdMessageChainV2Helper().g3(i);
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("processCmdChainV2, index detail ");
                                sb6.append(newMessageNotify.cmd_message_chain_v2_index);
                                sb6.append(" ");
                                sb6.append(jG34);
                                sb6.append(" ");
                                sb6.append(str);
                                userCommandMsgParallelProcessor.logi("UserCommandMsgParallelProcessor", StringBuilderCache.release(sb6));
                                if (newMessageNotify.cmd_message_chain_v2_index.longValue() < jG34) {
                                    return;
                                }
                                if (newMessageNotify.cmd_message_chain_v2_index.longValue() == jG34) {
                                    userCommandMsgParallelProcessor.i3(i, newMessageNotify, new Runnable() { // from class: X.14i2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Long l6;
                                            UserCommandMsgParallelProcessor userCommandMsgParallelProcessor2 = userCommandMsgParallelProcessor;
                                            NewMessageNotify newMessageNotify2 = newMessageNotify;
                                            int i3 = i;
                                            userCommandMsgParallelProcessor2.getCmdMessageChainV2Helper().i3(i3, newMessageNotify2);
                                            userCommandMsgParallelProcessor2.getCmdMessageChainV2Helper().j3(i3, newMessageNotify2.cmd_message_chain_v2_index.longValue() + 1);
                                            CmdChainV1MigrateV2Helper cmdChainV1MigrateV2Helper = userCommandMsgParallelProcessor2.getCmdChainV1MigrateV2Helper();
                                            MessageBody messageBody6 = newMessageNotify2.message;
                                            cmdChainV1MigrateV2Helper.getClass();
                                            if (messageBody6 != null && (l6 = messageBody6.cmd_message_index) != null) {
                                                l6.longValue();
                                                cmdChainV1MigrateV2Helper.l3(i3, messageBody6.cmd_message_index.longValue() + 1);
                                            }
                                        }
                                    });
                                    return;
                                } else {
                                    ((UserMsgProcessHelper) userCommandMsgParallelProcessor.getInstance(UserMsgProcessHelper.class)).g3(i, 2);
                                    return;
                                }
                            }
                            userCommandMsgParallelProcessor.execute("monitorCmdMsgChainV2IndexError", new ITaskRunnable() { // from class: X.14i3
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    int i3;
                                    String string;
                                    String string2;
                                    UserCommandMsgParallelProcessor userCommandMsgParallelProcessor2 = userCommandMsgParallelProcessor;
                                    NewMessageNotify newMessageNotify2 = newMessageNotify;
                                    String str2 = str;
                                    userCommandMsgParallelProcessor2.getClass();
                                    int iIntValue2 = newMessageNotify2.message.message_type.intValue();
                                    if (iIntValue2 == MessageType.MESSAGE_TYPE_COMMAND.getValue()) {
                                        i3 = ((CommandMessage) GsonProtectorUtils.fromJson(GsonUtil.getGson(), newMessageNotify2.message.content, CommandMessage.class)).LIZ;
                                        if (i3 == 1) {
                                            return null;
                                        }
                                    } else {
                                        i3 = -1;
                                    }
                                    Long l6 = newMessageNotify2.pre_cmd_message_conv_version;
                                    String string3 = "null";
                                    if (l6 == null) {
                                        string = "null";
                                    } else {
                                        string = l6.toString();
                                    }
                                    Long l7 = newMessageNotify2.readconv_version;
                                    if (l7 == null) {
                                        string2 = "null";
                                    } else {
                                        string2 = l7.toString();
                                    }
                                    Long l8 = newMessageNotify2.cmd_message_chain_v2_index;
                                    if (l8 != null) {
                                        string3 = l8.toString();
                                    }
                                    TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(userCommandMsgParallelProcessor2.imSdkContext);
                                    teaEventMonitorBuilder2.LIZ = "cmd_msg_chain_v2_index_error";
                                    teaEventMonitorBuilder2.LIZ(str2, "log_id");
                                    teaEventMonitorBuilder2.LIZ(newMessageNotify2.message.server_message_id, "server_id");
                                    teaEventMonitorBuilder2.LIZ(string, "cmd_conv_version");
                                    teaEventMonitorBuilder2.LIZ(string3, "cmd_msg_chain_v2_index");
                                    teaEventMonitorBuilder2.LIZ(string2, "read_version");
                                    teaEventMonitorBuilder2.LIZ(Integer.valueOf(iIntValue2), PushMessageHelper.MESSAGE_TYPE);
                                    teaEventMonitorBuilder2.LIZ(Integer.valueOf(i3), "message_subtype");
                                    teaEventMonitorBuilder2.LJFF();
                                    return null;
                                }
                            });
                            return;
                        }
                        if (newMessageNotify.cmd_message_index != null) {
                            userCommandMsgParallelProcessor.g3(i, newMessageNotify, str);
                            return;
                        } else {
                            if (newMessageNotify.readconv_version == null) {
                                return;
                            }
                            userCommandMsgParallelProcessor.h3(i, newMessageNotify, str);
                            return;
                        }
                    }
                    if (newMessageNotify.readconv_version != null) {
                        userCommandMsgParallelProcessor.getNewMsgNotifyHandlerMultiInstanceExt().n3("NewMsgNotifyHandler_notifyCommandByRecentLinkV2Parallel_2", new ITaskRunnable() { // from class: X.14mu
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                userCommandMsgParallelProcessor.h3(i, newMessageNotify, str);
                                return null;
                            }
                        }, null);
                        return;
                    } else {
                        if (newMessageNotify.cmd_message_index == null) {
                            return;
                        }
                        userCommandMsgParallelProcessor.getNewMsgNotifyHandlerMultiInstanceExt().n3("NewMsgNotifyHandler_notifyCommandByRecentLinkV2Parallel_1", new ITaskRunnable() { // from class: X.14mv
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                userCommandMsgParallelProcessor.g3(i, newMessageNotify, str);
                                return null;
                            }
                        }, null);
                        return;
                    }
                }
            }
            getInstance(NewMsgNotifyHandlerMultiInstanceExt.class).getClass();
            Boolean bool = newMessageNotify.need_pull;
            if (bool != null && bool.booleanValue() && TextUtils.isEmpty(newMessageNotify.message.content)) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("need pull, msgId=");
                sb7.append(newMessageNotify.message.server_message_id);
                logi(StringBuilderCache.release(sb7));
                IMHandlerCenter iMHandlerCenter2 = getIMHandlerCenter();
                GetUserMsgParams.Builder builder2 = new GetUserMsgParams.Builder(12);
                builder2.from("notifyByUser");
                builder2.withRecent();
                iMHandlerCenter2.getMessageByUser(i, builder2.build());
                return;
            }
            try {
                getAspectWrapper().e(newMessageNotify.message, "UserNewMsgProcessor.processNormalNotifyWithNewMixChain");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.not2.pro13.us.use105", "prnornownemixcha6", "java/lang/Exception", ProfileManager.VERSION);
                loge("UserNewMsgProcessoronNewMsgNotifyError", e2);
            }
            Long l6 = newMessageNotify.thread_version;
            if (l6 != null && l6.longValue() > 0) {
                ((ThreadMsgProcessor) getInstance(ThreadMsgProcessor.class)).g3(i, traceStruct, newMessageNotify, str);
                return;
            } else {
                if (getRecentLinkRangeManager().k3()) {
                    final UserNormalMsgSerialProcessor userNormalMsgSerialProcessor = (UserNormalMsgSerialProcessor) getInstance(UserNormalMsgSerialProcessor.class);
                    userNormalMsgSerialProcessor.logi("notifyNormalByRecentLinkRange()");
                    userNormalMsgSerialProcessor.getNewMsgNotifyHandlerMultiInstanceExt().n3("NewMsgNotifyHandler_notifyNormalByRecentLinkRange", new ITaskRunnable() { // from class: X.14lR
                        /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object LJLJLLL() {
                            /*
                                Method dump skipped, instructions count: 308
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C20401014lR.LJLJLLL():java.lang.Object");
                        }
                    }, new ITaskCallback() { // from class: X.14lO
                        public final /* synthetic */ int d = 0;

                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final void LLIIJI(Object obj) {
                            final UserNormalMsgSerialProcessor userNormalMsgSerialProcessor2 = userNormalMsgSerialProcessor;
                            final int i3 = i;
                            NewMessageNotify newMessageNotify2 = newMessageNotify;
                            final int i4 = this.d;
                            String str2 = str;
                            ProcessNotifyResult processNotifyResult = (ProcessNotifyResult) obj;
                            userNormalMsgSerialProcessor2.getClass();
                            if (processNotifyResult.LIZIZ) {
                                userNormalMsgSerialProcessor2.logi("UserNormalMsgSerialProcessor.afterProcessNormalMsg(): msg cursor discontinuous, request now");
                                ((UserMsgProcessHelper) userNormalMsgSerialProcessor2.getInstance(UserMsgProcessHelper.class)).g3(i3, i4);
                            } else if (processNotifyResult.LIZJ) {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("UserNormalMsgSerialProcessor.afterProcessNormalMsg(): msg cursor delay discontinuous, request after:");
                                sb8.append(userNormalMsgSerialProcessor2.getNewMsgNotifyOptUtils().g3());
                                userNormalMsgSerialProcessor2.logi(StringBuilderCache.release(sb8));
                                if (!userNormalMsgSerialProcessor2.getWaitChecker().j) {
                                    userNormalMsgSerialProcessor2.getWaitChecker().j = true;
                                    userNormalMsgSerialProcessor2.executeDelay("NewMsgNotifyHandler_notifyNormalByRecentLinkRange_delay", new C20413414nR(), new ITaskCallback() { // from class: X.14lb
                                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                        public final void LLIIJI(Object obj2) {
                                            UserNormalMsgSerialProcessor userNormalMsgSerialProcessor3 = userNormalMsgSerialProcessor2;
                                            int i5 = i3;
                                            int i6 = i4;
                                            userNormalMsgSerialProcessor3.logi("UserNormalMsgSerialProcessor.tryDelayGetMsgWhenCursorDiscontinuous(): trigger request now");
                                            ((UserMsgProcessHelper) userNormalMsgSerialProcessor3.getInstance(UserMsgProcessHelper.class)).g3(i5, i6);
                                            userNormalMsgSerialProcessor3.getWaitChecker().j = false;
                                        }
                                    }, userNormalMsgSerialProcessor2.getNewMsgNotifyOptUtils().g3());
                                }
                                IMSdkContext context = userNormalMsgSerialProcessor2.imSdkContext;
                                Intrinsics.checkNotNullParameter(context, "context");
                                if (!context.isPigeon()) {
                                    ABSettingsManager.LIZ.getClass();
                                    if (ABSettingsManager.LIZ(context, "im_sdk_msg_discontinue_no_update_conv_callback", true, true)) {
                                        userNormalMsgSerialProcessor2.g3(i3, processNotifyResult, newMessageNotify2, str2);
                                    }
                                }
                            } else if (processNotifyResult.LIZLLL && processNotifyResult.LJII != null) {
                                userNormalMsgSerialProcessor2.logi("UserNormalMsgSerialProcessor.afterProcessNormalMsg(): handler success");
                                userNormalMsgSerialProcessor2.g3(i3, processNotifyResult, newMessageNotify2, str2);
                            }
                            if (!ImSdkWaitCheckerOptAB.LIZ(userNormalMsgSerialProcessor2.imSdkContext)) {
                                userNormalMsgSerialProcessor2.getWaitChecker().n3(false);
                            } else {
                                userNormalMsgSerialProcessor2.getWaitChecker().o3();
                            }
                        }
                    });
                    return;
                }
                ((NewMixChainProcessor) getInstance(NewMixChainProcessor.class)).g3(i, newMessageNotify, traceStruct, getSPUtils().j2(i), 0, str, new Runnable() { // from class: X.14lc
                    @Override // java.lang.Runnable
                    public final void run() {
                        UserNewMsgProcessor userNewMsgProcessor = this.a;
                        userNewMsgProcessor.getSPUtils().M4(i, newMessageNotify.conversation_version.longValue());
                    }
                });
                return;
            }
        }
        ((OldMixChainProcessor) getInstance(OldMixChainProcessor.class)).g3(i, traceStruct, newMessageNotify, str);
    }
}
