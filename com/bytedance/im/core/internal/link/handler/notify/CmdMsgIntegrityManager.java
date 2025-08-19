package com.bytedance.im.core.internal.link.handler.notify;

import android.os.Message;
import android.util.SparseBooleanArray;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CheckCmdReceivedCompleteInfo;
import com.bytedance.im.core.model.CmdAsyncExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdMsgChainV2ExecuteVersionRangeManager;
import com.bytedance.im.core.model.CmdPerformanceInfo;
import com.bytedance.im.core.model.CmdPerformanceManager;
import com.bytedance.im.core.model.CmdReceivedVersionRangeManager;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes37.dex */
public final class CmdMsgIntegrityManager extends MultiInstanceBaseObject implements IHandle {
    public final IImHandler a;
    public final SparseBooleanArray b;
    public volatile boolean c;
    public final ConcurrentHashMap<String, Boolean> d;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Deprecated(message = "命令消息v1链的完整性检测，v2上不再检测，实验期间，代码不下线")
    public final void n3() {
        if (!this.c) {
            synchronized (this) {
                if (!this.c) {
                    getCommandMessageCompensateUtils().o3(null);
                    q3();
                    this.c = true;
                }
            }
        }
    }

    @Deprecated(message = "命令消息v1链的完整性检测，v2上不再检测，实验期间，代码不下线")
    public final void q3() {
        SPUtils sPUtils = getSPUtils();
        String strG4 = sPUtils.g4(1, "last_check_cmd_integrity_version_time_v2");
        long j = 0;
        long j2 = sPUtils.a.getLong(strG4, 0L);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastCheckCmdIntegrityTimeV2 key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j2);
        sPUtils.logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        if (System.currentTimeMillis() - j2 < 86400000) {
            return;
        }
        Range range = new Range(getSPUtils().A3() + 1, getCmdExecutedVersionRangeManager().h3());
        this.a.removeMessages(2);
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = range;
        this.a.sendMessageDelayed(messageObtain, 15000L);
        this.a.removeMessages(3);
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 3;
        long jZ3 = getSPUtils().z3() + 1;
        CmdAsyncExecutedVersionRangeManager cmdAsyncExecutedVersionRangeManager = getCmdAsyncExecutedVersionRangeManager();
        synchronized (cmdAsyncExecutedVersionRangeManager) {
            List<Range> ranges = ((RangeList) cmdAsyncExecutedVersionRangeManager.a.getValue()).ranges;
            Intrinsics.checkNotNullExpressionValue(ranges, "ranges");
            Range range2 = (Range) CollectionsKt___CollectionsKt.lastOrNull((List) ranges);
            if (range2 != null) {
                j = range2.end;
            }
        }
        messageObtain2.obj = new Range(jZ3, j);
        this.a.sendMessageDelayed(messageObtain2, 30000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMsgIntegrityManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = getExecutorFactory().b3(this);
        this.b = new SparseBooleanArray();
        this.d = new ConcurrentHashMap<>();
    }

    public final void i3(long j) {
        CmdAsyncExecutedVersionRangeManager cmdAsyncExecutedVersionRangeManager = getCmdAsyncExecutedVersionRangeManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCmdMsgAsyncHandleSuccess=");
        sb.append(cmdAsyncExecutedVersionRangeManager.g3());
        sb.append(", curVersion=");
        sb.append(j);
        logi("CmdMsgIntegrityManager", StringBuilderCache.release(sb));
        cmdAsyncExecutedVersionRangeManager.h3(new Range(j, j));
        cmdAsyncExecutedVersionRangeManager.i3();
    }

    public final void m3(long j) {
        CmdExecutedVersionRangeManager cmdExecutedVersionRangeManager = getCmdExecutedVersionRangeManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordCmdIndex cmdExecutedVersionRange=");
        sb.append(cmdExecutedVersionRangeManager.g3());
        sb.append(", curVersion=");
        sb.append(j);
        logi("CmdMsgIntegrityManager", StringBuilderCache.release(sb));
        cmdExecutedVersionRangeManager.i3(new Range(j, j));
        cmdExecutedVersionRangeManager.j3();
    }

