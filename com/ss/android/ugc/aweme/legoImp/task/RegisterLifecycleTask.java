package com.ss.android.ugc.aweme.legoImp.task;

import X.AbstractC1256120igR;
import X.C1255960igB;
import X.C1256280igh;
import X.C1257840ijD;
import X.C337701Cq;
import X.C709802j7;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.common.jato.Jato;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.GcSuppressAB;
import com.ss.android.ugc.aweme.api.IBootFlowMonitorConfigService;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.autoregister.runtime.AutoRegisterStatus;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.cloudcontrol.CloudControlActivityLifeCycle;
import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.aweme.frontier.ws.WsActivityListenerServiceImpl;
import com.ss.android.ugc.aweme.im.NotificationActivityLifecycleCallbacks;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.power.util.BatteryLifeCycle;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import com.ss.android.ugc.aweme.utils.PreventServerSideCrashes;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class RegisterLifecycleTask implements LegoTask {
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
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    public static final class ActivityLifecycleCallbacksForALog implements LifecycleAutoRegisterCallback {
        public final String TAG = "ActivityLifeCycleLog";

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ int getPriority() {
            return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterForeground(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public boolean isEnable() {
            return C709802j7.LIZIZ();
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onDestroyed");
            ALog.i(str, StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onPaused");
            ALog.i(str, StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onResumed");
            ALog.i(str, StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onStarted");
            ALog.i(str, StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onStopped");
            ALog.i(str, StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onCreated");
            ALog.i(str, StringBuilderCache.release(sb));
        }
    }

    public static final class BootFlowMonitorConfigService implements IBootFlowMonitorConfigService {
        public static volatile BootFlowMonitorConfigService LIZ;

        public static BootFlowMonitorConfigService LIZ() {
            if (LIZ == null) {
                synchronized (BootFlowMonitorConfigService.class) {
                    if (LIZ == null) {
                        LIZ = new BootFlowMonitorConfigService();
                    }
                }
            }
            return LIZ;
        }

        @Override // com.ss.android.ugc.aweme.api.IBootFlowMonitorConfigService
        public final C1255960igB getCallBack() {
            return new C1255960igB();
        }
    }

    public static final class LifecycleCallbackImpl implements LifecycleAutoRegisterCallback {
        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ int getPriority() {
            return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityDestroyed(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityDestroyed(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityPaused(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityPaused(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityResumed(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityResumed(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            LifecycleAutoRegisterCallback.CC.$default$onActivitySaveInstanceState(this, activity, bundle);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityStarted(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityStarted(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityStopped(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityStopped(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ void onAppEnterForeground(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public boolean isEnable() {
            return C709802j7.LIZIZ();
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ILifecycleCallbackFlavorAdapter iLifecycleCallbackFlavorAdapterLIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            boolean z = true;
            if (C1256280igh.LIZ() != 1 && C1256280igh.LIZ() != 3) {
                z = false;
            }
            if (z && !(activity instanceof MainActivity) && !SplashAdServices.getSplashAdService().isSplashAdActivity(activity)) {
                LegoExecutor legoExecutor = LegoExecutor.INSTANCE;
                legoExecutor.getLegoHandler().post(C1256280igh.LIZJ);
                legoExecutor.getLegoHandler().postDelayed(C1256280igh.LIZLLL, 5000L);
            }
            if (((Boolean) GcSuppressAB.LJ.getValue()).booleanValue() && !(activity instanceof MainActivity) && !SplashAdServices.getSplashAdService().isSplashAdActivity(activity)) {
                Jato.requestBlockGc(5000L);
            }
            if (!(activity instanceof MainActivity)) {
                ILifecycleCallbackFlavorAdapter.LIZ.getClass();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILifecycleCallbackFlavorAdapter.class, false);
                if (serviceFromMap != null) {
                    iLifecycleCallbackFlavorAdapterLIZ = (ILifecycleCallbackFlavorAdapter) serviceFromMap;
                } else {
                    iLifecycleCallbackFlavorAdapterLIZ = DefaultLifecycleCallbackAdapter.LIZ();
                }
                Intrinsics.checkNotNullExpressionValue(iLifecycleCallbackFlavorAdapterLIZ, "getService(...)");
                iLifecycleCallbackFlavorAdapterLIZ.onActivityCreated(activity);
            }
        }
    }

    public static final class SplashAppLifecycleImpl extends AbstractC1256120igR {
        @Override // X.AbstractC1256120igR, com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public boolean isEnable() {
            return C709802j7.LIZIZ();
        }

        @Override // X.AbstractC1256120igR
        public boolean isMainActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity instanceof MainActivity;
        }

        @Override // X.AbstractC1256120igR
        public boolean isSplashAdActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return SplashAdServices.getSplashAdService().isSplashAdActivity(activity);
        }
    }

    public static final class AppLaunchMonitorCallback extends AppLaunchFpsReportHelp.LifecycleMonitor {
        @Override // com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp.LifecycleMonitor, com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public boolean isEnable() {
            if (C709802j7.LIZIZ() && AppLaunchFpsReportHelp.LIZIZ()) {
                return true;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp.LifecycleMonitor
        public boolean isMainActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity instanceof MainActivity;
        }

        @Override // com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp.LifecycleMonitor
        public boolean isPushOrDeepLinkActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return RouteMonitor.LJJJJLL().LJJIJIIJI(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Application application;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof Application) && (application = (Application) context) != null && !AutoRegisterStatus.INSTANCE.isLifecycleReady()) {
            application.registerActivityLifecycleCallbacks(new NotificationActivityLifecycleCallbacks());
            application.registerActivityLifecycleCallbacks(new BatteryLifeCycle());
            application.registerActivityLifecycleCallbacks(InitAllServiceDefaultImpl.LJJI().LIZLLL());
            application.registerActivityLifecycleCallbacks(new CloudControlActivityLifeCycle());
            application.registerActivityLifecycleCallbacks(WsActivityListenerServiceImpl.createWsActivityListenerServicebyMonsterPlugin(false).getActivityLifecycleCallbacks());
            application.registerActivityLifecycleCallbacks(new LifecycleCallbackImpl());
            if (!C337701Cq.LIZ || Build.VERSION.SDK_INT <= 28) {
                application.registerActivityLifecycleCallbacks(new PreventServerSideCrashes.CrashCatchLifecycleCallback());
            }
            BootFlowMonitorLifecycle bootFlowMonitorLifecycleInst = BootFlowMonitorLifecycle.inst();
            new BootFlowMonitorConfigService();
            bootFlowMonitorLifecycleInst.start(application, new C1255960igB());
            application.registerActivityLifecycleCallbacks(new SplashAppLifecycleImpl());
            AppLaunchMonitorCallback appLaunchMonitorCallback = new AppLaunchMonitorCallback();
            AppLaunchFpsReportHelp appLaunchFpsReportHelp = AppLaunchFpsReportHelp.LIZ;
            if (AppLaunchFpsReportHelp.LIZIZ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1257840ijD c1257840ijD = AppLaunchFpsReportHelp.LIZJ;
                AppLaunchFpsReportHelp appLaunchFpsReportHelp2 = AppLaunchFpsReportHelp.LIZ;
                KProperty<?>[] kPropertyArr = AppLaunchFpsReportHelp.LIZIZ;
                c1257840ijD.setValue(appLaunchFpsReportHelp2, kPropertyArr[0], Long.valueOf(jCurrentTimeMillis));
                AppLaunchFpsReportHelp.LJIIIIZZ.setValue(appLaunchFpsReportHelp2, kPropertyArr[1], appLaunchMonitorCallback);
                application.registerActivityLifecycleCallbacks(appLaunchMonitorCallback);
            }
            application.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacksForALog());
        }
    }
}
