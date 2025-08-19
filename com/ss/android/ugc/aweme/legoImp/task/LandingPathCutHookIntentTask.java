package com.ss.android.ugc.aweme.legoImp.task;

import X.C1238720iEN;
import X.C1251120iYN;
import X.C1251150iYQ;
import X.RunnableC1238710iEM;
import X.RunnableC1239160iF5;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAB;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutHookIntentTask;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class LandingPathCutHookIntentTask implements LegoTask {
    public static IDeepLinkService c;
    public static Intent d;
    public static final AtomicInteger a = new AtomicInteger(0);
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static boolean e = false;
    public static boolean f = false;
    public static final RunnableC1238710iEM g = new Runnable() { // from class: X.0iEM
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:64:0x0166 A[Catch: Exception -> 0x01ca, all -> 0x01dd, TryCatch #1 {Exception -> 0x01ca, blocks: (B:14:0x002a, B:16:0x0034, B:19:0x0041, B:21:0x0047, B:24:0x0054, B:26:0x0060, B:29:0x006d, B:38:0x00a9, B:40:0x00b7, B:43:0x00c6, B:45:0x00ca, B:48:0x00d4, B:51:0x00e3, B:53:0x011b, B:64:0x0166, B:65:0x0170, B:67:0x0176, B:69:0x0182, B:70:0x0184, B:72:0x018c, B:73:0x0191, B:75:0x0199, B:78:0x01a7, B:79:0x01ae, B:55:0x0129, B:57:0x0142, B:62:0x0153, B:60:0x014d, B:82:0x01bc, B:37:0x009e), top: B:103:0x002a, outer: #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01ae A[Catch: Exception -> 0x01ca, all -> 0x01dd, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ca, blocks: (B:14:0x002a, B:16:0x0034, B:19:0x0041, B:21:0x0047, B:24:0x0054, B:26:0x0060, B:29:0x006d, B:38:0x00a9, B:40:0x00b7, B:43:0x00c6, B:45:0x00ca, B:48:0x00d4, B:51:0x00e3, B:53:0x011b, B:64:0x0166, B:65:0x0170, B:67:0x0176, B:69:0x0182, B:70:0x0184, B:72:0x018c, B:73:0x0191, B:75:0x0199, B:78:0x01a7, B:79:0x01ae, B:55:0x0129, B:57:0x0142, B:62:0x0153, B:60:0x014d, B:82:0x01bc, B:37:0x009e), top: B:103:0x002a, outer: #2 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 512
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1238710iEM.run():void");
        }
    };
    public static final String h = "com.ss.android.ugc.aweme.splash.SplashActivity";
    public static final String i = "com.ss.android.ugc.aweme.main.MainActivity";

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

    public static class AfterDeeplinkActionTask implements LegoTask {
        public final IDeepLinkService a;
        public final Intent b;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final int getPriority() {
            return -10;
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
            return WorkType.BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            IDeepLinkService iDeepLinkService = this.a;
            if (iDeepLinkService != null) {
                iDeepLinkService.afterDeeplinkAction(this.b);
            }
            LandingPageChecker.getInstance().releaseFirstIntent();
        }

        public AfterDeeplinkActionTask(IDeepLinkService iDeepLinkService, Intent intent) {
            this.a = iDeepLinkService;
            this.b = intent;
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        LIZ(context);
    }

    public static void LIZJ(final Context context) {
        if (LandingPagePathCutAB.INSTANCE.getCutDpActivityAfterActionInApplication()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0iD8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new LandingPathCutHookIntentTask.AfterDeeplinkActionTask(LandingPathCutHookIntentTask.c, LandingPathCutHookIntentTask.d).run(context);
                }
            });
            return;
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new AfterDeeplinkActionTask(c, d));
        transaction.commit();
    }

    public static void LIZ(final Context context) {
        Pair<Intent, Boolean> pairBuildIntentFromCommandV2;
        AtomicInteger atomicInteger = a;
        if (atomicInteger.get() != 2) {
            return;
        }
        synchronized (LandingPathCutHookIntentTask.class) {
            if (atomicInteger.get() != 2) {
                return;
            }
            try {
                c.initOnceDeeplink(d);
                pairBuildIntentFromCommandV2 = c.buildIntentFromCommandV2(context, d, DeepLinkEnv$FromScene.DEEPLINK_CUT_OPTIMIZE, false);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.lan4", "buint2", "java/lang/Exception", ProfileManager.VERSION);
                a.compareAndSet(2, 1);
            }
            if (pairBuildIntentFromCommandV2.first == null && !((Boolean) pairBuildIntentFromCommandV2.second).booleanValue()) {
                LandingPageChecker.getInstance().releaseFirstIntent();
                atomicInteger.compareAndSet(2, 1);
                return;
            }
            Intent intent = (Intent) pairBuildIntentFromCommandV2.first;
            LIZLLL(intent, d);
            if (LandingPagePathCutAB.INSTANCE.getCutDpActivityMessage()) {
                C1238720iEN.LIZ(new RunnableC1239160iF5(intent, context, pairBuildIntentFromCommandV2));
            } else {
                d.setComponent(intent.getComponent());
                if (h.equals(intent.getComponent().getClassName())) {
                    d.setComponent(new ComponentName(ApplicationHolder.getApplication(), (Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(i)));
                }
                if (intent.getData() != null) {
                    d.setData(intent.getData());
                }
                if (intent.getExtras() != null) {
                    d.putExtras(intent.getExtras());
                }
                Intent intent2 = d;
                intent2.setFlags(intent.getFlags() | intent2.getFlags());
                ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0ij6
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        if (LandingPathCutHookIntentTask.f) {
                            LandingPathCutHookIntentTask.f = false;
                            activity.getWindow().setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MainServiceImpl.createIMainServicebyMonsterPlugin(false).getAppThemeBackgroundResID())));
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
                        if (LandingPathCutHookIntentTask.f) {
                            LandingPathCutHookIntentTask.f = false;
                            activity.setTheme(MainServiceImpl.createIMainServicebyMonsterPlugin(false).getAppThemeResID());
                        }
                    }
                });
                f = true;
                LIZJ(context);
                atomicInteger.compareAndSet(2, 3);
            }
        }
    }

    public static void LIZLLL(Intent intent, Intent intent2) {
        if (intent == null) {
            return;
        }
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN != null) {
            intent.putExtra("origin_activity_referrer", c1251120iYN.LIZIZ);
        }
        intent.putExtra("origin_launched_activity", DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName());
        intent.putExtra("origin_activity_intent", intent2);
    }
}