    public final synchronized void t3(final int i) {
        int[] supportCmdMsgIntegrityInboxTypeList = getOptions().supportCmdMsgIntegrityInboxTypeList;
        Intrinsics.checkNotNullExpressionValue(supportCmdMsgIntegrityInboxTypeList, "supportCmdMsgIntegrityInboxTypeList");
        if (!ArraysKt___ArraysKt.contains(supportCmdMsgIntegrityInboxTypeList, i)) {
            return;
        }
        if (!this.b.get(i)) {
            s3(i);
            this.a.postDelayed(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager$tryStartCheckCmdMsgChainV2Integrity$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getCommandMessageCompensateUtils().p3(i);
                }
            }, 15000L);
            this.b.put(i, true);
        }
    }

    public final void p3(final String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.d.put(uniqueKey, Boolean.FALSE);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "wait_get_conversation";
        teaEventMonitorBuilder.LIZ("start_request", "action");
        teaEventMonitorBuilder.LJ(0.01f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobWaitGetConversationStart for key ");
        sb.append(uniqueKey);
        logi(StringBuilderCache.release(sb));
        executeDelay("mobWaitGetConversationCheck", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager$onWaitGetConversationStart$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                if (!Intrinsics.areEqual(this.a.d.get(uniqueKey), Boolean.TRUE)) {
                    CmdMsgIntegrityManager cmdMsgIntegrityManager = this.a;
                    String str = uniqueKey;
                    cmdMsgIntegrityManager.getClass();
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null));
                    if (objFirstOrNull == null) {
                        objFirstOrNull = "";
                    }
                    TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(cmdMsgIntegrityManager.imSdkContext);
                    teaEventMonitorBuilder2.LIZ = "wait_get_conversation";
                    teaEventMonitorBuilder2.LIZ("time_out", "action");
                    teaEventMonitorBuilder2.LIZ(objFirstOrNull, "from");
                    teaEventMonitorBuilder2.LJFF();
                    CmdMsgIntegrityManager cmdMsgIntegrityManager2 = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mobWaitGetConversationStart key ");
                    sb2.append(uniqueKey);
                    sb2.append(" timeout");
                    cmdMsgIntegrityManager2.logi(StringBuilderCache.release(sb2));
                }
                return this.a.d.remove(uniqueKey);
            }
        }, null, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    public final void s3(int i) {
        long j;
        long jQ3 = getCmdMsgChainV2ExecuteVersionRangeManager().q3(i) + 1;
        CmdMsgChainV2ExecuteVersionRangeManager cmdMsgChainV2ExecuteVersionRangeManager = getCmdMsgChainV2ExecuteVersionRangeManager();
        synchronized (cmdMsgChainV2ExecuteVersionRangeManager) {
            List<Range> ranges = cmdMsgChainV2ExecuteVersionRangeManager.j3(i).ranges;
            Intrinsics.checkNotNullExpressionValue(ranges, "ranges");
            Range range = (Range) CollectionsKt___CollectionsKt.lastOrNull((List) ranges);
            if (range != null) {
                j = range.end;
            } else {
                j = 0;
            }
        }
        Range range2 = new Range(jQ3, j);
        if (jQ3 > 0 && range2.isValid()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = range2;
            messageObtain.arg1 = i;
            this.a.sendMessageDelayed(messageObtain, 30000L);
        }
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(Message message) {
        Range range;
        Range range2;
        Range range3;
        if (message == null) {
            return;
        }
        int i = message.what;
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    Object obj = message.obj;
                    if ((obj instanceof Range) && (range3 = (Range) obj) != null) {
                        int i2 = message.arg1;
                        CmdMsgChainV2IntegrityChecker cmdMsgChainV2IntegrityChecker = getCmdMsgChainV2IntegrityChecker();
                        cmdMsgChainV2IntegrityChecker.getClass();
                        if (range3.isValid()) {
                            ArrayList<Range> arrayListH3 = cmdMsgChainV2IntegrityChecker.getCmdMsgChainV2ExecuteVersionRangeManager().h3(i2);
                            CheckResult checkResultG3 = cmdMsgChainV2IntegrityChecker.getCmdMsgIntegrityManager().g3(range3, arrayListH3);
                            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(cmdMsgChainV2IntegrityChecker.imSdkContext);
                            teaEventMonitorBuilder.LIZ = "im_cmd_msg_chain_v2_continues_check";
                            teaEventMonitorBuilder.LIZ(Integer.valueOf(checkResultG3.LIZ), "leak_count");
                            teaEventMonitorBuilder.LIZ(checkResultG3.LIZIZ, "leak_ids");
                            teaEventMonitorBuilder.LIZ(range3.toString(), "check_range");
                            teaEventMonitorBuilder.LIZ(Long.valueOf((range3.end - range3.start) + 1), "check_range_count");
                            teaEventMonitorBuilder.LIZ(CollectionsKt___CollectionsKt.joinToString$default(arrayListH3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "storage_range");
                            teaEventMonitorBuilder.LJFF();
                            CmdMsgChainV2ExecuteVersionRangeManager cmdMsgChainV2ExecuteVersionRangeManager = cmdMsgChainV2IntegrityChecker.getCmdMsgChainV2ExecuteVersionRangeManager();
                            cmdMsgChainV2ExecuteVersionRangeManager.getSPUtils().X4(i2, Long.valueOf(range3.end), cmdMsgChainV2ExecuteVersionRangeManager.p3("cmd_message_chain_v2_integrity_last_check_index"));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("check command message chain v2 integrity finish, result ");
                            sb.append(checkResultG3);
                            cmdMsgChainV2IntegrityChecker.logi("CmdMsgChainV2IntegrityChecker", StringBuilderCache.release(sb));
                        }
                        getCmdMsgChainV2IntegrityChecker().g3(i2);
                        return;
                    }
                    return;
                }
                return;
            }
            Object obj2 = message.obj;
            if (!(obj2 instanceof Range) || (range2 = (Range) obj2) == null || !range2.isValid()) {
                return;
            }
            CheckResult checkResultG32 = g3(range2, getCmdAsyncExecutedVersionRangeManager().g3());
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder2.LIZ = "im_cmd_continues_check_v3";
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(checkResultG32.LIZ), "leak_count");
            teaEventMonitorBuilder2.LIZ(checkResultG32.LIZIZ, "leak_ids");
            if (range2.isValid()) {
                teaEventMonitorBuilder2.LIZ(range2.toString(), "check_range");
                teaEventMonitorBuilder2.LIZ(Long.valueOf((range2.end - range2.start) + 1), "check_range_count");
            }
            ArrayList<Range> arrayListG3 = iMPerfMonitor.getCmdAsyncExecutedVersionRangeManager().g3();
            if (arrayListG3.size() > 0) {
                teaEventMonitorBuilder2.LIZ(arrayListG3, "storage_range");
            }
            teaEventMonitorBuilder2.LJFF();
            getSPUtils().E4(range2.end);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAsyncIntegrity finish, result ");
            sb2.append(checkResultG32);
            logi(StringBuilderCache.release(sb2));
            return;
        }
        Object obj3 = message.obj;
        if ((obj3 instanceof Range) && (range = (Range) obj3) != null) {
            if (!range.isValid()) {
                ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CmdMsgIntegrityManager checkIntegrityV2 checkRange is invalid, checkRange=");
                sb3.append(range);
                logI(imsdkModuleTag, StringBuilderCache.release(sb3), null);
            } else {
                CheckResult checkResultG33 = g3(range, getCmdExecutedVersionRangeManager().g3());
                IMPerfMonitor iMPerfMonitor2 = getIMPerfMonitor();
                int i3 = checkResultG33.LIZ;
                String str = checkResultG33.LIZIZ;
                TeaEventMonitorBuilder teaEventMonitorBuilder3 = new TeaEventMonitorBuilder(iMPerfMonitor2.imSdkContext);
                teaEventMonitorBuilder3.LIZ = "im_cmd_continues_check_v2";
                teaEventMonitorBuilder3.LIZ(Integer.valueOf(i3), "leak_count");
                teaEventMonitorBuilder3.LIZ(str, "leak_ids");
                if (range.isValid()) {
                    teaEventMonitorBuilder3.LIZ(range.toString(), "check_range");
                    teaEventMonitorBuilder3.LIZ(Long.valueOf((range.end - range.start) + 1), "check_range_count");
                }
                ArrayList<Range> arrayListG32 = iMPerfMonitor2.getCmdExecutedVersionRangeManager().g3();
                if (arrayListG32.size() > 0) {
                    teaEventMonitorBuilder3.LIZ(arrayListG32, "storage_range");
                }
                teaEventMonitorBuilder3.LJFF();
                getSPUtils().F4(range.end);
                SPUtils sPUtils = getSPUtils();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strG4 = sPUtils.g4(1, "last_check_cmd_integrity_version_time_v2");
                ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.IMSDK_GENERAL;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setLastCheckCmdIntegrityTimeV2 key=");
                sb4.append(strG4);
                sb4.append(", value=");
                sb4.append(jCurrentTimeMillis);
                sPUtils.logI(imsdkModuleTag2, StringBuilderCache.release(sb4), null);
                sPUtils.a.putLong(strG4, Long.valueOf(jCurrentTimeMillis));
            }
            CmdReceivedVersionRangeManager cmdReceivedVersionRangeManager = getCmdReceivedVersionRangeManager();
            if (cmdReceivedVersionRangeManager.j3()) {
                logi("checkCmdReceivedComplete isCmdRangeEmpty is true");
                return;
            }
            CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfoG3 = cmdReceivedVersionRangeManager.g3();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("checkCmdReceivedComplete CheckCmdReceivedCompleteInfo: ");
            sb5.append(checkCmdReceivedCompleteInfoG3);
            logi(StringBuilderCache.release(sb5));
            TeaEventMonitorBuilder teaEventMonitorBuilder4 = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
            teaEventMonitorBuilder4.LIZ = "im_cmd_msg_received_complete";
            teaEventMonitorBuilder4.LIZ(Long.valueOf(checkCmdReceivedCompleteInfoG3.LIZJ), "leak_count");
            teaEventMonitorBuilder4.LIZ(Long.valueOf(checkCmdReceivedCompleteInfoG3.LIZIZ), "total_count");
            teaEventMonitorBuilder4.LIZ(checkCmdReceivedCompleteInfoG3.LIZLLL.toString(), "leak_range");
            if (checkCmdReceivedCompleteInfoG3.LIZ) {
                teaEventMonitorBuilder4.LIZ(Boolean.TRUE, "is_complete");
                teaEventMonitorBuilder4.LJ(1.0E-4f);
            } else {
                teaEventMonitorBuilder4.LIZ(Boolean.FALSE, "is_complete");
                teaEventMonitorBuilder4.LJFF();
            }
            synchronized (cmdReceivedVersionRangeManager) {
                cmdReceivedVersionRangeManager.i3().ranges.clear();
                cmdReceivedVersionRangeManager.l3();
            }
        }
    }

    public final void l3(MessageBody messageBody, boolean z) {
        Long l;
        if (messageBody != null && (l = messageBody.cmd_message_index) != null) {
            long jLongValue = l.longValue();
            if (jLongValue >= 1) {
                if (z) {
                    m3(jLongValue);
                }
                getCommandMessageCompensateUtils().o3(messageBody);
            }
        }
    }

    public final void j3(int i, long j) {
        CmdMsgChainV2ExecuteVersionRangeManager cmdMsgChainV2ExecuteVersionRangeManager = getCmdMsgChainV2ExecuteVersionRangeManager();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCmdMsgChainV2HandleSuccess, local range ");
        sb.append(cmdMsgChainV2ExecuteVersionRangeManager.h3(i));
        sb.append(", curIndex:");
        sb.append(j);
        logi("CmdMsgIntegrityManager", StringBuilderCache.release(sb));
        synchronized (cmdMsgChainV2ExecuteVersionRangeManager) {
            cmdMsgChainV2ExecuteVersionRangeManager.m3(i, new Range(j, j));
            cmdMsgChainV2ExecuteVersionRangeManager.n3(i);
        }
    }

    public final void o3(String uniqueKey, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.d.put(uniqueKey, Boolean.TRUE);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "wait_get_conversation";
        teaEventMonitorBuilder.LIZ("callback", "action");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "result");
        teaEventMonitorBuilder.LJ(0.01f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobWaitGetConversationCallback for key ");
        sb.append(uniqueKey);
        sb.append(" result ");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.internal.link.handler.notify.CheckResult g3(com.bytedance.im.core.model.Range r13, java.util.ArrayList<com.bytedance.im.core.model.Range> r14) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager.g3(com.bytedance.im.core.model.Range, java.util.ArrayList):com.bytedance.im.core.internal.link.handler.notify.CheckResult");
    }

    public final void k3(MessageBody messageBody, CommandMessage commandMessage, boolean z, boolean z2, String failMsg) {
        long jLongValue;
        int iIntValue;
        Long l;
        Integer num;
        Long l2;
        Intrinsics.checkNotNullParameter(failMsg, "failMsg");
        if (messageBody != null && (l2 = messageBody.server_message_id) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        int i = 0;
        if (messageBody != null && (num = messageBody.message_type) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (commandMessage != null) {
            i = commandMessage.LIZ;
        }
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        if (IMMonitor.LIZIZ(iMPerfMonitor.imSdkContext, "im_cmd_received", 0.05f)) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_cmd_received";
            teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "server_id");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), PushMessageHelper.MESSAGE_TYPE);
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "message_subtype");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(z2 ? 1 : 0), "isAsyncProcess");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "excute_result");
            teaEventMonitorBuilder.LJFF();
        }
        if (!z) {
            TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
            teaEventMonitorBuilder2.LIZ = "cmd_msg_execute_fail";
            teaEventMonitorBuilder2.LIZ(Long.valueOf(jLongValue), "server_id");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(iIntValue), PushMessageHelper.MESSAGE_TYPE);
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(i), "message_subtype");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(z2 ? 1 : 0), "isAsyncProcess");
            teaEventMonitorBuilder2.LIZ(failMsg, "fail_msg");
            teaEventMonitorBuilder2.LJFF();
        }
        r3(messageBody, commandMessage, z2, z, false);
        if (messageBody != null && (l = messageBody.cmd_message_index) != null) {
            long jLongValue2 = l.longValue();
            if (jLongValue2 >= 1 && z) {
                i3(jLongValue2);
            }
        }
    }

    public final void r3(MessageBody messageBody, CommandMessage commandMessage, boolean z, boolean z2, boolean z3) {
        long jLongValue;
        long jLongValue2;
        int iIntValue;
        int i;
        if (messageBody == null) {
            return;
        }
        Long l = messageBody.cmd_message_index;
        long jLongValue3 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = messageBody.cmd_message_chain_v2_index;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (jLongValue > 0 || jLongValue2 > 0 || z3) {
            CmdPerformanceManager cmdPerformanceManager = getCmdPerformanceManager();
            synchronized (cmdPerformanceManager) {
                Long l3 = messageBody.server_message_id;
                Pair pair = (Pair) ((HashMap) cmdPerformanceManager.a.getValue()).get(l3);
                if (pair != null) {
                    long jLongValue4 = ((Number) pair.getSecond()).longValue();
                    int iIntValue2 = ((Number) pair.getFirst()).intValue();
                    long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue4;
                    ((HashMap) cmdPerformanceManager.a.getValue()).remove(l3);
                    CmdPerformanceInfo cmdPerformanceInfo = new CmdPerformanceInfo(iIntValue2, jCurrentTimeMillis);
                    Long l4 = messageBody.server_message_id;
                    if (l4 != null) {
                        jLongValue3 = l4.longValue();
                    }
                    Integer num = messageBody.message_type;
                    int i2 = 0;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (commandMessage != null) {
                        i = commandMessage.LIZ;
                    } else {
                        i = 0;
                    }
                    if (messageBody.cmd_message_chain_v2_index != null) {
                        i2 = 1;
                    }
                    IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
                    if (IMMonitor.LIZIZ(iMPerfMonitor.imSdkContext, "im_cmd_performance", 0.05f)) {
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_cmd_performance";
                        teaEventMonitorBuilder.LIZ(Long.valueOf(cmdPerformanceInfo.LIZIZ), "time_duration");
                        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue3), "server_id");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), PushMessageHelper.MESSAGE_TYPE);
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "message_subtype");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "isAsyncProcess");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(z2 ? 1 : 0), "excute_result");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "cmd_msg_mode");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(cmdPerformanceInfo.LIZ), "msg_source");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(z3 ? 1 : 0), "cmd_msg_is_from_chain_v2");
                        teaEventMonitorBuilder.LJFF();
                    }
                }
            }
        }
    }

    public final void h3(int i, MessageBody messageBody, CommandMessage commandMessage, CmdResult cmdHandleResult, int i2) {
        int i3;
        long jLongValue;
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        Intrinsics.checkNotNullParameter(cmdHandleResult, "cmdHandleResult");
        Integer num = messageBody.message_type;
        int i4 = 0;
        if (commandMessage != null) {
            i3 = commandMessage.LIZ;
        } else {
            i3 = 0;
        }
        Long l = messageBody.server_message_id;
        Long l2 = messageBody.cmd_message_chain_v2_index;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        if (messageBody.cmd_message_chain_v2_index != null) {
            i4 = 1;
        }
        if (IMMonitor.LIZIZ(this.imSdkContext, "cmd_msg_chain_v2_process_result", 0.05f)) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "cmd_msg_chain_v2_process_result";
            teaEventMonitorBuilder.LIZ(l, "server_id");
            teaEventMonitorBuilder.LIZ(num, PushMessageHelper.MESSAGE_TYPE);
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "message_subtype");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(cmdHandleResult.LIZIZ ? 1 : 0), "isAsyncProcess");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(cmdHandleResult.LIZ ? 1 : 0), "excute_result");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "cmd_msg_mode");
            teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "cmd_msg_chain_v2_index");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "msg_source");
            teaEventMonitorBuilder.LJFF();
        }
        if (!cmdHandleResult.LIZ) {
            TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder2.LIZ = "cmd_msg_chain_v2_process_fail";
            teaEventMonitorBuilder2.LIZ(l, "server_id");
            teaEventMonitorBuilder2.LIZ(num, PushMessageHelper.MESSAGE_TYPE);
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(i3), "message_subtype");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(cmdHandleResult.LIZIZ ? 1 : 0), "isAsyncProcess");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(cmdHandleResult.LIZ ? 1 : 0), "excute_result");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(i4), "cmd_msg_mode");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(jLongValue), "cmd_msg_chain_v2_index");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(i2), "msg_source");
            teaEventMonitorBuilder2.LIZ(cmdHandleResult.LIZJ, "fail_msg");
            teaEventMonitorBuilder2.LJFF();
        }
        r3(messageBody, commandMessage, cmdHandleResult.LIZIZ, cmdHandleResult.LIZ, true);
        Long l3 = messageBody.cmd_message_chain_v2_index;
        if (l3 != null && l3.longValue() >= 1 && cmdHandleResult.LIZ) {
            j3(i, l3.longValue());
        }
    }
}
