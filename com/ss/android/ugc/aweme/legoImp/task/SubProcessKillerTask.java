package com.ss.android.ugc.aweme.legoImp.task;

import X.C709802j7;
import X.C788060Uoz;
import X.C788090Up2;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.jarvis.JarvisBinder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.SubProcessOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class SubProcessKillerTask implements LegoTask {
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
    public final int targetProcess() {
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        if (C709802j7.LIZIZ()) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws Throwable {
        Lazy lazy = SubProcessOptAB.LIZIZ;
        SubProcessOptAB.Config[] configArr = (SubProcessOptAB.Config[]) lazy.getValue();
        if (C709802j7.LIZIZ() && configArr != null && configArr.length > 0) {
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0Up0
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppBackground() {
                    C788060Uoz.LIZIZ = false;
                }

                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                    if (!C788060Uoz.LIZIZ) {
                        C788060Uoz.LIZ();
                    }
                    C788060Uoz.LIZIZ = true;
                }
            };
            C788060Uoz.LIZ = onAppBackGroundListener;
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
            boolean z = !ActivityStack.isAppBackGround();
            C788060Uoz.LIZIZ = z;
            if (z) {
                C788060Uoz.LIZ();
                return;
            }
            return;
        }
        String name = C709802j7.LIZ();
        Intrinsics.checkNotNullParameter(name, "name");
        SubProcessOptAB.Config[] configArr2 = (SubProcessOptAB.Config[]) lazy.getValue();
        if (configArr2 != null) {
            for (SubProcessOptAB.Config config : configArr2) {
                if (Intrinsics.areEqual(config.getName(), name)) {
                    long delay = config.getDelay();
                    long timeout = config.getTimeout();
                    if (timeout >= 0 && !C788090Up2.LIZIZ) {
                        C788090Up2.LIZIZ = true;
                        C788090Up2.LIZ = timeout;
                        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("sub_process_killer");
                        ThreadMethodProxy.start(pthreadHandlerThreadV2);
                        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                        QmiHandler.setName2(transmitHandler, "SubProcessKiller_start_sHandler");
                        TransmitHandler transmitHandler2 = transmitHandler;
                        C788090Up2.LIZJ = transmitHandler2;
                        final long j = timeout / 2;
                        transmitHandler2.postDelayed(new Runnable() { // from class: X.0Up1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C788090Up2.LIZLLL) {
                                    C788090Up2.LIZLLL = true;
                                    JarvisBinder.init();
                                }
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                if (ActivityStack.isAppBackGround()) {
                                    long latestBinderCallerTime = JarvisBinder.getLatestBinderCallerTime();
                                    long latestBinderCalleeTime = JarvisBinder.getLatestBinderCalleeTime();
                                    if ((latestBinderCallerTime > 0 || latestBinderCalleeTime > 0) && jUptimeMillis - Math.max(latestBinderCallerTime, latestBinderCalleeTime) > C788090Up2.LIZ) {
                                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = C788060Uoz.LIZJ;
                                        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo == null) {
                                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("s_main_foreground_repo", 1);
                                            C788060Uoz.LIZJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
                                        }
                                        long j2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("main_foreground_time", 0L);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("getLastMainForeground ");
                                        sb.append(j2);
                                        Log.i("MainApplicationForeground", StringBuilderCache.release(sb));
                                        if (j2 - C788090Up2.LJ > C788090Up2.LIZ) {
                                            ALog.i("SubProcessKiller", "killSubProcess...");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                            return;
                                        }
                                    }
                                }
                                C788090Up2.LIZJ.postDelayed(this, j);
                            }
                        }, delay);
                        ActivityStack.addAppBackGroundListener(C788090Up2.LJFF);
                        if (!C788090Up2.LIZLLL) {
                            C788090Up2.LIZLLL = true;
                            JarvisBinder.init();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
