package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C21678219lx;
import X.C358401Kp;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class GlobalGrayInitTask implements LegoTask {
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
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!C358401Kp.LIZ()) {
            return;
        }
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            globalGrayManagerOp.getClass();
            if (!GlobalGrayManagerOp.LIZIZ) {
                GlobalGrayManagerOp.LIZIZ = true;
                GlobalGrayDepend globalGrayDepend = GlobalGrayManagerOp.LIZ;
                GlobalGrayManagerOp.LIZJ = globalGrayDepend.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init BootTime:");
                sb.append(GlobalGrayManagerOp.LIZJ);
                globalGrayDepend.log(StringBuilderCache.release(sb), null);
                ActivityStack.addAppBackGroundListener((C21678219lx) GlobalGrayManagerOp.LJIIJJI.getValue());
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.19lv
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        GlobalGrayManagerOp.INSTANCE.getClass();
                        GlobalGrayManagerOp.LJIIIZ(false);
                        AbstractC21678119lw abstractC21678119lwLJI = GlobalGrayManagerOp.LJI();
                        abstractC21678119lwLJI.getClass();
                        if (abstractC21678119lwLJI.LIZLLL(activity)) {
                            GlobalGrayDepend globalGrayDepend2 = GlobalGrayManagerOp.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setGrayTarget to:");
                            sb2.append(activity);
                            globalGrayDepend2.log(StringBuilderCache.release(sb2), null);
                            abstractC21678119lwLJI.LIZ = new WeakReference<>(activity);
                            abstractC21678119lwLJI.LIZJ();
                        }
                        if (GlobalGrayManagerOp.LJ().getEnable() && GlobalGrayManagerOp.LIZJ <= GlobalGrayManagerOp.LJ().LJ()) {
                            if (GlobalGrayManagerOp.LJFF() == ConfigMode.BASIC_FUNCTION && (Intrinsics.areEqual(GlobalGrayManagerOp.LJ().LIZIZ(), "home") || Intrinsics.areEqual(GlobalGrayManagerOp.LJ().LIZIZ(), "recommend"))) {
                                if (!GlobalGrayManagerOp.LJI().LIZLLL(activity)) {
                                    return;
                                }
                            } else if (!Intrinsics.areEqual(GlobalGrayManagerOp.LJ().getEffect(), "global") && !Intrinsics.areEqual(GlobalGrayManagerOp.LJ().LIZIZ(), "global")) {
                                return;
                            }
                            Window window = activity.getWindow();
                            if (window != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                            }
                            GlobalGrayManagerOp.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                            GlobalGrayDepend globalGrayDepend3 = GlobalGrayManagerOp.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("gray effect on: ");
                            sb3.append(activity.getClass().getName());
                            globalGrayDepend3.log(StringBuilderCache.release(sb3), null);
                        }
                    }
                });
                return;
            }
            return;
        }
        GlobalGrayManager globalGrayManager = GlobalGrayManager.INSTANCE;
        Application application2 = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
        globalGrayManager.getClass();
        if (GlobalGrayManager.LIZJ) {
            return;
        }
        GlobalGrayManager.LIZJ = true;
        GlobalGrayManager.LIZLLL = GlobalGrayManager.LIZIZ.LIZLLL() / 1000;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init BootTime:");
        sb2.append(GlobalGrayManager.LIZLLL);
        ALog.i("GlobalGrayManager", StringBuilderCache.release(sb2));
        application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.19lq
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                GlobalGrayManager.INSTANCE.getClass();
                AbstractC21677719ls abstractC21677719lsLJII = GlobalGrayManager.LJII();
                abstractC21677719lsLJII.getClass();
                if (abstractC21677719lsLJII.LJIIIZ(activity)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setGrayTarget to:");
                    sb3.append(activity);
                    ALog.i("GlobalGrayManager", StringBuilderCache.release(sb3));
                    abstractC21677719lsLJII.LIZ = new WeakReference<>(activity);
                    abstractC21677719lsLJII.LJFF();
                }
                GlobalGrayManager.LJIIIZ(activity);
            }
        });
    }
}
