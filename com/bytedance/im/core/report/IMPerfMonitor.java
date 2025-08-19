package com.bytedance.im.core.report;

import X.InterfaceC788040Uox;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.RecentLinkConfig;
import com.bytedance.im.core.db.model.ConversationLoadMetrics;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.DbConstMonitorNeedStackConfig;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CheckCmdReceivedCompleteInfo;
import com.bytedance.im.core.model.CmdNotCompleteInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.LeakMsgPreContinueInfo;
import com.bytedance.im.core.model.LeakMsgRepairInfo;
import com.bytedance.im.core.model.LeakMsgRepairToOldInfo;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.im.core.model.WaitDelConversationManager;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tencent.wcdb.base.WCDBException;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class IMPerfMonitor extends MultiInstanceBaseObject implements IIMPerfMonitor {
    public volatile boolean a;
    public final Set<String> b;
    public final DbConstMonitorNeedStackConfig c;

    public final Map<String, Object> h3() {
        int i;
        HashMap map = new HashMap(5);
        map.put("thread", ThreadMethodProxy.currentThread().getName());
        IMSdkContext iMSdkContext = this.imSdkContext;
        DbType dbType = DbType.MSG;
        if (iMSdkContext.LIZIZ(dbType) && this.imSdkContext.LIZ(dbType)) {
            i = 1;
        } else if (this.imSdkContext.LIZIZ(dbType)) {
            i = 2;
        } else if (this.imSdkContext.LIZ(dbType)) {
            i = 3;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        map.put("thread_opt", StringBuilderCache.release(sb));
        map.put("split_db", Boolean.valueOf(getIMDBManager().o3()));
        Boolean bool = Boolean.TRUE;
        map.put("use_wcdb2", bool);
        map.put("fts_split", bool);
        return map;
    }

    public static String b4(RangeList rangeList) {
        if (rangeList != null) {
            return rangeList.toString();
        }
        return "[]";
    }

    public static String c4(Range range) {
        if (range != null) {
            return range.toString();
        }
        return "[]";
    }

    public final String i3(Throwable th) {
        String message;
        if (th == null || (message = th.getMessage()) == null) {
            return "";
        }
        return message;
    }

    public final void P3(String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_new_user_split_state";
        teaEventMonitorBuilder.LIZ(str, "stage");
        teaEventMonitorBuilder.LJFF();
    }

    public final void W3(String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_split_migrate_state";
        teaEventMonitorBuilder.LIZ(str, "stage");
        teaEventMonitorBuilder.LJFF();
    }

    public final String j3(Throwable th) {
        if (th != null) {
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 2000) {
                return stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            }
            return stackTraceString;
        }
        return "";
    }

    public final void U3(String str) {
        if (!((CopyOnWriteArraySet) this.b).contains(str)) {
            ((CopyOnWriteArraySet) this.b).add(str);
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_report_column_error";
            teaEventMonitorBuilder.LIZ(str, "column_name");
            teaEventMonitorBuilder.LJ(1.0f);
        }
    }

    public IMPerfMonitor(IMSdkContext context) {
        DbConstMonitorNeedStackConfig dbConstMonitorNeedStackConfig;
        super(context);
        this.b = new CopyOnWriteArraySet();
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            DbConstMonitorNeedStackConfig dbConstMonitorNeedStackConfig2 = new DbConstMonitorNeedStackConfig(true, CollectionsKt__CollectionsKt.arrayListOf("IMConversationCommonDao.getConversation(Long,Boolean,Boolean)", "IMConversationCommonDao.getConversation(String,Boolean,Boolean)"));
            aBSettingsManager.getClass();
            dbConstMonitorNeedStackConfig = (DbConstMonitorNeedStackConfig) ABSettingsManager.LIZLLL(context, "im_sdk_db_cost_event_need_stack_settings", dbConstMonitorNeedStackConfig2, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.rep1.IMPerfMonitor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        dbConstMonitorNeedStackConfig = dbConstMonitorNeedStackConfig == null ? new DbConstMonitorNeedStackConfig() : dbConstMonitorNeedStackConfig;
        this.c = dbConstMonitorNeedStackConfig;
    }

    @Override // com.bytedance.im.core.report.IIMPerfMonitor
    public final void monitorBadgeCountInvalid(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_invalid_badge_count";
        teaEventMonitorBuilder.LIZ(conversation.getConversationId(), "conversation_id");
        teaEventMonitorBuilder.LIZ(String.valueOf(conversation.getReadIndex()), "read_index");
        teaEventMonitorBuilder.LIZ(String.valueOf(conversation.getLastMessageIndex()), "max_index");
        teaEventMonitorBuilder.LIZ(String.valueOf(conversation.getReadIndexV2()), "read_index_v2");
        teaEventMonitorBuilder.LIZ(String.valueOf(conversation.getMaxIndexV2()), "max_index_v2");
        teaEventMonitorBuilder.LIZIZ(h3());
        teaEventMonitorBuilder.LIZ(Integer.valueOf(conversation.getBadgeCount()), "badge_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(conversation.getReadBadgeCount()), "read_badge_count");
        teaEventMonitorBuilder.LIZLLL();
    }

    public final void p3(CmdNotCompleteInfo cmdNotCompleteInfo) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        String string;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_cmd_msg_received_not_complete";
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(cmdNotCompleteInfo.LIZ), "is_from_pull");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(cmdNotCompleteInfo.LIZIZ), "is_complete_before");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(cmdNotCompleteInfo.LIZJ), "is_complete_after");
        String str = cmdNotCompleteInfo.LIZLLL;
        String string2 = "";
        if (str == null) {
            str = "";
        }
        teaEventMonitorBuilder.LIZ(str, "cmd_msg_detail");
        Long l = cmdNotCompleteInfo.LJ;
        long jLongValue4 = -1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "next_cmd_version");
        Long l2 = cmdNotCompleteInfo.LJFF;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = -1;
        }
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue2), "local_cmd_version");
        Long l3 = cmdNotCompleteInfo.LJI;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        } else {
            jLongValue3 = -1;
        }
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue3), "request_cmd_version");
        Long l4 = cmdNotCompleteInfo.LJII;
        if (l4 != null) {
            jLongValue4 = l4.longValue();
        }
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue4), "pushed_cmd_version");
        String str2 = cmdNotCompleteInfo.LJIIIIZZ;
        if (str2 == null) {
            str2 = "";
        }
        teaEventMonitorBuilder.LIZ(str2, "request_log_id");
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfo = cmdNotCompleteInfo.LJIIIZ;
        if (checkCmdReceivedCompleteInfo == null) {
            string = "";
        } else {
            string = checkCmdReceivedCompleteInfo.toString();
        }
        teaEventMonitorBuilder.LIZ(string, "complete_info_before");
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfo2 = cmdNotCompleteInfo.LJIIJ;
        if (checkCmdReceivedCompleteInfo2 != null) {
            string2 = checkCmdReceivedCompleteInfo2.toString();
        }
        teaEventMonitorBuilder.LIZ(string2, "complete_info_after");
        teaEventMonitorBuilder.LJFF();
    }

    public final void A3(long j, String str) {
        B3(j, str, null);
    }

    @Override // com.bytedance.im.core.report.IIMPerfMonitor
    public final void monitorInterceptInsertConv(Throwable th, String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_intercept_insert_conv";
        teaEventMonitorBuilder.LIZ(j3(th), "error_stack");
        teaEventMonitorBuilder.LIZ(str, "fail_reason");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void K3(int i, RecentLinkConfig recentLinkConfig) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_link_mode_migrate";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "to_link_mode");
        teaEventMonitorBuilder.LIZ(Long.valueOf(recentLinkConfig.baseIndexV2), "base_index_v2");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(recentLinkConfig.fallbackStrategy), "fallback_strategy");
        teaEventMonitorBuilder.LIZLLL();
    }

    @Override // com.bytedance.im.core.report.IIMPerfMonitor
    public final void monitorDBDowngrade(int i, int i2) {
        if (!this.a) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_db_downgrade";
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "old_version");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "new_version");
            teaEventMonitorBuilder.LIZLLL();
        }
        this.a = true;
    }

    @Override // com.bytedance.im.core.report.IIMPerfMonitor
    public final void monitorLocalExtError(String str, Throwable th) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_local_ext_err";
        teaEventMonitorBuilder.LIZ(i3(th), "error_msg");
        teaEventMonitorBuilder.LIZ(j3(th), "error_stack");
        if (str == null) {
            teaEventMonitorBuilder.LIZ("none", "local_ext");
        } else {
            teaEventMonitorBuilder.LIZ(str, "local_ext");
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void n3(int i, String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_check_deleted_conv";
        if (str.length() > 2000) {
            str = str.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
        teaEventMonitorBuilder.LIZ(str, "error_conv_ids");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "conv_count");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void v3(int i, List<JSONObject> list) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_conv_leak";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "leak_count");
        teaEventMonitorBuilder.LIZIZ(h3());
        teaEventMonitorBuilder.LIZ(list, "leak_conv_list");
        String str = ProfileManager.VERSION;
        teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "check_handler_version");
        if (!getSPUtils().w1()) {
            str = "0";
        }
        teaEventMonitorBuilder.LIZ(str, "is_db_encrypt");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void y3(String str, String str2) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_db_delete_times";
        if (str == null) {
            str = "db name is null";
        }
        teaEventMonitorBuilder.LIZ(str, "db_name");
        teaEventMonitorBuilder.LIZIZ(h3());
        teaEventMonitorBuilder.LIZ(str2, "delete_reason");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void V3(int i, Throwable th) {
        String message;
        try {
            if (th.getMessage() != null) {
                message = th.getMessage();
            } else {
                message = "";
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 2000) {
                stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_save_msg_error";
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "msg_source");
            teaEventMonitorBuilder.LIZ(message, "error_msg");
            teaEventMonitorBuilder.LIZ(stackTraceString, "error_stack");
            teaEventMonitorBuilder.LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorSaveMsgError", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.im.core.report.IIMPerfMonitor
    public final void s0(long j, String str) {
        if (getDebugConfigUtils().isDebug()) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_label_perf_cost";
            teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost_time");
            teaEventMonitorBuilder.LIZ(str, "tag");
            teaEventMonitorBuilder.LJ(1.0f);
            return;
        }
        if (!IMMonitor.LIZIZ(this.imSdkContext, "im_sdk_label_perf_cost", 0.01f)) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder2.LIZ = "im_sdk_label_perf_cost";
        teaEventMonitorBuilder2.LIZ(Long.valueOf(j), "cost_time");
        teaEventMonitorBuilder2.LIZ(str, "tag");
        teaEventMonitorBuilder2.LJFF();
    }

    public final void a4(Throwable th, DbType dbType) {
        String message;
        Pair<Long, Long> pair;
        long jLongValue;
        boolean z = true;
        try {
            IMSdkContext iMSdkContext = this.imSdkContext;
            iMSdkContext.getClass();
            RepairManager repairManager = (RepairManager) iMSdkContext.LJIILJJIL(RepairManager.class);
            repairManager.a = true;
            SPUtils sPUtils = repairManager.getSPUtils();
            sPUtils.a.putLong(sPUtils.f4("last_db_open_error_time"), Long.valueOf(SystemClock.uptimeMillis()));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.rep1.IMPerfMonitor", "monitorWCDBErrorTimes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            if (th.getMessage() != null) {
                message = th.getMessage();
            } else {
                message = "";
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 2000) {
                stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            }
            boolean zO3 = getIMDBManager().o3();
            if (!zO3) {
                if (!getIMDBHelper().isEncrypt()) {
                    z = false;
                }
                pair = getIMDBHelper().getDBAndWalFileSize();
            } else {
                kotlin.Pair<Long, Long> pairG3 = getIMDBManager().g3();
                pair = new Pair<>(pairG3.getFirst(), pairG3.getSecond());
            }
            Long l = (Long) pair.first;
            if (l.longValue() < 0) {
                l = 0L;
            }
            Long l2 = (Long) pair.second;
            if (l2.longValue() < 0) {
                l2 = 0L;
            }
            if (!zO3) {
                jLongValue = getIMDBHelper().getFreeSpaceMayEncrypted().longValue();
            } else {
                jLongValue = getIMDBManager().j3();
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_wcdb_error_times";
            teaEventMonitorBuilder.LIZ(message, "error_msg");
            teaEventMonitorBuilder.LIZ(stackTraceString, "error_stack");
            teaEventMonitorBuilder.LIZ(l, "db_size");
            teaEventMonitorBuilder.LIZ(l2, "wal_size");
            teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "free_space");
            teaEventMonitorBuilder.LIZIZ(h3());
            teaEventMonitorBuilder.LIZ(Long.valueOf(getSPUtils().s3(Boolean.TRUE) + 1), "db_error_count");
            teaEventMonitorBuilder.LIZ(dbType.name(), "db_name");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "encrypted");
            if (th instanceof WCDBException) {
                WCDBException wCDBException = (WCDBException) th;
                WCDBException.Code code = wCDBException.code;
                if (code != null) {
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(code.value()), "wcdb_error_code");
                }
                WCDBException.Level level = wCDBException.level;
                if (level != null) {
                    teaEventMonitorBuilder.LIZ(level.toString(), "wcdb_error_level");
                }
                teaEventMonitorBuilder.LIZ(wCDBException.toStringForLog(), "wcdb_error_msg");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(wCDBException.extendCode().value()), "extend_error_code");
            }
            teaEventMonitorBuilder.LJ(1.0f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorWCDBErrorTimes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void e4(String str, String str2, Map map) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((HashMap) map).put(str, str2);
        }
    }

    public final void d4(Long l, Long l2, String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_new_msg_notify_intercept";
        teaEventMonitorBuilder.LIZ(str, "log_id");
        teaEventMonitorBuilder.LIZ(l2, "uid");
        teaEventMonitorBuilder.LIZ(l, "to_user_id");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    @Override // com.bytedance.im.core.report.IIMPerfMonitor
    public final void l0(String str, String str2, String str3) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_token_same_after_switch";
        teaEventMonitorBuilder.LIZ(str, "token_pre");
        teaEventMonitorBuilder.LIZ(str2, "token_in_sp");
        teaEventMonitorBuilder.LIZ(str3, "token_in_xtt");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void G3(int i, String str, String str2) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_error_conv";
        if (str.length() > 2000) {
            str = str.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
        teaEventMonitorBuilder.LIZ(str, "error_conv_ids");
        if (str2.length() > 2000) {
            str2 = str2.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
        teaEventMonitorBuilder.LIZ(str2, "error_msg_ids");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "conv_count");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void l3(String str, String str2, boolean z) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "c2b_im_message_hide";
        teaEventMonitorBuilder.LIZ(str, "conversation_id");
        teaEventMonitorBuilder.LIZ(str2, "to_user_id");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "is_success");
        teaEventMonitorBuilder.LJFF();
    }

    public final void m3(String str, String str2, boolean z) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "c2b_im_authorized";
        teaEventMonitorBuilder.LIZ(str, "conversation_id");
        teaEventMonitorBuilder.LIZ(str2, "to_user_id");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "is_success");
        teaEventMonitorBuilder.LJFF();
    }

    public final void o3(long j, long j2, String str) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_check_min_index_diff";
        teaEventMonitorBuilder.LIZ(str, "conversation_id");
        teaEventMonitorBuilder.LIZ(String.valueOf(j), "remote_min_index");
        teaEventMonitorBuilder.LIZ(String.valueOf(j2), "local_min_index");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void x3(long j, Throwable th, boolean z) {
        String str;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_db_conv_rebuild";
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        teaEventMonitorBuilder.LIZ(str, "is_success");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost_time");
        teaEventMonitorBuilder.LIZ(i3(th), "error_msg");
        teaEventMonitorBuilder.LIZ(j3(th), "error_stack");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void H3(int i, Exception exc, boolean z) {
        String str;
        if (exc instanceof IllegalStateException) {
            String strI3 = i3(exc);
            if (strI3.startsWith("Required field")) {
                String strJ3 = j3(exc);
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_pb_decode_error";
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "imcmd");
                teaEventMonitorBuilder.LIZ(strI3, "error_msg");
                teaEventMonitorBuilder.LIZ(strJ3, "error_stack");
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                teaEventMonitorBuilder.LIZ(str, "is_ws");
                teaEventMonitorBuilder.LJ(1.0f);
            }
        }
    }

    public final void u3(String str, String str2, boolean z) {
        String str3;
        if (IMMonitor.LIZIZ(this.imSdkContext, "im_sdk_conv_info_response", 0.01f)) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_conv_info_response";
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            teaEventMonitorBuilder.LIZ(str3, "is_success");
            if (str == null) {
                str = "";
            }
            teaEventMonitorBuilder.LIZ(str, "log_id");
            teaEventMonitorBuilder.LIZ(str2, "type");
            teaEventMonitorBuilder.LIZ(-3, "update_type");
            teaEventMonitorBuilder.LIZ(-3, "update_user_info_reason");
            teaEventMonitorBuilder.LIZ("null", "from");
            teaEventMonitorBuilder.LJFF();
        }
    }

    public final void B3(final long j, final String str, final Map map) {
        final Exception exc;
        boolean z;
        String str2;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        long millis = TimeUnit.SECONDS.toMillis(10L);
        aBSettingsManager.getClass();
        if (j >= ABSettingsManager.LIZJ(context, "im_sdk_slow_db_op_cost_limit", millis)) {
            boolean zO3 = getIMDBManager().o3();
            if (!zO3 && !getIMDBHelper().isEncrypt()) {
                z = false;
            } else {
                z = true;
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_db_op_cost_slow";
            if (str != null) {
                str2 = str;
            } else {
                str2 = "unknown";
            }
            teaEventMonitorBuilder.LIZ(str2, "tag");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j), "cost_time");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "encrypted");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(zO3), "split_db");
            teaEventMonitorBuilder.LIZ(Boolean.TRUE, "use_wcdb2");
            teaEventMonitorBuilder.LIZ(j3(new RuntimeException()), "error_stack");
            teaEventMonitorBuilder.LJFF();
        }
        if (IMMonitor.LIZIZ(this.imSdkContext, "im_sdk_db_op_cost", 0.005f)) {
            if (this.c.LIZ()) {
                exc = new Exception();
            } else {
                exc = null;
            }
            execute("monitorDBOpCost", new ITaskRunnable() { // from class: X.14ns
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean z2;
                    String str3;
                    String stackTraceString;
                    IMPerfMonitor iMPerfMonitor = this.a;
                    Exception exc2 = exc;
                    String str4 = str;
                    long j2 = j;
                    Map map2 = map;
                    if (!iMPerfMonitor.getIMDBManager().o3() && !iMPerfMonitor.getIMDBHelper().isEncrypt()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    String string = "";
                    if (ThreadUtils.LIZIZ()) {
                        stackTraceString = Log.getStackTraceString(new Throwable());
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                        stackTraceString = "";
                    }
                    if (iMPerfMonitor.c.LIZ()) {
                        if (str4 != null && !str4.isEmpty()) {
                            Iterator<String> it = iMPerfMonitor.c.LIZJ().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (str4.startsWith(it.next())) {
                                    StackTraceElement[] stackTrace = exc2.getStackTrace();
                                    StringBuilder sb = new StringBuilder();
                                    for (StackTraceElement stackTraceElement : stackTrace) {
                                        String className = stackTraceElement.getClassName();
                                        if (!className.startsWith("com.bytedance.im.core")) {
                                            break;
                                        }
                                        sb.append(className);
                                        sb.append("\n");
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                        stackTraceString = string;
                    }
                    TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                    teaEventMonitorBuilder2.LIZ = "im_sdk_db_op_cost";
                    if (str4 == null) {
                        str4 = "unknown";
                    }
                    teaEventMonitorBuilder2.LIZ(str4, "tag");
                    teaEventMonitorBuilder2.LIZ(Long.valueOf(j2), "cost_time");
                    teaEventMonitorBuilder2.LIZ(Boolean.valueOf(z2), "encrypted");
                    teaEventMonitorBuilder2.LIZ(str3, "db_in_main");
                    teaEventMonitorBuilder2.LIZ(stackTraceString, "error_stack");
                    teaEventMonitorBuilder2.LIZIZ(iMPerfMonitor.h3());
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            teaEventMonitorBuilder2.LIZ(entry.getValue(), (String) entry.getKey());
                        }
                    }
                    teaEventMonitorBuilder2.LJFF();
                    return null;
                }
            });
        }
    }

    public final void S3(String str, LeakMsgRepairInfo leakMsgRepairInfo, boolean z) {
        Object obj;
        int i;
        Object obj2;
        String string;
        String str2 = "0";
        if (!IMMonitor.LIZIZ(this.imSdkContext, "im_sdk_repair_msg_by_v2", 1.0f)) {
            return;
        }
        try {
            if (z) {
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_repair_msg_by_v2";
                teaEventMonitorBuilder.LIZ(str, "conversation_id");
                teaEventMonitorBuilder.LIZ(leakMsgRepairInfo.LIZ, UserBox.TYPE);
                teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "is_time_out");
                teaEventMonitorBuilder.LJ(1.0f);
                return;
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder2.LIZ = "im_sdk_repair_msg_by_v2";
            teaEventMonitorBuilder2.LIZ(str, "conversation_id");
            teaEventMonitorBuilder2.LIZ(leakMsgRepairInfo.LIZ, UserBox.TYPE);
            teaEventMonitorBuilder2.LIZ("0", "is_time_out");
            teaEventMonitorBuilder2.LIZIZ(h3());
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJ), "total_cost");
            if (!leakMsgRepairInfo.LJFF) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            teaEventMonitorBuilder2.LIZ(obj, "is_success");
            if (getIMClient().getBridge().isNetAvailable()) {
                i = 1;
            } else {
                i = 0;
            }
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(i), "is_net_available");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LIZJ), "origin_repaired");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LIZLLL), "result_repaired");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJI), "range_step");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJII), "range_leak");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJIIIIZZ), "range_leak_merge");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJIIIZ), "range_before");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJIIJ), "range_after");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJIIJJI), "range_await");
            if (!leakMsgRepairInfo.LJIILIIL) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            teaEventMonitorBuilder2.LIZ(obj2, "range_net");
            teaEventMonitorBuilder2.LIZ(leakMsgRepairInfo.LJIIL, "range_net_info");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJIILJJIL), "db_step");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJIILL), "max_index");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJIILLIIL), "base_index");
            teaEventMonitorBuilder2.LIZ(c4(leakMsgRepairInfo.LJIJ), "db_origin_range");
            if (leakMsgRepairInfo.LJIIZILJ) {
                str2 = ProfileManager.VERSION;
            }
            teaEventMonitorBuilder2.LIZ(str2, "db_range_invalid");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJIJI), "db_older_step");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJIJJ), "db_older_start_index");
            List<Long> list = leakMsgRepairInfo.LJIJJLI;
            String string2 = "[]";
            if (list == null) {
                string = "[]";
            } else {
                string = list.toString();
            }
            teaEventMonitorBuilder2.LIZ(string, "db_older_leak_list");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJIL), "db_older_leak_range_list");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJ), "db_older_before");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJI), "db_older_after");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJJIFFI), "db_older_await");
            teaEventMonitorBuilder2.LIZ(leakMsgRepairInfo.LJJII, "db_older_net_info");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJJIJ), "db_newer_step");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJJIJIIJI), "db_newer_start_index");
            List<Long> list2 = leakMsgRepairInfo.LJJIJIIJIL;
            if (list2 != null) {
                string2 = list2.toString();
            }
            teaEventMonitorBuilder2.LIZ(string2, "db_newer_leak_list");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJIJIL), "db_newer_leak_range_list");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJIJL), "db_newer_before");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJIJLIJ), "db_newer_after");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJJIL), "db_newer_await");
            teaEventMonitorBuilder2.LIZ(leakMsgRepairInfo.LJJIZ, "db_newer_net_info");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJJIII), "db_base_step");
            teaEventMonitorBuilder2.LIZ(Long.valueOf(leakMsgRepairInfo.LJJIIJ), "db_base_start_index");
            teaEventMonitorBuilder2.LIZ(0L, "db_base_received_min_index");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJIIZ), "db_base_before");
            teaEventMonitorBuilder2.LIZ(b4(leakMsgRepairInfo.LJJIIZI), "db_base_after");
            LeakMsgRepairToOldInfo leakMsgRepairToOldInfo = leakMsgRepairInfo.LJJIIJZLJL;
            if (leakMsgRepairToOldInfo != null) {
                teaEventMonitorBuilder2.LIZ(leakMsgRepairToOldInfo.toString(), "db_base_net_info");
                teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJJIIJZLJL.LIZLLL), "db_base_pull_times");
                teaEventMonitorBuilder2.LIZ(Integer.valueOf(leakMsgRepairInfo.LJJIIJZLJL.LJI), "db_base_leak_count");
            }
            teaEventMonitorBuilder2.LJFF();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorRepairLeakMsg", "java/lang/Exception", ProfileManager.VERSION);
            loge("monitorRepairLeakMsg", e);
        }
    }

    public final void g3(int i, int i2, Map map, boolean z) {
        for (String str : map.keySet()) {
            t3(str, i, i2, (MessageBody) map.get(str), z);
        }
    }

    public final void F3(Throwable th, boolean z, boolean z2, boolean z3) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_db_upgrade";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "status");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z2), "encrypted");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z3), "split_db");
        if (th != null) {
            teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
            teaEventMonitorBuilder.LIZ(j3(th), "error_stack");
        }
        if (z) {
            teaEventMonitorBuilder.LJ(0.001f);
        } else {
            teaEventMonitorBuilder.LJFF();
        }
    }

    public final void Z3(long j, String str, boolean z, boolean z2) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorUnreadCountLogicCost opt:");
        sb.append(z);
        sb.append(",totalCost:");
        sb.append(j);
        sb.append(",oldLogic:");
        sb.append(z2);
        logi(StringBuilderCache.release(sb));
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_conv_unread_local";
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "is_success");
        if (z2) {
            str2 = "0";
        }
        teaEventMonitorBuilder.LIZ(str2, "tag");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "total_cost");
        teaEventMonitorBuilder.LIZ(str, "type");
        teaEventMonitorBuilder.LJ(0.1f);
    }

    public final void q3(long j, String str, String str2, String str3) {
        boolean z;
        if (IMMonitor.LJFF(this.imSdkContext, "im_db_sql_busy")) {
            return;
        }
        if (!getIMDBManager().o3() && !getIMDBHelper().isEncrypt()) {
            z = false;
        } else {
            z = true;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_db_sql_busy";
        teaEventMonitorBuilder.LIZ(str, "tag");
        teaEventMonitorBuilder.LIZ(str3, "error_msg");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "database_tag");
        teaEventMonitorBuilder.LIZ(str2, "database_path");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "encrypted");
        teaEventMonitorBuilder.LIZIZ(h3());
        teaEventMonitorBuilder.LJFF();
    }

    public final void s3(int i, long j, String str, boolean z) {
        int i2;
        try {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "sync_conv_ext_cmd_result";
            teaEventMonitorBuilder.LIZ(str, "conv_id");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "command_type");
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "is_success");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j), "server_msg_id");
            teaEventMonitorBuilder.LJ(1.0f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorConvInfoCmdUpdate", "java/lang/Exception", ProfileManager.VERSION);
            loge("monitorConvInfoCmdUpdate", e);
        }
    }

    public final void w3(boolean z, boolean z2, long j, IMError iMError) {
        Object obj;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_conversation_box";
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "is_success");
        if (!z2) {
            str = "0";
        }
        teaEventMonitorBuilder.LIZ(str, "is_add");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "total_cost");
        if (!z && iMError != null) {
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iMError.getCode()), "error_code");
            teaEventMonitorBuilder.LIZ(iMError.getLogId(), "log_id");
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void C3(String str, String str2, Map map, String str3, boolean z) {
        D3(str, str2, z, false, str3, false, map);
    }

    public final void L3(boolean z, Throwable th, long j, String str, Context context) {
        String str2;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_login_logout_err";
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        teaEventMonitorBuilder.LIZ(str2, "is_login");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "init_time");
        String name = "null";
        if (str == null) {
            str = "null";
        }
        teaEventMonitorBuilder.LIZ(str, "raw_ctx");
        if (context != null) {
            name = context.getClass().getName();
        }
        teaEventMonitorBuilder.LIZ(name, "app_ctx");
        teaEventMonitorBuilder.LIZ(i3(th), "error_msg");
        teaEventMonitorBuilder.LIZ(j3(th), "error_stack");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void t3(String str, int i, int i2, MessageBody messageBody, boolean z) {
        try {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "sync_conv_ext_result";
            teaEventMonitorBuilder.LIZ(str, "conv_id");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "result");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "error_code");
            teaEventMonitorBuilder.LIZ(messageBody.server_message_id, "server_msg_id");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(getCommandMessageHandler().o3(messageBody)), "update_type");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "from_init");
            teaEventMonitorBuilder.LJ(1.0f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorConvInfoListUpdate", "java/lang/Exception", ProfileManager.VERSION);
            loge("monitorConvInfoUpdate", e);
        }
    }

    public final void N3(final int i, final long j, final LeakMsgPreContinueInfo leakMsgPreContinueInfo, final String str, final boolean z, final boolean z2) {
        execute2("IMPerfMonitor_monitorMsgInit", new ITaskRunnable() { // from class: X.14nw
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                Object obj;
                Object obj2;
                Object obj3;
                Double dValueOf;
                Object obj4;
                Object obj5;
                IMPerfMonitor iMPerfMonitor = this.a;
                String str2 = str;
                boolean z3 = z;
                long j2 = j;
                LeakMsgPreContinueInfo leakMsgPreContinueInfo2 = leakMsgPreContinueInfo;
                int i2 = i;
                boolean z4 = z2;
                iMPerfMonitor.getClass();
                try {
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_init_msg_list";
                    teaEventMonitorBuilder.LIZ(str2, "conversation_id");
                    teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
                    String str3 = "0";
                    if (!z3) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    teaEventMonitorBuilder.LIZ(obj, "use_msg_flag");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "duration");
                    if (leakMsgPreContinueInfo2 != null) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    teaEventMonitorBuilder.LIZ(obj2, "is_from_location");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "total_msg_count");
                    if (!z4) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    teaEventMonitorBuilder.LIZ(obj3, "is_stranger");
                    if (leakMsgPreContinueInfo2 != null) {
                        int i3 = leakMsgPreContinueInfo2.c;
                        if (i3 <= 0) {
                            dValueOf = null;
                        } else {
                            dValueOf = Double.valueOf(leakMsgPreContinueInfo2.d / i3);
                        }
                        if (iMPerfMonitor.getSPUtils().F3(str2) <= 0) {
                            obj4 = "0";
                        } else {
                            obj4 = ProfileManager.VERSION;
                        }
                        teaEventMonitorBuilder.LIZ(obj4, "delete_before");
                        teaEventMonitorBuilder.LIZ(String.valueOf(leakMsgPreContinueInfo2.b), "step");
                        if (!leakMsgPreContinueInfo2.a) {
                            obj5 = "0";
                        } else {
                            obj5 = ProfileManager.VERSION;
                        }
                        teaEventMonitorBuilder.LIZ(obj5, "is_full_continue");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(leakMsgPreContinueInfo2.c), "origin_size");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(leakMsgPreContinueInfo2.d), "continue_size");
                        teaEventMonitorBuilder.LIZ(Long.valueOf(leakMsgPreContinueInfo2.e), "max_index");
                        teaEventMonitorBuilder.LIZ(Long.valueOf(leakMsgPreContinueInfo2.f), "base_index");
                        teaEventMonitorBuilder.LIZ(0, "leak_size");
                        teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(leakMsgPreContinueInfo2.l), "margin_size");
                        teaEventMonitorBuilder.LIZ(IMPerfMonitor.c4(leakMsgPreContinueInfo2.g), "index_range");
                        teaEventMonitorBuilder.LIZ(IMPerfMonitor.c4(leakMsgPreContinueInfo2.h), "leak_range");
                        teaEventMonitorBuilder.LIZ(IMPerfMonitor.c4(null), "continue_range");
                        teaEventMonitorBuilder.LIZ(IMPerfMonitor.b4(leakMsgPreContinueInfo2.i), "repaired_before");
                        teaEventMonitorBuilder.LIZ(IMPerfMonitor.b4(leakMsgPreContinueInfo2.j), "repaired_after");
                        teaEventMonitorBuilder.LIZ(Long.valueOf(leakMsgPreContinueInfo2.k), "continue_cost");
                        if (dValueOf != null) {
                            teaEventMonitorBuilder.LIZ(dValueOf, "continue_ratio");
                        }
                        if (leakMsgPreContinueInfo2.f7860m) {
                            str3 = ProfileManager.VERSION;
                        }
                        teaEventMonitorBuilder.LIZ(str3, "all_msg_fail");
                    }
                    teaEventMonitorBuilder.LJ(1.0f);
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "lambda$monitorMsgInit$1", "java/lang/Exception", ProfileManager.VERSION);
                    iMPerfMonitor.loge("monitorMsgInit", e);
                    return null;
                }
            }
        }, getExecutorFactory().I0());
    }

    public final void M3(int i, String str, String str2, long j, long j2, int i2) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "conv_member_count_error";
        teaEventMonitorBuilder.LIZ(str, "conv_id");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "local_member_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "remote_member_count");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "local_member_version");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "server_member_version");
        teaEventMonitorBuilder.LIZ(str2, "sync_scene");
        teaEventMonitorBuilder.LJFF();
    }

    public final void O3(String str, long j, long j2, int i, String str2, MessageBody messageBody) {
        String str3;
        Map<String, String> map;
        if (messageBody != null && (map = messageBody.ext) != null && map.containsKey("s:client_message_id") && !TextUtils.isEmpty(map.get("s:client_message_id"))) {
            str3 = map.get("s:client_message_id");
        } else {
            str3 = "";
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_new_notify_discontinuous";
        teaEventMonitorBuilder.LIZ(str, "log_id");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "local_version");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "current_version");
        teaEventMonitorBuilder.LIZ(String.valueOf(i), "type");
        teaEventMonitorBuilder.LIZ(str2, MiPushCommandMessage.KEY_REASON);
        teaEventMonitorBuilder.LIZ(str3, "msg_uuid");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void T3(String str, boolean z, int i, int i2, IMError iMError, long j) {
        Object obj;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_repair_get";
        teaEventMonitorBuilder.LIZ(str, "conversation_id");
        teaEventMonitorBuilder.LIZIZ(h3());
        String str2 = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "status");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "count_before");
        teaEventMonitorBuilder.LIZ(Long.valueOf(System.currentTimeMillis() - j), "leak_repair_duration");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "count_after");
        teaEventMonitorBuilder.LIZ(1, "repair_scene");
        if (i2 >= i) {
            str2 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(str2, "count_ok");
        if (iMError != null) {
            teaEventMonitorBuilder.LIZ(iMError.getLogId(), "log_id");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iMError.getCode()), "error_code");
            teaEventMonitorBuilder.LIZ(iMError.getStatusMsg(), "error_msg");
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void z3(String str, boolean z, int i, Throwable th, String str2, DbType dbType) {
        boolean z2;
        String strI3;
        long jLongValue;
        boolean zO3 = getIMDBManager().o3();
        if (!zO3 && !getIMDBHelper().isEncrypt()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            getRepairManager().j3(null);
            if (IMMonitor.LIZIZ(this.imSdkContext, "im_sdk_db_op", 0.002f)) {
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_db_op";
                teaEventMonitorBuilder.LIZ(str, "tag");
                teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "is_success");
                teaEventMonitorBuilder.LIZ(Long.valueOf(this.imSdkContext.LJII().getFirstInstallAppTime()), "first_install_time");
                teaEventMonitorBuilder.LIZ(Boolean.valueOf(z2), "encrypted");
                teaEventMonitorBuilder.LIZ(dbType.name(), "db_name");
                teaEventMonitorBuilder.LIZIZ(h3());
                teaEventMonitorBuilder.LJFF();
                return;
            }
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder2.LIZ = "im_sdk_db_op";
        teaEventMonitorBuilder2.LIZ(str, "tag");
        teaEventMonitorBuilder2.LIZ("0", "is_success");
        teaEventMonitorBuilder2.LIZ(Long.valueOf(this.imSdkContext.LJII().getFirstInstallAppTime()), "first_install_time");
        teaEventMonitorBuilder2.LIZ(Boolean.valueOf(z2), "encrypted");
        teaEventMonitorBuilder2.LIZ(String.valueOf(i), "fail_reason");
        teaEventMonitorBuilder2.LIZ(dbType.name(), "db_name");
        teaEventMonitorBuilder2.LIZIZ(h3());
        if (th != null) {
            teaEventMonitorBuilder2.LIZIZ(IMPerfMonitorUtils.LIZ(th));
            strI3 = i3(th);
            if (TextUtils.isEmpty(strI3)) {
                return;
            } else {
                teaEventMonitorBuilder2.LIZ(strI3, "error_msg");
            }
        } else {
            strI3 = null;
        }
        if (str2 != null && !str2.isEmpty()) {
            teaEventMonitorBuilder2.LIZ(str2, MiPushMessage.KEY_CONTENT);
        }
        try {
            if (zO3) {
                jLongValue = getIMDBManager().j3();
            } else {
                jLongValue = getIMDBHelper().getFreeSpaceMayEncrypted().longValue();
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.rep1.IMPerfMonitor", "monitorDBOp", "java/lang/Throwable", ProfileManager.VERSION);
            jLongValue = -1;
        }
        teaEventMonitorBuilder2.LIZ(Long.valueOf(jLongValue), "free_space");
        if (th instanceof WCDBException) {
            WCDBException wCDBException = (WCDBException) th;
            WCDBException.Code code = wCDBException.code;
            if (code != null) {
                teaEventMonitorBuilder2.LIZ(Integer.valueOf(code.value()), "wcdb_error_code");
            } else {
                teaEventMonitorBuilder2.LIZ(-2, "wcdb_error_code");
            }
            teaEventMonitorBuilder2.LIZ(wCDBException.toStringForLog(), "wcdb_error_msg");
            teaEventMonitorBuilder2.LIZ(Integer.valueOf(wCDBException.extendCode().value()), "extend_error_code");
        }
        if (i == 1) {
            getRepairManager().j3(strI3);
        }
        SPUtils sPUtils = getSPUtils();
        long jH3 = sPUtils.H3() + 1;
        sPUtils.a.putLong(sPUtils.f4("im_sdk_db_op_times"), Long.valueOf(jH3));
        if (i == 1) {
            teaEventMonitorBuilder2.LIZ(Long.valueOf(jH3), "hit_count");
        }
        teaEventMonitorBuilder2.LJFF();
    }

    public final void D3(String str, String str2, boolean z, boolean z2, String str3, boolean z3, Map map) {
        long j;
        boolean z4 = true;
        if (!z3) {
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            ABSettingsManager.LIZ.getClass();
            if (ABSettingsManager.LIZIZ(context, "im_perf_et_pre_sampling", 0, false) != 0 && IMMonitor.LJFF(this.imSdkContext, "im_sdk_db_op_status")) {
                logi("Skipped by pre-sampling");
                return;
            }
        }
        try {
            this.imSdkContext.LJII().getFirstInstallAppTime();
            j = 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.rep1.IMPerfMonitor", "monitorDBOpStatus", "java/lang/Exception", ProfileManager.VERSION);
            j = -1;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_db_op_status";
        teaEventMonitorBuilder.LIZ(str, "operation");
        teaEventMonitorBuilder.LIZ(str2, "status");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "first_install_time");
        if (!z2 && !z) {
            z4 = false;
        }
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z4), "encrypted");
        teaEventMonitorBuilder.LIZ(str3, "detail");
        teaEventMonitorBuilder.LIZIZ(h3());
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                teaEventMonitorBuilder.LIZ(entry.getValue(), (String) entry.getKey());
            }
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void E3(final String str, final long j, final long j2, final long j3, final DbType dbType, final DbAction dbAction, final boolean z) {
        if (getOptions().debuggable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DbTask [");
            sb.append(str);
            sb.append("] total:");
            sb.append(j3);
            sb.append(" wait:");
            sb.append(j);
            sb.append(" cost:");
            sb.append(j2);
            sb.append(" sync:");
            sb.append(z);
            sb.append(" ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            logi(StringBuilderCache.release(sb));
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        Float fValueOf = Float.valueOf(0.001f);
        aBSettingsManager.getClass();
        if (IMMonitor.LIZIZ(context, "im_sdk_db_task_cost", ((Number) ABSettingsManager.LIZLLL(context, "im_sdk_db_task_sample_rate", fValueOf, true)).floatValue())) {
            final String name = ThreadMethodProxy.currentThread().getName();
            execute("monitorDBTaskCost", new ITaskRunnable() { // from class: X.14nu
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    boolean z2;
                    IMPerfMonitor iMPerfMonitor = this.a;
                    String str2 = str;
                    long j4 = j;
                    long j5 = j2;
                    long j6 = j3;
                    DbType dbType2 = dbType;
                    String str3 = name;
                    boolean z3 = z;
                    DbAction dbAction2 = dbAction;
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_db_task_cost";
                    teaEventMonitorBuilder.LIZ(str2, "task_name");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "wait_time");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "cost_time");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j6), "total_time");
                    teaEventMonitorBuilder.LIZ(dbType2.name(), "db_name");
                    teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
                    teaEventMonitorBuilder.LIZ(str3, "thread");
                    teaEventMonitorBuilder.LIZ(Boolean.valueOf(z3), "is_sync");
                    if (dbAction2 == DbAction.WRITE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    teaEventMonitorBuilder.LIZ(Boolean.valueOf(z2), "is_write");
                    teaEventMonitorBuilder.LJFF();
                    return null;
                }
            });
        }
        IMSdkContext context2 = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context2, "context");
        if (j3 >= ((Number) ABSettingsManager.LIZLLL(context2, "im_sdk_db_long_task_time", 2000L, true)).longValue()) {
            execute("monitorDBLongTask", new ITaskRunnable() { // from class: X.14nv
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMPerfMonitor iMPerfMonitor = this.a;
                    String str2 = str;
                    long j4 = j;
                    long j5 = j2;
                    long j6 = j3;
                    DbType dbType2 = dbType;
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_db_long_task";
                    teaEventMonitorBuilder.LIZ(str2, "task_name");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "wait_time");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "cost_time");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j6), "total_time");
                    teaEventMonitorBuilder.LIZ(dbType2.name(), "db_name");
                    teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
                    teaEventMonitorBuilder.LJFF();
                    return null;
                }
            });
        }
    }

    public final void k3(int i, String str, long j, String str2, long j2, int i2, String str3) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_cmd_resp_result";
        teaEventMonitorBuilder.LIZ(str, "type");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "expected_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "resp_count");
        teaEventMonitorBuilder.LIZ(str2, "index_string");
        teaEventMonitorBuilder.LIZ(str3, "log_id");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "server_next_index");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "local_index");
        boolean z = true;
        if (i == i2) {
            teaEventMonitorBuilder.LIZ(1, "check_result");
            teaEventMonitorBuilder.LJ(1.0E-4f);
        } else {
            teaEventMonitorBuilder.LIZ(0, "check_result");
            teaEventMonitorBuilder.LJFF();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitor cmd resp result is continue ");
        if (i != i2) {
            z = false;
        }
        sb.append(z);
        sb.append(" type ");
        sb.append(str);
        sb.append(" expected count ");
        sb.append(i);
        sb.append(" real count ");
        sb.append(i2);
        sb.append(" index string ");
        sb.append(str2);
        sb.append(" logId ");
        sb.append(str3);
        sb.append(" next index ");
        sb.append(j);
        sb.append(" localIndex ");
        sb.append(j2);
        logi(StringBuilderCache.release(sb));
    }

    public final void R3(int i, int i2, long j, String str, String str2, String str3, boolean z, boolean z2) throws NumberFormatException {
        String str4;
        Object obj;
        int i3;
        Map<String, String> ext;
        String str5;
        Conversation conversation = getConversationListModel().getConversation(str);
        HashMap map = new HashMap();
        if (conversation != null) {
            map.put("chat_type", String.valueOf(conversation.getConversationType()));
        }
        String str6 = "0";
        if (conversation == null || !conversation.isGroupChat() || conversation.getCoreInfo() == null || conversation.getCoreInfo().getExt() == null) {
            str4 = "0";
        } else {
            str4 = conversation.getCoreInfo().getExt().get("a:s_group_create_type");
            String str7 = conversation.getCoreInfo().getExt().get("a:s_group_category");
            String str8 = conversation.getCoreInfo().getExt().get("a:s_group_type");
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str5 = ext.get("a:s_group_member_limit")) != null && str5.length() != 0) {
                i3 = Integer.parseInt(str5);
            } else {
                i3 = 100;
            }
            e4("group_category", str7, map);
            e4("group_create_type_new", str8, map);
            e4("group_member_limit", String.valueOf(i3), map);
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "0";
        }
        map.put("group_create_type", str4);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "puller_check_msg_and";
        teaEventMonitorBuilder.LIZ(str, "conversation_id");
        teaEventMonitorBuilder.LIZ(str2, "leak_ids");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "pre_check_leak_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "leak_count");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "duration");
        teaEventMonitorBuilder.LIZ(1, "link_mode");
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "repaired_by_v2");
        if (z2) {
            str6 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(str6, "is_dup_check");
        teaEventMonitorBuilder.LIZ(map.get("group_create_type"), "group_create_type");
        teaEventMonitorBuilder.LIZ(map.get("chat_type"), "chat_type");
        teaEventMonitorBuilder.LIZIZ(h3());
        if (str3 != null) {
            teaEventMonitorBuilder.LIZ(str3, "index_v2_regulated_ids");
        }
        InterfaceC788040Uox exceptionMonitor = getHostUtils().getExceptionMonitor();
        if (exceptionMonitor != null) {
            teaEventMonitorBuilder.LIZJ(exceptionMonitor.LIZIZ());
        }
        for (Map.Entry entry : map.entrySet()) {
            teaEventMonitorBuilder.LIZ(entry.getValue(), (String) entry.getKey());
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void r3(int i, boolean z, long j, long j2, long j3, int i2, ConversationLoadMetrics conversationLoadMetrics, long j4) {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        boolean z2 = false;
        if (ABSettingsManager.LIZIZ(context, "im_perf_et_pre_sampling", 0, false) != 0) {
            z2 = true;
        }
        if (z2 && IMMonitor.LJFF(this.imSdkContext, "im_sdk_conv_async_local")) {
            logi("Skipped by pre-sampling");
            return;
        }
        long j5 = getIMClient().getOptions().initOptionsCost;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorConvAsyncLocal isPartition=");
        sb.append(true);
        sb.append(" convCount=");
        sb.append(i);
        sb.append(" isFirstInit=");
        sb.append(z);
        sb.append(" totalCost=");
        sb.append(j);
        sb.append(" dbCost=");
        sb.append(j2);
        sb.append(" partitionCost=");
        sb.append(j3);
        sb.append(" perConversationSize=");
        sb.append(i2);
        sb.append(" costFromColdBoot=");
        sb.append(j4);
        sb.append(" initOptionsCost=");
        sb.append(j5);
        logi(StringBuilderCache.release(sb));
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_conv_async_local";
        String str = ProfileManager.VERSION;
        teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "is_partition");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "conv_count");
        if (!z) {
            str = "0";
        }
        teaEventMonitorBuilder.LIZ(str, "is_first_init");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "total_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "db_cost");
        teaEventMonitorBuilder.LIZIZ(h3());
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "per_conversation_size");
        teaEventMonitorBuilder.LIZ(1, "enable_last_msg_opt");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "partition_cost");
        if (j4 > 0) {
            teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "init_cost");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "init_options_cost");
        }
        if (conversationLoadMetrics != null) {
            Map<String, Long> map = conversationLoadMetrics.LIZIZ;
            if (map != null) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (!concurrentHashMap.isEmpty()) {
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        teaEventMonitorBuilder.LIZ(entry.getValue(), (String) entry.getKey());
                    }
                }
            }
            Throwable th = conversationLoadMetrics.LIZJ;
            if (th != null) {
                teaEventMonitorBuilder.LIZ(i3(th), "error_msg");
                teaEventMonitorBuilder.LIZ(j3(th), "error_stack");
            }
            teaEventMonitorBuilder.LIZ(conversationLoadMetrics.LIZLLL, "from");
        }
        teaEventMonitorBuilder.LIZ(Integer.valueOf(getSPUtils().v3(1)), "im_init_v2_status");
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void X3(boolean z, int i, int i2, int i3, int i4, long j, long j2, String str, String str2) {
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_split_migrate_result";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "conversation_size");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "message_size");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "leak_conversation");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "leak_message");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "recent_version");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "recent_version_split");
        teaEventMonitorBuilder.LIZ(str, "recent_link_range");
        teaEventMonitorBuilder.LIZ(str2, "recent_link_range_split");
        if (z) {
            teaEventMonitorBuilder.LJFF();
        } else {
            teaEventMonitorBuilder.LJ(0.01f);
        }
    }

    public final void Q3(int i, int i2, boolean z, String str, long j, int i3, int i4, long j2, long j3, boolean z2, int i5, int i6) {
        Object obj;
        Object obj2;
        String string;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "puller_check_conv_and";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "leak_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "leak_count_group");
        String str2 = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "is_pre_check");
        teaEventMonitorBuilder.LIZ(1, "link_mode");
        if (!getIMClient().getOptions().adjustConversationCheck) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj2, "wait_del");
        WaitDelConversationManager waitDelConversationManager = getWaitDelConversationManager();
        waitDelConversationManager.getClass();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.wai", "gini1retcidlistr2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!CollectionUtils.LIZ(waitDelConversationManager.d)) {
            string = waitDelConversationManager.d.toString();
        } else {
            string = "";
        }
        teaEventMonitorBuilder.LIZ(string, "del_list");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "tag");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "page_size");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "req_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "time_consuming_cost");
        if (z2) {
            str2 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(str2, "is_init_in_2_day");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i5), "conv_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i6), "inbox_type");
        teaEventMonitorBuilder.LIZIZ(h3());
        InterfaceC788040Uox exceptionMonitor = getHostUtils().getExceptionMonitor();
        if (exceptionMonitor != null) {
            teaEventMonitorBuilder.LIZJ(exceptionMonitor.LIZIZ());
        }
        if (!z) {
            teaEventMonitorBuilder.LIZ(str, "conversation_id");
            teaEventMonitorBuilder.LIZ(String.valueOf(j), "leak_ids");
            getIMClient().getBusinessDepend().LIZIZ();
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void J3(boolean z, long j, int i, int i2, int i3, IMError iMError, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        String str;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_init_handler";
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        teaEventMonitorBuilder.LIZ(str, "is_success");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "total_cost");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "page_size");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "conv_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "total_msg_count");
        teaEventMonitorBuilder.LIZ(0, "is_async_save");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "response_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "build_request_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "save_msg_list_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "save_conversation_list_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j6), "save_msg_callback_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j7), "after_im_init_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j8), "sp_and_check_wait_time_cost");
        if (!z) {
            teaEventMonitorBuilder.LIZ(i3(iMError.getThrowable()), "error_msg");
            teaEventMonitorBuilder.LIZ(iMError.getLogId(), "log_id");
        }
        teaEventMonitorBuilder.LJ(1.0f);
    }

    public final void I3(boolean z, long j, int i, int i2, int i3, IMError iMError, long j2, long j3, long j4, long j5, int i4, boolean z2, boolean z3, boolean z4, String str, final boolean z5, final long j6, final long j7, final long j8, final long j9, final long j10, String str2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        final TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_init_handler";
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "is_success");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "total_cost");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "page_size");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "conv_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "total_msg_count");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "response_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "save_msg_list_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "save_conversation_list_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "after_im_init_time_cost");
        teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "use_new_init");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "inbox_type");
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj2, "response_is_null");
        if (!z3) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj3, "body_is_null");
        if (!z4) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj4, "message_by_init_is_null");
        teaEventMonitorBuilder.LIZ("0", "isMessageSlimming");
        if (!z5) {
            str3 = "0";
        }
        teaEventMonitorBuilder.LIZ(str3, "is_cut_off");
        teaEventMonitorBuilder.LIZ(str2, "from");
        teaEventMonitorBuilder.LIZIZ(h3());
        if (!z) {
            teaEventMonitorBuilder.LIZ(i3(iMError.getThrowable()), "error_msg");
            teaEventMonitorBuilder.LIZ(str, "error_desc");
        }
        teaEventMonitorBuilder.LIZ(iMError.getLogId(), "log_id");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(iMError.getCode()), "error_code");
        MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14o3
            @Override // java.lang.Runnable
            public final void run() {
                String str4;
                TeaEventMonitorBuilder teaEventMonitorBuilder2 = teaEventMonitorBuilder;
                boolean z6 = z5;
                long j11 = j6;
                long j12 = j7;
                long j13 = j8;
                long j14 = j9;
                long j15 = j10;
                if (z6) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                teaEventMonitorBuilder2.LIZ(str4, "is_cut_off");
                teaEventMonitorBuilder2.LIZ(Long.valueOf(j11), "real_duration");
                teaEventMonitorBuilder2.LIZ(Long.valueOf(j12), "total_duration");
                teaEventMonitorBuilder2.LIZ(Long.valueOf(j13), "real_conv_count");
                teaEventMonitorBuilder2.LIZ(Long.valueOf(j14), "real_total_msg_count");
                teaEventMonitorBuilder2.LIZ(Long.valueOf(j15), "start_time");
                teaEventMonitorBuilder2.LIZ(Long.valueOf(System.currentTimeMillis()), "end_time");
            }
        });
        teaEventMonitorBuilder.LJ(1.0f);
    }
}
