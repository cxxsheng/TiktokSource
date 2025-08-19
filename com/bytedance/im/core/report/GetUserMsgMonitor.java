package com.bytedance.im.core.report;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetUserMsgMonitor extends MultiInstanceBaseObject {

    /* renamed from: m, reason: collision with root package name */
    public static final Set<String> f7868m;
    public final String a;
    public int b;
    public long c;
    public long d;
    public long e;
    public final MonitorInfo f;
    public final MonitorInfo g;
    public final MonitorInfo h;
    public final MonitorInfo i;
    public final MonitorInfo j;
    public final MonitorInfoAll k;
    public final OneGetUserMsgMonitorInfo l;

    public static final class Companion {
    }

    static {
        new Companion();
        f7868m = SetsKt__SetsKt.mutableSetOf("puller_wakeup_pull", "puller_wakeup_pull_cmd", "puller_wakeup_pull_mark_read", "puller_wakeup_pull_consult", "puller_wakeup_pull_all");
    }

    public final void j3() {
        logi("onPageResponse()");
        this.e += SystemClock.uptimeMillis() - this.d;
        this.l.LIZJ = SystemClock.uptimeMillis() - this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserMsgMonitor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "GetUserMsgMonitor";
        this.f = new MonitorInfo(0, 0, 0L, 0L, 0L, 0, 0);
        this.g = new MonitorInfo(0, 0, 0L, 0L, 0L, 0, 0);
        this.h = new MonitorInfo(0, 0, 0L, 0L, 0L, 0, 0);
        this.i = new MonitorInfo(0, 0, 0L, 0L, 0L, 0, 0);
        this.j = new MonitorInfo(0, 0, 0L, 0L, 0L, 0, 0);
        this.k = new MonitorInfoAll(null, null, 0L);
        this.l = new OneGetUserMsgMonitorInfo(0L, false, 0L, 0, 0, 0, 0L, 0L);
    }

    public final void k3(int i) {
        logi("onStartRequest()");
        this.d = SystemClock.uptimeMillis();
        OneGetUserMsgMonitorInfo oneGetUserMsgMonitorInfo = this.l;
        oneGetUserMsgMonitorInfo.LIZ = 0L;
        oneGetUserMsgMonitorInfo.LIZIZ = false;
        oneGetUserMsgMonitorInfo.LIZJ = 0L;
        oneGetUserMsgMonitorInfo.LIZLLL = 0;
        oneGetUserMsgMonitorInfo.LJ = 0;
        oneGetUserMsgMonitorInfo.LJFF = 0;
        oneGetUserMsgMonitorInfo.LJI = 0L;
        oneGetUserMsgMonitorInfo.LJII = 0L;
        oneGetUserMsgMonitorInfo.LIZ = SystemClock.uptimeMillis();
        int i2 = this.b;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
        teaEventMonitorBuilder.LIZ = "puller_wakeup_pull_once_start";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "inbox_type");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), MiPushCommandMessage.KEY_REASON);
        teaEventMonitorBuilder.LIZLLL();
    }

    public final void i3(int i, long j, boolean z) {
        String str;
        OneGetUserMsgMonitorInfo oneGetUserMsgMonitorInfo = this.l;
        oneGetUserMsgMonitorInfo.LIZIZ = z;
        if (oneGetUserMsgMonitorInfo.LIZ > 0) {
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            boolean z2 = oneGetUserMsgMonitorInfo.LIZIZ;
            int i2 = this.b;
            long jUptimeMillis = SystemClock.uptimeMillis() - oneGetUserMsgMonitorInfo.LIZ;
            long j2 = oneGetUserMsgMonitorInfo.LIZJ;
            long j3 = oneGetUserMsgMonitorInfo.LJII;
            long j4 = oneGetUserMsgMonitorInfo.LJI;
            int i3 = oneGetUserMsgMonitorInfo.LIZLLL;
            int i4 = oneGetUserMsgMonitorInfo.LJ;
            int i5 = oneGetUserMsgMonitorInfo.LJFF;
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "puller_wakeup_pull_once";
            if (z2) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            teaEventMonitorBuilder.LIZ(str, "status");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "normal_msg_count");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "cmd_msg_count");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i5), "conv_count");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iMPerfMonitor.getIMClient().getBridge().isNetAvailable() ? 1 : 0), "is_net_available");
            teaEventMonitorBuilder.LIZ(Long.valueOf(jUptimeMillis), "duration");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "sdk_delay_duration");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "save_conversation_list_time_cost");
            teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "save_msg_list_time_cost");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "inbox_type");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), MiPushCommandMessage.KEY_REASON);
            teaEventMonitorBuilder.LIZ(Long.valueOf(j), "page_size");
            teaEventMonitorBuilder.LIZLLL();
        }
        OneGetUserMsgMonitorInfo oneGetUserMsgMonitorInfo2 = this.l;
        oneGetUserMsgMonitorInfo2.LIZ = 0L;
        oneGetUserMsgMonitorInfo2.LIZIZ = false;
        oneGetUserMsgMonitorInfo2.LIZJ = 0L;
        oneGetUserMsgMonitorInfo2.LIZLLL = 0;
        oneGetUserMsgMonitorInfo2.LJ = 0;
        oneGetUserMsgMonitorInfo2.LJFF = 0;
        oneGetUserMsgMonitorInfo2.LJI = 0L;
        oneGetUserMsgMonitorInfo2.LJII = 0L;
    }

    public final void l3(boolean z, MonitorInfoAll monitorInfoAll, RequestItem requestItem, int i, long j) {
        int i2;
        int i3;
        int i4;
        long j2;
        Set<String> set = f7868m;
        if (!set.contains("puller_wakeup_pull_all") && (monitorInfoAll.LIZ == null || monitorInfoAll.LIZIZ == null)) {
            return;
        }
        long j3 = monitorInfoAll.LIZJ;
        MonitorInfo monitorInfo = monitorInfoAll.LIZ;
        if (monitorInfo != null) {
            i2 = monitorInfo.LIZ;
        } else {
            i2 = -1;
        }
        MonitorInfo monitorInfo2 = monitorInfoAll.LIZIZ;
        if (monitorInfo2 != null) {
            i3 = monitorInfo2.LIZ;
        } else {
            i3 = -1;
        }
        if (monitorInfo != null) {
            i4 = monitorInfo.LJFF;
        } else {
            i4 = -1;
        }
        IMError iMErrorLIZ = IMError.LIZ(requestItem);
        long j4 = this.e;
        MonitorInfo monitorInfo3 = monitorInfoAll.LIZ;
        long j5 = -1;
        if (monitorInfo3 != null) {
            j2 = monitorInfo3.LIZJ;
            j5 = monitorInfo3.LIZLLL;
        } else {
            j2 = -1;
        }
        int i5 = i4;
        int i6 = i3;
        int i7 = i2;
        h3("puller_wakeup_pull_all", z, j3, i7, i6, 0, i5, 0, iMErrorLIZ, 0, j4, j2, j5, 0L, this.b, false, false, false, "", i, j);
        set.remove("puller_wakeup_pull_all");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019d A[Catch: Exception -> 0x0251, TryCatch #2 {Exception -> 0x0251, blocks: (B:39:0x00c7, B:41:0x00e1, B:57:0x0190, B:58:0x019a, B:59:0x019d, B:60:0x01b2, B:73:0x023a), top: B:86:0x0042 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject, com.bytedance.im.core.report.GetUserMsgMonitor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g3(boolean r74, com.bytedance.im.core.internal.queue.RequestItem r75, long r76, int r78, long r79) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.report.GetUserMsgMonitor.g3(boolean, com.bytedance.im.core.internal.queue.RequestItem, long, int, long):void");
    }

    public final void h3(String str, boolean z, long j, int i, int i2, int i3, int i4, int i5, IMError iMError, int i6, long j2, long j3, long j4, long j5, int i7, boolean z2, boolean z3, boolean z4, String str2, int i8, long j6) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.c;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = str;
        teaEventMonitorBuilder.LIZ("new", "type");
        String str3 = ProfileManager.VERSION;
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "status");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "normal_msg_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "cmd_msg_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "mark_read_info_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i6), "ext_msg_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "conv_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i5), "unread_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(getIMClient().getBridge().isNetAvailable() ? 1 : 0), "is_net_available");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jUptimeMillis), "duration");
        teaEventMonitorBuilder.LIZ(0, "is_async_save");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "response_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "save_msg_list_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j4), "save_conversation_list_time_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "local_push_time_cost");
        teaEventMonitorBuilder.LIZ(1, "mile_stone_exp_val");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i7), "inbox_type");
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
        teaEventMonitorBuilder.LIZ(obj4, "message_by_user_is_null");
        teaEventMonitorBuilder.LIZ("0", "isMessageSlimming");
        if (!z4) {
            str3 = "0";
        }
        teaEventMonitorBuilder.LIZ(str3, "message_by_user_is_null");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j), "real_duration");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i8), MiPushCommandMessage.KEY_REASON);
        teaEventMonitorBuilder.LIZ(Long.valueOf(j6), "page_size");
        if (!z) {
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iMError.getCode()), "error_code");
            teaEventMonitorBuilder.LIZ(iMError.getLogId(), "log_id");
            teaEventMonitorBuilder.LIZ(str2, "error_desc");
        }
        if (!TextUtils.isEmpty(str)) {
            if (Intrinsics.areEqual(str, "puller_wakeup_pull")) {
                teaEventMonitorBuilder.LIZLLL();
                if (getIMClient().getOptions().reportDBInfoConfig.enable == 1) {
                    final Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.report.GetUserMsgMonitor$monitorDBInfo$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final GetUserMsgMonitor getUserMsgMonitor = this.a;
                            getUserMsgMonitor.executeDB(new DbTaskParams("IMPerfMonitor_monitorDBInfo", DbType.CONV, DbAction.READ, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.report.GetUserMsgMonitor$monitorDBInfo$1.1
                                /* JADX WARN: Can't wrap try/catch for region: R(31:9|(1:11)(1:12)|(1:14)(1:15)|(2:17|19)(1:18)|20|(3:22|(4:25|(3:104|27|107)(3:103|28|106)|105|23)|102)|31|(25:36|(2:38|40)|41|(1:43)|44|(1:46)|(4:48|(2:51|49)|108|52)(1:53)|98|(1:55)(1:56)|97|59|91|60|95|61|93|62|(1:64)(1:74)|65|(1:67)(1:73)|68|(1:70)(1:72)|71|(1:79)(1:78)|80)(1:35)|39|41|(0)|44|(0)|(0)(0)|98|(0)(0)|97|59|91|60|95|61|93|62|(0)(0)|65|(0)(0)|68|(0)(0)|71|(3:76|79|80)(0)) */
                                /* JADX WARN: Code restructure failed: missing block: B:57:0x01df, code lost:
                                
                                    r1 = move-exception;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:58:0x01e0, code lost:
                                
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.i.co.rep1.get16", "modbirea1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                                    r13 = -1L;
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
                                /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
                                /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x0167  */
                                /* JADX WARN: Removed duplicated region for block: B:48:0x016b A[Catch: Exception -> 0x0411, TryCatch #4 {Exception -> 0x0411, blocks: (B:5:0x0057, B:7:0x0060, B:9:0x0068, B:11:0x0084, B:14:0x008c, B:19:0x0099, B:20:0x009d, B:22:0x00a7, B:23:0x00af, B:25:0x00b5, B:27:0x00c5, B:28:0x00c8, B:31:0x00de, B:33:0x00f0, B:39:0x0100, B:41:0x013f, B:44:0x0154, B:48:0x016b, B:49:0x0197, B:51:0x019d, B:52:0x01b3, B:59:0x01eb, B:58:0x01e0, B:53:0x01bb, B:40:0x010e, B:29:0x00cb, B:55:0x01c9, B:56:0x01d6), top: B:100:0x0057, inners: #3 }] */
                                /* JADX WARN: Removed duplicated region for block: B:53:0x01bb A[Catch: Exception -> 0x0411, TryCatch #4 {Exception -> 0x0411, blocks: (B:5:0x0057, B:7:0x0060, B:9:0x0068, B:11:0x0084, B:14:0x008c, B:19:0x0099, B:20:0x009d, B:22:0x00a7, B:23:0x00af, B:25:0x00b5, B:27:0x00c5, B:28:0x00c8, B:31:0x00de, B:33:0x00f0, B:39:0x0100, B:41:0x013f, B:44:0x0154, B:48:0x016b, B:49:0x0197, B:51:0x019d, B:52:0x01b3, B:59:0x01eb, B:58:0x01e0, B:53:0x01bb, B:40:0x010e, B:29:0x00cb, B:55:0x01c9, B:56:0x01d6), top: B:100:0x0057, inners: #3 }] */
                                /* JADX WARN: Removed duplicated region for block: B:55:0x01c9 A[Catch: all -> 0x01df, TRY_ENTER, TryCatch #3 {all -> 0x01df, blocks: (B:55:0x01c9, B:56:0x01d6), top: B:98:0x01c7, outer: #4 }] */
                                /* JADX WARN: Removed duplicated region for block: B:56:0x01d6 A[Catch: all -> 0x01df, TRY_LEAVE, TryCatch #3 {all -> 0x01df, blocks: (B:55:0x01c9, B:56:0x01d6), top: B:98:0x01c7, outer: #4 }] */
                                /* JADX WARN: Removed duplicated region for block: B:64:0x0265 A[Catch: Exception -> 0x040d, TryCatch #1 {Exception -> 0x040d, blocks: (B:62:0x021b, B:64:0x0265, B:65:0x026d, B:67:0x02cd, B:68:0x02d7, B:70:0x02e2, B:71:0x02ec, B:76:0x03f3, B:80:0x0402), top: B:93:0x021b }] */
                                /* JADX WARN: Removed duplicated region for block: B:67:0x02cd A[Catch: Exception -> 0x040d, TryCatch #1 {Exception -> 0x040d, blocks: (B:62:0x021b, B:64:0x0265, B:65:0x026d, B:67:0x02cd, B:68:0x02d7, B:70:0x02e2, B:71:0x02ec, B:76:0x03f3, B:80:0x0402), top: B:93:0x021b }] */
                                /* JADX WARN: Removed duplicated region for block: B:70:0x02e2 A[Catch: Exception -> 0x040d, TryCatch #1 {Exception -> 0x040d, blocks: (B:62:0x021b, B:64:0x0265, B:65:0x026d, B:67:0x02cd, B:68:0x02d7, B:70:0x02e2, B:71:0x02ec, B:76:0x03f3, B:80:0x0402), top: B:93:0x021b }] */
                                /* JADX WARN: Removed duplicated region for block: B:72:0x03e7  */
                                /* JADX WARN: Removed duplicated region for block: B:73:0x03eb  */
                                /* JADX WARN: Removed duplicated region for block: B:74:0x03ee  */
                                /* JADX WARN: Removed duplicated region for block: B:76:0x03f3 A[Catch: Exception -> 0x040d, TryCatch #1 {Exception -> 0x040d, blocks: (B:62:0x021b, B:64:0x0265, B:65:0x026d, B:67:0x02cd, B:68:0x02d7, B:70:0x02e2, B:71:0x02ec, B:76:0x03f3, B:80:0x0402), top: B:93:0x021b }] */
                                /* JADX WARN: Removed duplicated region for block: B:79:0x0401  */
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.Object LJLJLLL() {
                                    /*
                                        Method dump skipped, instructions count: 1062
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.report.GetUserMsgMonitor$monitorDBInfo$1.AnonymousClass1.LJLJLLL():java.lang.Object");
                                }
                            }));
                        }
                    };
                    executeDelay("IMPerfMonitor_monitorDBInfo", new ITaskRunnable() { // from class: com.bytedance.im.core.report.GetUserMsgMonitor$delayRun$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            runnable.run();
                            return Boolean.TRUE;
                        }
                    }, new ITaskCallback() { // from class: com.bytedance.im.core.report.GetUserMsgMonitor$delayRun$2
                        @Override // com.bytedance.im.core.internal.task.ITaskCallback
                        public final /* bridge */ /* synthetic */ void LLIIJI(Object obj5) {
                        }
                    }, 5000L);
                    return;
                }
                return;
            }
            teaEventMonitorBuilder.LJ(0.1f);
        }
    }
}
