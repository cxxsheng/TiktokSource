package com.ss.android.ugc.aweme.covode;

import X.C1161930gEW;
import Y.AConsumerS114S0100000_27;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.utils.AndroidUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.covode.CovodeMonitor;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS158S0101000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes21.dex */
public final class CovodeMethodRecordInit implements LegoTask {
    public static volatile boolean c;
    public final Keva a;
    public final ReentrantLock b;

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
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    public static void LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "covode_method_record_opt_ab", 31744, 0) == 0) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            C1161930gEW.LIZ("Verify", "verify1", appContextManager.getChannel(), String.valueOf(appContextManager.getUpdateVersionCode()), "", "");
        } else {
            AppContextManager appContextManager2 = AppContextManager.INSTANCE;
            C1161930gEW.LIZ("Verify", "verify2", appContextManager2.getChannel(), String.valueOf(appContextManager2.getUpdateVersionCode()), "", "");
        }
    }

    public final void LIZ() {
        if (!this.a.contains(MethodDiscoverService.LIZ())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iNextInt = new Random().nextInt(2);
            this.a.clear();
            this.a.storeBoolean(MethodDiscoverService.LIZ(), true);
            Keva keva = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UPDATE_VERSION_DATE_");
            sb.append(MethodDiscoverService.LIZ());
            keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
            Keva keva2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("START_UPDATE_INTERVAL_");
            sb2.append(MethodDiscoverService.LIZ());
            keva2.storeInt(StringBuilderCache.release(sb2), iNextInt);
            Keva keva3 = this.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CURRENT_INTERVAL_");
            sb3.append(MethodDiscoverService.LIZ());
            keva3.storeInt(StringBuilderCache.release(sb3), (int) Math.pow(2.0d, 0));
            Keva keva4 = this.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("CURRENT_UPDATE_COUNT_");
            sb4.append(MethodDiscoverService.LIZ());
            keva4.storeInt(StringBuilderCache.release(sb4), 0);
            Keva keva5 = this.a;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("CURRENT_RECORD_COUNT_");
            sb5.append(MethodDiscoverService.LIZ());
            keva5.storeInt(StringBuilderCache.release(sb5), 0);
            Keva keva6 = this.a;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("CURRENT_RECORD_COUNT_START_");
            sb6.append(MethodDiscoverService.LIZ());
            keva6.storeInt(StringBuilderCache.release(sb6), 0);
        }
    }

    public CovodeMethodRecordInit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = Keva.getRepo("COVODE_METHOD_RECORD");
        this.b = new ReentrantLock();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!ABManager.getInstance().getBooleanValue(true, "covode_method_record_switch_ab", 31744, false) || c) {
            return;
        }
        c = true;
        CovodeMonitor.ReportType reportType = CovodeMonitor.ReportType.INFO;
        CovodeMonitor.LIZ(reportType, CovodeMonitor.ReportEvent.JAVA_INIT_START, "init start");
        if (context != null) {
            try {
                LIZJ();
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i <= 34) {
                    if (MethodDiscoverService.LIZIZ(context)) {
                        LIZ();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Keva keva = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UPDATE_VERSION_DATE_");
                        sb.append(MethodDiscoverService.LIZ());
                        long j = keva.getLong(StringBuilderCache.release(sb), -1L);
                        Keva keva2 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CURRENT_INTERVAL_");
                        sb2.append(MethodDiscoverService.LIZ());
                        int i2 = keva2.getInt(StringBuilderCache.release(sb2), -1);
                        Keva keva3 = this.a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("START_UPDATE_INTERVAL_");
                        sb3.append(MethodDiscoverService.LIZ());
                        int i3 = keva3.getInt(StringBuilderCache.release(sb3), 0);
                        if (ABManager.getInstance().getIntValue(true, "covode_method_record_opt_ab", 31744, 0) == 1 || (j > 0 && jCurrentTimeMillis > 0 && i2 > 0 && jCurrentTimeMillis - j > (i3 + i2) * 86400000)) {
                            CovodeMonitor.LIZ(reportType, CovodeMonitor.ReportEvent.JAVA_UPDATE_START, "update start");
                            ALambdaS158S0101000_13 aLambdaS158S0101000_13 = new ALambdaS158S0101000_13(this, i2, 1);
                            AFLambdaS367S0000000_13 onFail = AFLambdaS367S0000000_13.get$arr$(53);
                            Intrinsics.checkNotNullParameter(onFail, "onFail");
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MethodDiscoverService$uploadWhenReady$3(aLambdaS158S0101000_13, onFail, null), 3, null);
                        }
                        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS897S0100000_13(this, 116), 28));
                        CovodeMonitor.LIZ(reportType, CovodeMonitor.ReportEvent.JAVA_INIT_SUCCESS, "init success");
                        return;
                    }
                    CovodeMonitor.LIZ(CovodeMonitor.ReportType.ERROR, CovodeMonitor.ReportEvent.JAVA_INIT_FAILED, "init reture with false");
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("don't work with android api : ");
                sb4.append(i);
                String msg = StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullParameter(msg, "msg");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.covode.CovodeMethodRecordInit", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                CovodeMonitor.ReportType reportType2 = CovodeMonitor.ReportType.ERROR;
                CovodeMonitor.ReportEvent reportEvent = CovodeMonitor.ReportEvent.JAVA_INIT_FAILED;
                AndroidUtils.LIZ.getClass();
                CovodeMonitor.LIZ(reportType2, reportEvent, AndroidUtils.LIZ(th));
            }
        }
    }
}
