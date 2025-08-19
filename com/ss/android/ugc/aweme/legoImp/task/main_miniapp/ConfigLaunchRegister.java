package com.ss.android.ugc.aweme.legoImp.task.main_miniapp;

import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.ILaunchObserverProvider;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.launch.LagencyDeviceUpdateKt;
import com.ss.android.ugc.aweme.app.launch.register.ConfigUpdateRegisterKt;
import com.ss.android.ugc.aweme.app.launch.register.DeviceIdChangedRegisterKt;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ConfigLaunchRegister implements LegoTask {
    public static boolean a;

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
        return 524305;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    public static final class ObserverProvider implements ILaunchObserverProvider {
        public static final ObserverProvider LIZ = new ObserverProvider();

        public static ObserverProvider LJ() {
            return new ObserverProvider();
        }

        @Override // com.bytedance.ies.ugc.statisticlogger.ILaunchObserverProvider
        public final void LIZJ() {
            if (!ProcessRuntime.INSTANCE.checkProcessMulti(524305)) {
                return;
            }
            ConfigUpdateRegisterKt.LIZIZ();
        }

        public static ILaunchObserverProvider LIZLLL() {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILaunchObserverProvider.class, false);
            if (serviceFromMap != null) {
                return (ILaunchObserverProvider) serviceFromMap;
            }
            return new ObserverProvider();
        }

        @Override // com.bytedance.ies.ugc.statisticlogger.ILaunchObserverProvider
        public final void LIZ() {
            if (!ProcessRuntime.INSTANCE.checkProcessMulti(524305)) {
                return;
            }
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            DeviceIdChangedRegisterKt.LIZ(application);
        }

        @Override // com.bytedance.ies.ugc.statisticlogger.ILaunchObserverProvider
        public final void LIZIZ() {
            if (!ProcessRuntime.INSTANCE.checkProcessMulti(524305)) {
                return;
            }
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            LagencyDeviceUpdateKt.LIZ(application);
            Application application2 = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
            ConfigUpdateRegisterKt.LIZ(application2);
        }
    }

    public static final class ActivityPauseCallback implements LifecycleAutoRegisterCallback {
        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
        public final /* synthetic */ int getPriority() {
            return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityCreated(Activity activity, Bundle bundle) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityCreated(this, activity, bundle);
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public final /* synthetic */ void onActivityDestroyed(Activity activity) {
            LifecycleAutoRegisterCallback.CC.$default$onActivityDestroyed(this, activity);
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
            if (ProcessRuntime.INSTANCE.checkProcessMulti(524305) && !ConfigLaunchRegister.a) {
                return true;
            }
            return false;
        }

        @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        AppMonitor.INSTANCE.getActivityPausedOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS365S0000000_12.get$arr$(469), 0));
        a = true;
        ObserverProvider observerProvider = ObserverProvider.LIZ;
        observerProvider.LIZ();
        observerProvider.LIZIZ();
        observerProvider.LIZJ();
    }
}
