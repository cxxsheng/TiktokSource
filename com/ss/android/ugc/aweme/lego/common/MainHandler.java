package com.ss.android.ugc.aweme.lego.common;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.business.execution.AppBackgroundCpuReceiver;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.lego.component.RuntimeStateLogger;
import com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition;
import com.ss.android.ugc.aweme.lego.condition.DelayIdleCondition;
import com.ss.android.ugc.aweme.lego.condition.MainIdleCondition;
import com.ss.android.ugc.aweme.lego.condition.NoUICondition;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValueV2670;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraTimeoutExperiment;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.lego.tracer.ReportHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MainHandler extends LegoHandler {
    public static final MainHandler INSTANCE;
    public static boolean appBackground;
    public static final AtomicBoolean mainIdleOnce;
    public static final AtomicInteger mainIdleTrigger;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_ss_android_ugc_aweme_lego_common_MainHandler_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final boolean getAppBackground$lego_release() {
        return appBackground;
    }

    public final void activeDelayIdleCondition$lego_release() {
        LegoHandler.sendMsg$default(this, 1210, Lego.INSTANCE.getDelayRequestIdleTime(), false, 4, null);
    }

    public final void activeMainIdleCondition$lego_release() {
        LegoHandler.sendMsg$default(this, 1209, false, 2, null);
    }

    public final void afterSchedulerConfig$lego_release() {
        LegoHandler.sendMsg$default(this, 1211, 60000L, false, 4, null);
    }

    public final void ensureBootFinish$lego_release() {
        LegoHandler.sendMsg$default(this, 1205, 20000L, false, 4, null);
    }

    public final void report1Min$lego_release() {
        LegoHandler.sendMsg$default(this, 1215, 60000L, false, 4, null);
    }

    public final void report2Min$lego_release() {
        LegoHandler.sendMsg$default(this, 1216, 120000L, false, 4, null);
    }

    public final void report5Min$lego_release() {
        LegoHandler.sendMsg$default(this, 1217, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, false, 4, null);
    }

    static {
        MainHandler mainHandler = new MainHandler();
        QmiHandler.setName2(mainHandler, "MainHandler_<clinit>_INSTANCE");
        INSTANCE = mainHandler;
        mainIdleTrigger = new AtomicInteger(0);
        mainIdleOnce = new AtomicBoolean(false);
    }

    public final void mainIdle$lego_release() {
        if (mainIdleTrigger.incrementAndGet() > 1 && mainIdleOnce.compareAndSet(false, true)) {
            MainIdleCondition.INSTANCE.update(1);
            NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: com.ss.android.ugc.aweme.lego.common.MainHandler$mainIdle$1
                @Override // com.ss.android.ugc.nimbleworker.Worker
                public final Worker.Result<Boolean> doWork() {
                    NimbleWorker.present("BOOT_FINISH_FOR_PROCESS");
                    return null;
                }
            }, ResourceType.THREAD_NORMAL);
        }
    }

    public final void resourceExtraTimeout$lego_release() {
        ResourceExtraTimeoutExperiment resourceExtraTimeoutExperiment = ResourceExtraTimeoutExperiment.INSTANCE;
        if (resourceExtraTimeoutExperiment.getValue$lego_release() > 0) {
            LegoHandler.sendMsg$default(this, 1213, resourceExtraTimeoutExperiment.getValue$lego_release(), false, 4, null);
        }
    }

    public final void setAppBackground$lego_release(boolean z) {
        appBackground = z;
    }

    public static final class LegoAppLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        public int existActivityCounts;
        public int foregroundActivityCounts;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.existActivityCounts--;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = this.foregroundActivityCounts + 1;
            this.foregroundActivityCounts = i;
            if (i == 1) {
                MainHandler.INSTANCE.setAppBackground$lego_release(false);
                AppBackgroundCpuReceiver.INSTANCE.stop();
                AppBackgroundCondition.INSTANCE.tryUpdate(0);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = this.foregroundActivityCounts - 1;
            this.foregroundActivityCounts = i;
            if (i == 0) {
                MainHandler.INSTANCE.setAppBackground$lego_release(true);
                AppBackgroundCpuReceiver.INSTANCE.start();
                AppBackgroundCondition.INSTANCE.tryUpdate(1);
                Worker worker = new Worker() { // from class: com.ss.android.ugc.aweme.lego.common.MainHandler$LegoAppLifecycleCallbacks$onActivityStopped$1
                    @Override // com.ss.android.ugc.nimbleworker.Worker
                    public final Worker.Result<Boolean> doWork() {
                        NimbleWorker.present("BOOT_FINISH_FOR_PROCESS");
                        return null;
                    }
                };
                ResourceType resourceType = ResourceType.THREAD_NORMAL;
                NimbleWorker.executeInBackground((Worker<?>) worker, resourceType);
                LegoPreloadManager.handlePreload("app_background");
                if (LandingPageClientExperimentValueV2670.INSTANCE.getFlushOpt()) {
                    if (LandingPageChecker.getInstance().getLandingPage() == 3 || LandingPageChecker.getInstance().getLandingPage() == 7 || LandingPageChecker.getInstance().getLandingPage() == 9) {
                        NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: com.ss.android.ugc.aweme.lego.common.MainHandler$LegoAppLifecycleCallbacks$onActivityStopped$2
                            @Override // com.ss.android.ugc.nimbleworker.Worker
                            public final Worker.Result<Boolean> doWork() {
                                LandingPageChecker.getInstance().flush();
                                return null;
                            }
                        }, resourceType);
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = this.existActivityCounts + 1;
            this.existActivityCounts = i;
            if (i > 1) {
                PageExecutionHelper.INSTANCE.toggle(PageExecutionType.ACTIVITY_PAGE_CHANGE);
            }
            NoUICondition.INSTANCE.updateOnce(2);
        }
    }

    public final void registerActivityLifecycleCallbacks$lego_release(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.registerActivityLifecycleCallbacks(new LegoAppLifecycleCallbacks());
    }

    public void com_ss_android_ugc_aweme_lego_common_MainHandler_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        switch (msg.what) {
            case 1205:
                Lego lego = Lego.INSTANCE;
                lego.firstRenderWithTimeout();
                lego.bootFinish();
                break;
            case 1207:
                RuntimeStateLogger runtimeStateLogger = Lego.INSTANCE.getRuntimeStateLogger();
                if (runtimeStateLogger != null) {
                    runtimeStateLogger.log(RuntimeState.COLD_BOOT_END_SHORT);
                    break;
                }
                break;
            case 1208:
                RuntimeStateLogger runtimeStateLogger2 = Lego.INSTANCE.getRuntimeStateLogger();
                if (runtimeStateLogger2 != null) {
                    runtimeStateLogger2.log(RuntimeState.COLD_BOOT_END_LONG);
                    break;
                }
                break;
            case 1209:
                Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.lego.common.MainHandler.handleMessage.1
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        MainHandler.INSTANCE.mainIdle$lego_release();
                        return false;
                    }
                });
                break;
            case 1210:
                DelayIdleCondition.INSTANCE.update(1);
                break;
            case 1211:
                Lego lego2 = Lego.INSTANCE;
                lego2.toggleExecutionLevel(PageExecutionType.AFTER_HIGH_0, 0);
                lego2.toggleExecutionLevel(PageExecutionType.AFTER_HIGH_1, 0);
                break;
            case 1213:
                Lego.INSTANCE.getLegoConfig$lego_release().notifyTimeout(1);
                break;
            case 1215:
                ReportHelper.INSTANCE.setAppOneMin();
                break;
            case 1216:
                ReportHelper.INSTANCE.setAppTwoMin();
                break;
            case 1217:
                ReportHelper.INSTANCE.setAppFiveMin();
                break;
        }
    }
}
