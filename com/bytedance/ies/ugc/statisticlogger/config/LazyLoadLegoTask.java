package com.bytedance.ies.ugc.statisticlogger.config;

import X.C01E4;
import X.C02HD;
import X.C02HE;
import X.C03UD;
import X.C03UE;
import X.C1013760cNX;
import X.C1014560cOp;
import X.C1104700ekD;
import X.C1105300elB;
import X.C21659019ir;
import X.C21683719mq;
import X.C21683819mr;
import X.C21684019mt;
import X.C21684619mz;
import X.C235000oj;
import X.C3224016t;
import X.C343101Es;
import X.InterfaceC21684919n2;
import X.RunnableC21684119mu;
import Y.AObjectS136S0000000_45;
import Y.ARunnableS167S0000000_45;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.ValleyFillingFrequencyConfig;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.statistic.Configuration;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class LazyLoadLegoTask implements LegoTask {
    public final Application a;
    public final C21659019ir b;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ResourceType getResourceType() {
        return ResourceType.LOCAL_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final boolean serialExecute() {
        Lazy lazy = C01E4.LIZ;
        return !((Boolean) C01E4.LIZ.getValue()).booleanValue();
    }

    public LazyLoadLegoTask(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = application;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("log-boe.bytedance.net");
        sb.append("/service/2/app_log/");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("log-boe.bytedance.net");
        sb2.append("/service/2/app_log/");
        this.b = new C21659019ir(new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)}, new String[]{"https://rtlog.snssdk.com/service/2/app_log/", "https://rtapplog.snssdk.com/service/2/app_log/"}, new String[]{"https://log.snssdk.com/service/2/device_register/", "https://log.snssdk.com/service/2/device_register/"}, new String[]{"https://ichannel.snssdk.com/service/2/app_alert_check/"}, new String[]{"https://log.snssdk.com/service/2/app_log/", "https://log.snssdk.com/service/2/app_log/"});
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [X.0ekE] */
    /* JADX WARN: Type inference failed for: r0v71, types: [X.0ekE] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.19ms] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = C1013760cNX.LIZ;
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && ((ValleyFillingFrequencyConfig) C1014560cOp.LIZIZ.getValue()).getEnable()) {
            Long lLIZ = C1013760cNX.LIZ();
            if (lLIZ != null && lLIZ.longValue() < ((Number) C1013760cNX.LIZJ.getValue()).longValue()) {
                AppLog.setBatchEventInterval(lLIZ.longValue());
                C1013760cNX.LIZLLL = lLIZ;
            }
            ((Timer) C1013760cNX.LIZ.getValue()).schedule((TimerTask) C1013760cNX.LIZIZ.getValue(), 600000L, 600000L);
        }
        C21683819mr c21683819mr = new C21683819mr();
        if (((C03UD) C03UE.LIZIZ.getValue()).LJI() > 0) {
            c21683819mr.LJI = this.b;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String gitBranch = appContextManager.getGitBranch();
        String gitSHA = appContextManager.getGitSHA();
        c21683819mr.LIZ = gitBranch;
        c21683819mr.LIZIZ = gitSHA;
        c21683819mr.LIZJ = appContextManager.getChannel();
        c21683819mr.LIZLLL = AppLog.getServerDeviceId();
        c21683819mr.LJ = appContextManager.getBussinessVersionName();
        appContextManager.getBussinessVersionCode();
        c21683819mr.LJFF = appContextManager.getAppId();
        Configuration configuration2 = new Configuration();
        TextUtils.isEmpty(c21683819mr.LIZ);
        TextUtils.isEmpty(c21683819mr.LIZIZ);
        if (!TextUtils.isEmpty(c21683819mr.LIZJ)) {
            configuration2.LIZ = c21683819mr.LIZJ;
        }
        TextUtils.isEmpty(c21683819mr.LIZLLL);
        TextUtils.isEmpty(null);
        TextUtils.isEmpty(c21683819mr.LJ);
        if (c21683819mr.LJI == null) {
            c21683819mr.LJI = C21659019ir.LJI;
        }
        configuration2.LIZJ = c21683819mr.LJI;
        configuration2.LIZIZ = c21683819mr.LJFF;
        Application application = this.a;
        boolean zIsMainProcess = ToolUtils.isMainProcess(context);
        boolean z4 = C02HD.LIZ;
        Lazy lazy2 = C3224016t.LIZ;
        if ((((Number) lazy2.getValue()).intValue() & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((((Number) lazy2.getValue()).intValue() & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((((Number) lazy2.getValue()).intValue() & 4) == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        C21684019mt.LJIIJ = z;
        C21684019mt.LJIIJJI = z2;
        C1104700ekD.LIZLLL = z3;
        C21684019mt.LJIIL = ((Number) C235000oj.LIZ.getValue()).intValue();
        if (((Boolean) C343101Es.LIZ.getValue()).booleanValue()) {
            C21683719mq.LIZ = true;
        } else {
            C21683719mq.LIZ = false;
        }
        C21684019mt c21684019mt = C1105300elB.LIZ;
        c21684019mt.LJFF = application;
        c21684019mt.LJI = configuration2;
        C21683719mq c21683719mq = new C21683719mq();
        if (!TextUtils.isEmpty("applog") && zIsMainProcess) {
            Application application2 = c21684019mt.LJFF;
            if (application2 != null && (configuration = c21684019mt.LJI) != null) {
                c21683719mq.LIZIZ(application2, configuration);
            }
            ((ConcurrentHashMap) c21684019mt.LIZ).put("applog", c21683719mq);
        }
        if (C21684019mt.LJIIJJI) {
            List<InterfaceC21684919n2> list = c21684019mt.LIZIZ;
            final ?? r0 = new InterfaceC21684919n2() { // from class: X.0ekE
                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD c1104700ekD) {
                    return !TextUtils.isEmpty(c1104700ekD.LIZ);
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD c1104700ekD, String str) {
                    return !TextUtils.isEmpty(c1104700ekD.LIZ);
                }
            };
            ((CopyOnWriteArrayList) list).add(new InterfaceC21684919n2(r0) { // from class: X.19ms
                public final InterfaceC21684919n2 LIZ;

                {
                    this.LIZ = r0;
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD c1104700ekD) {
                    return this.LIZ.LIZIZ(c1104700ekD);
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD c1104700ekD, String str) {
                    boolean z5;
                    if (!this.LIZ.LIZ(c1104700ekD, str)) {
                        return false;
                    }
                    if (c1104700ekD.LIZJ == null) {
                        return true;
                    }
                    int i = c1104700ekD.LIZIZ;
                    if (8 != (i & 8) && 16 != (i & 16)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (("applog".equals(str) && z5) || ("appsee".equals(str) && 2 == (c1104700ekD.LIZIZ & 2))) {
                        return true;
                    }
                    if ("umeng".equals(str) && 1 == (c1104700ekD.LIZIZ & 1)) {
                        return true;
                    }
                    if (!"fabric".equals(str) || 4 != (c1104700ekD.LIZIZ & 4)) {
                        return false;
                    }
                    return true;
                }
            });
        } else {
            List<InterfaceC21684919n2> list2 = c21684019mt.LIZIZ;
            final ?? r02 = new InterfaceC21684919n2() { // from class: X.0ekE
                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD c1104700ekD) {
                    return !TextUtils.isEmpty(c1104700ekD.LIZ);
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD c1104700ekD, String str) {
                    return !TextUtils.isEmpty(c1104700ekD.LIZ);
                }
            };
            final ?? r1 = new InterfaceC21684919n2(r02) { // from class: X.19ms
                public final InterfaceC21684919n2 LIZ;

                {
                    this.LIZ = r02;
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD c1104700ekD) {
                    return this.LIZ.LIZIZ(c1104700ekD);
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD c1104700ekD, String str) {
                    boolean z5;
                    if (!this.LIZ.LIZ(c1104700ekD, str)) {
                        return false;
                    }
                    if (c1104700ekD.LIZJ == null) {
                        return true;
                    }
                    int i = c1104700ekD.LIZIZ;
                    if (8 != (i & 8) && 16 != (i & 16)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (("applog".equals(str) && z5) || ("appsee".equals(str) && 2 == (c1104700ekD.LIZIZ & 2))) {
                        return true;
                    }
                    if ("umeng".equals(str) && 1 == (c1104700ekD.LIZIZ & 1)) {
                        return true;
                    }
                    if (!"fabric".equals(str) || 4 != (c1104700ekD.LIZIZ & 4)) {
                        return false;
                    }
                    return true;
                }
            };
            ((CopyOnWriteArrayList) list2).add(new InterfaceC21684919n2(r1) { // from class: X.19my
                public final InterfaceC21684919n2 LIZ;

                {
                    this.LIZ = r1;
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD c1104700ekD) {
                    String strRelease;
                    boolean zLIZIZ = this.LIZ.LIZIZ(c1104700ekD);
                    StringBuilder sb = StringBuilderCache.get();
                    if (zLIZIZ) {
                        sb.append("enqueue log is ");
                        sb.append(c1104700ekD.toString());
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        sb.append("not enqueue log is ");
                        sb.append(c1104700ekD.toString());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    Logger.d("StatisticLogger", strRelease);
                    return zLIZIZ;
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD c1104700ekD, String str) {
                    String strRelease;
                    boolean zLIZ = this.LIZ.LIZ(c1104700ekD, str);
                    StringBuilder sb = StringBuilderCache.get();
                    if (zLIZ) {
                        sb.append("send to ");
                        sb.append(str);
                        sb.append(" log is ");
                        sb.append(c1104700ekD.toString());
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        sb.append("not send to ");
                        sb.append(str);
                        sb.append(" log is ");
                        sb.append(c1104700ekD.toString());
                        strRelease = StringBuilderCache.release(sb);
                    }
                    Logger.d("StatisticLogger", strRelease);
                    return zLIZ;
                }
            });
        }
        c21684019mt.LIZLLL.set(true);
        if (C21684019mt.LJIIJ) {
            C21684619mz c21684619mz = c21684019mt.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init[");
            sb.append(zIsMainProcess);
            sb.append("]");
            StringBuilderCache.release(sb);
            c21684619mz.LIZ = true;
            c21684619mz.LIZJ.LIZ = true;
            if (c21684619mz.LIZ && !c21684619mz.LIZIZ) {
                c21684619mz.LIZIZ = true;
                ThreadMethodProxy.start(new TransmitThread(new RunnableC21684119mu(c21684619mz), "async_report_log"));
            }
            c21684019mt.LJFF();
        } else {
            c21684019mt.LJFF();
        }
        AwemePaasTargetUtilsKt.call(new AObjectS136S0000000_45(4));
        if (!TextUtils.isEmpty("umeng")) {
            ((ConcurrentHashMap) c21684019mt.LIZ).remove("umeng");
        }
        C02HD.LIZ = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StatisticLoggerWrapper_reportPendingSession");
        AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new ARunnableS167S0000000_45(7));
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new Consumer() { // from class: X.01bs
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    if (C334301Bi.LIZIZ && C334301Bi.LIZJ && !C334301Bi.LIZ()) {
                        try {
                            AppLog.flush();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.sta5.sta20", "trfluapple", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                    Lazy lazy3 = AnonymousClass0170.LIZ;
                    if (((Number) lazy3.getValue()).intValue() == 1 || ((Number) lazy3.getValue()).intValue() == 2) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - C02HD.LJ;
                        long jLongValue = ((Number) C3229016y.LIZ.getValue()).longValue();
                        long jIntValue = ((Number) C3227016w.LIZ.getValue()).intValue() * 1000;
                        if (jCurrentTimeMillis >= jLongValue) {
                            try {
                                C0H2B.LJI().LJFF(jIntValue, C02HD.LJI);
                                return;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ie.u.sta5.sta20", "pofluapple", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                                return;
                            }
                        }
                        if (((Number) lazy3.getValue()).intValue() == 2) {
                            try {
                                C0H2B.LJI().LJFF(jIntValue + (jLongValue - jCurrentTimeMillis), C02HD.LJI);
                                return;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.u.sta5.sta20", "pofluapple", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                try {
                    C0H2B.LJI().removeCallbacks(C02HD.LJI);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.ie.u.sta5.sta20", "res6flusta", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                }
            }
        });
        Iterator it = ((CopyOnWriteArrayList) C02HD.LJFF).iterator();
        while (it.hasNext()) {
            ((C02HE) it.next()).onInit();
        }
    }
}
