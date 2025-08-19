package com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd;

import X.InterfaceC20357814eT;
import X.InterfaceC20366014fn;
import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdMsgProcessUtils extends MultiInstanceBaseObject {
    public static final Set<Integer> c;
    public static final Set<Integer> d;
    public static final Set<Integer> e;
    public static final Set<Integer> f;
    public final CmdMsgProcessorProvider a;
    public final boolean b;

    public static final class Companion {
    }

    static {
        new Companion();
        c = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_VOIP_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_TOGETHER_END_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_IM_SYNC.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_IM_SYNC_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_CONVERSATION_APPLY_NOTIFY.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_CONVERSATION_AUDIT_ACK_NOTIFY.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_PUSH_INCENTIVE_CHAT_DATA.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_BIZ_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_SPRING_TASK_CHANGE_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_SPRING_PLAY_CHANGE_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_ROLLBACK.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOT_USED.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_BATCH_UNMARK_COMMAND.getValue())});
        d = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(MessageType.MESSAGE_TYPE_VISIBLE_MESSAGE_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_MODE_CHANGE.getValue())});
        MessageType messageType = MessageType.MESSAGE_TYPE_NOTIFY_THREAD_TOTAL_BADGE_COUNT_COMMAND;
        MessageType messageType2 = MessageType.MESSAGE_TYPE_COMMAND;
        MessageType messageType3 = MessageType.MESSAGE_TYPE_NOTIFY_THREAD_SUBSCRIBE_STATUS;
        MessageType messageType4 = MessageType.MESSAGE_TYPE_BLOCK_COMMAND;
        e = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(MessageType.MESSAGE_TYPE_CONVERSATION_DESTROY.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_UPDATE_MIN_INDEX.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_EXT.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_UPDATE_MESSAGE_PROPERTY.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_SEND_FAILED_RESP.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_MARK_COMMAND.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_RECALL_MSG_COMMAND.getValue()), Integer.valueOf(messageType.getValue()), Integer.valueOf(messageType2.getValue()), Integer.valueOf(messageType3.getValue()), Integer.valueOf(messageType4.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_RESTORE_MESSAGE.getValue()), Integer.valueOf(MessageType.MESSAGE_TYPE_NOTIFY_VOIP_UPDATE_COMMAND.getValue())});
        f = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(messageType2.getValue()), Integer.valueOf(messageType.getValue()), Integer.valueOf(messageType3.getValue()), Integer.valueOf(messageType4.getValue())});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMsgProcessUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = getCmdMsgProcessorProvider();
        this.b = IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext);
    }

    public final void g3(final int i, final MessageBody messageBody, final CommandMessage commandMessage, final int i2) {
        FutureResult futureResultLJJIJ;
        T t2;
        CommandMessage cmdMsg;
        if (isDebug() && !getSPUtils().a.getBoolean("is_handle_cmd_msg", true)) {
            logi("CmdMsgProcessUtils command message ignored in debug!");
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessUtils$handleCmdMsgInternal$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    Context context = this.a.getContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("跳过命令消息: ");
                    sb.append(messageBody.message_type);
                    sb.append(' ');
                    if (commandMessage != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('-');
                        sb2.append(commandMessage.LIZ);
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        strRelease = "";
                    }
                    sb.append(strRelease);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, StringBuilderCache.release(sb), 0));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call handleCmdMsgInternal start ");
        sb.append(messageBody.message_type);
        sb.append(" index:");
        sb.append(messageBody.cmd_message_index);
        sb.append(' ');
        logi("CmdMsgProcessUtils", StringBuilderCache.release(sb));
        Integer num = messageBody.message_type;
        int value = MessageType.MESSAGE_TYPE_COMMAND.getValue();
        if (num != null && num.intValue() == value) {
            if (commandMessage != null) {
                cmdMsg = commandMessage;
            } else {
                try {
                    cmdMsg = (CommandMessage) GsonUtil.getGson().fromJson(messageBody.content, CommandMessage.class);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.CmdMsgProcessUtils", "handleCmdMsgInternal", "java/lang/Exception", ProfileManager.VERSION);
                    loge("Exception when handleCmdMsgInternal " + Log.getStackTraceString(e2));
                    futureResultLJJIJ = new FutureResult();
                    CmdResult cmdResult = new CmdResult(false, false, "");
                    String stackTraceString = Log.getStackTraceString(e2);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    cmdResult.LIZ(stackTraceString);
                    futureResultLJJIJ.LIZ(cmdResult);
                }
            }
            CmdMsgProcessorProvider cmdMsgProcessorProvider = this.a;
            Intrinsics.checkNotNull(cmdMsg);
            cmdMsgProcessorProvider.getClass();
            Intrinsics.checkNotNullParameter(cmdMsg, "cmdMsg");
            InterfaceC20366014fn interfaceC20366014fn = cmdMsgProcessorProvider.d.get(cmdMsg.LIZ);
            if (interfaceC20366014fn == null) {
                cmdMsgProcessorProvider.i3(cmdMsg, null);
                interfaceC20366014fn = cmdMsgProcessorProvider.b;
            }
            futureResultLJJIJ = interfaceC20366014fn.LJJIJ(i2, cmdMsg, messageBody);
        } else {
            CmdMsgProcessorProvider cmdMsgProcessorProvider2 = this.a;
            cmdMsgProcessorProvider2.getClass();
            SparseArray<InterfaceC20357814eT> sparseArray = cmdMsgProcessorProvider2.c;
            Integer message_type = messageBody.message_type;
            Intrinsics.checkNotNullExpressionValue(message_type, "message_type");
            InterfaceC20357814eT interfaceC20357814eT = sparseArray.get(message_type.intValue());
            if (interfaceC20357814eT == null) {
                cmdMsgProcessorProvider2.i3(null, messageBody);
                interfaceC20357814eT = cmdMsgProcessorProvider2.a;
            }
            futureResultLJJIJ = interfaceC20357814eT.LJJIJ(i2, commandMessage, messageBody);
        }
        logi("CmdMsgProcessUtils", "call handleCmdMsgInternal end " + messageBody.message_type + " index:" + messageBody.cmd_message_index + ' ');
        Function1<CmdResult, Unit> function1 = new Function1<CmdResult, Unit>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessUtils$handleCmdMsgInternal$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CmdResult cmdResult2) {
                int i3;
                CmdResult cmdResult3 = cmdResult2;
                Intrinsics.checkNotNullParameter(cmdResult3, "cmdResult");
                try {
                    CmdMsgProcessUtils cmdMsgProcessUtils = this.this$0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("call result.thenAccept ");
                    sb2.append(messageBody.message_type);
                    sb2.append(" index:");
                    sb2.append(messageBody.cmd_message_index);
                    sb2.append(' ');
                    sb2.append(messageBody.cmd_message_chain_v2_index);
                    sb2.append(" handle cmd ");
                    sb2.append(messageBody.message_type);
                    sb2.append('-');
                    CommandMessage commandMessage2 = commandMessage;
                    if (commandMessage2 != null) {
                        i3 = commandMessage2.LIZ;
                    } else {
                        i3 = 0;
                    }
                    sb2.append(i3);
                    sb2.append(" result ");
                    sb2.append(cmdResult3);
                    cmdMsgProcessUtils.logi("CmdMsgProcessUtils", StringBuilderCache.release(sb2));
                    this.this$0.getCmdMsgIntegrityManager().h3(i, messageBody, commandMessage, cmdResult3, i2);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.i.co.in.lin.ha.not2.pro13.us.cm.CmdMsgProcessUtils$handleCmdMsgInternal$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    CmdMsgProcessUtils cmdMsgProcessUtils2 = this.this$0;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Exception when handleCmdMsgInternal ");
                    sb3.append(Log.getStackTraceString(e3));
                    cmdMsgProcessUtils2.logi("CmdMsgProcessUtils", StringBuilderCache.release(sb3));
                }
                return Unit.INSTANCE;
            }
        };
        futureResultLJJIJ.getClass();
        synchronized (futureResultLJJIJ.LIZ) {
            t2 = futureResultLJJIJ.LIZIZ;
            if (t2 != 0) {
                futureResultLJJIJ.LIZIZ = null;
            } else {
                futureResultLJJIJ.LIZJ = function1;
            }
        }
        if (t2 != 0) {
            function1.invoke(t2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h3(final int r21, java.util.List<com.bytedance.im.core.proto.MessageBody> r22, final int r23, java.util.HashSet<java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessUtils.h3(int, java.util.List, int, java.util.HashSet):void");
    }

    public static final class ProcessStageCostMobBean {
        public final long LIZ;
        public long LIZIZ;
        public long LIZJ;
        public long LIZLLL;
        public long LJ;

        public ProcessStageCostMobBean(long j, long j2, long j3, long j4, long j5, long j6) {
            this.LIZ = j;
            this.LIZIZ = j2;
            this.LIZJ = j3;
            this.LIZLLL = j4;
            this.LJ = j5;
        }
    }
}
