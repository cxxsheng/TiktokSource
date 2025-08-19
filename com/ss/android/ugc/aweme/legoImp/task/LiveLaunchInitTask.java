package com.ss.android.ugc.aweme.legoImp.task;

import X.C1251120iYN;
import X.C1251150iYQ;
import X.C372501Qa;
import X.C395190FUs;
import X.InterfaceC1238350iDm;
import X.InterfaceC1238460iDx;
import X.InterfaceC1239440iFX;
import X.RunnableC1238040iDH;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.condition.FirstFrameCondition;
import com.ss.android.ugc.aweme.legoImp.task.LiveLaunchInitTask;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LiveLaunchInitTask implements LegoTask {
    public static final /* synthetic */ int c = 0;
    public final boolean a;
    public Disposable b;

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

    public static final class LiveFirstFrameInitTask implements LegoTask {
        public final long a;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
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

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final Condition getCondition() {
            return FirstFrameCondition.INSTANCE;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BACKGROUND;
        }

        public LiveFirstFrameInitTask(long j) {
            this.a = j;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            long j = this.a;
            if (j > 0) {
                LiveScenesInitManager.LIZ().schedule(new RunnableC1238040iDH(8), j, TimeUnit.MILLISECONDS);
            } else {
                LiveScenesInitManager.LIZIZ(8, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (this.a) {
                t2 = WorkType.BOOT_FINISH;
            } else {
                t2 = WorkType.BACKGROUND;
            }
            callResult.value = t2;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    public LiveLaunchInitTask(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.0iDZ] */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0iDl] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final boolean z;
        final Application application;
        C1251120iYN c1251120iYN;
        boolean z2;
        if (!LiveInitOptNewAB.LJFF()) {
            return;
        }
        final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (LiveInitOptNewAB.LIZLLL()) {
            InterfaceC1238350iDm interfaceC1238350iDm = new InterfaceC1238350iDm() { // from class: X.0iDd
                @Override // X.InterfaceC1238350iDm
                public final void LIZ(int i, int i2, InterfaceExecutorC1238370iDo interfaceExecutorC1238370iDo) {
                    String str;
                    ILiveOuterService iLiveOuterService;
                    ILiveOuterService iLiveOuterService2;
                    InterfaceC1238350iDm.LIZ.getClass();
                    switch (i) {
                        case 1:
                            str = "SCENES_LAUNCHER";
                            break;
                        case 2:
                            str = "SCENES_NOT_MAIN_LAUNCH";
                            break;
                        case 3:
                            str = "SCENES_BOOT_FINISH";
                            break;
                        case 4:
                            str = "SCENES_LIVE_BOOT";
                            break;
                        case 5:
                            str = "SCENES_LIVE_PREVIEW";
                            break;
                        case 6:
                            str = "SCENES_LIVE_ENTRANCE";
                            break;
                        case 7:
                            str = "SCENES_LEAVE_RECOMMEND";
                            break;
                        case 8:
                            str = "SCENES_FIRST_FRAME";
                            break;
                        case 9:
                            str = "SCENES_APP_ENTER_FOREGROUND";
                            break;
                        case 10:
                            str = "SCENES_LIVE_INIT_FULL";
                            break;
                        case 11:
                            str = "SCENES_LIVE_INIT_SECOND_PHASE";
                            break;
                        case 12:
                            str = "SCENES_LIVE_INIT_LOADING_PHASE";
                            break;
                        case 13:
                            str = "SCENES_LIVE_INIT_WINDOW_FOCUS";
                            break;
                        case 14:
                            str = "SCENES_LIVE_INIT_COMBINE_SETTING";
                            break;
                        default:
                            str = "";
                            break;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LiveLaunchInitTask liveLaunchInitTask = this;
                            Disposable disposable = liveLaunchInitTask.b;
                            if (disposable != null) {
                                disposable.dispose();
                                liveLaunchInitTask.b = null;
                            }
                            C917670ZsY c917670ZsY = new C917670ZsY();
                            if (interfaceExecutorC1238370iDo != null) {
                                c917670ZsY.LIZ = interfaceExecutorC1238370iDo;
                                interfaceExecutorC1238370iDo.LJ();
                            }
                            c917670ZsY.LIZIZ = str;
                            ILiveOuterService iLiveOuterService3 = iLiveOuterServiceLLLLLLIL;
                            if (iLiveOuterService3 != null) {
                                iLiveOuterService3.LLJJL(c917670ZsY);
                            }
                            boolean z3 = C155300bs.LIZ;
                            if (C155300bs.LIZ && (iLiveOuterService2 = iLiveOuterServiceLLLLLLIL) != null) {
                                iLiveOuterService2.LLJJLIIIJLLLLLLLZ();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (C332701As.LIZ || (iLiveOuterService = iLiveOuterServiceLLLLLLIL) == null) {
                        return;
                    }
                    iLiveOuterService.LJLIIL(str);
                }
            };
            AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
            LiveScenesInitManager.LIZIZ = interfaceC1238350iDm;
            if (iLiveOuterServiceLLLLLLIL != 0) {
                iLiveOuterServiceLLLLLLIL.LLJ(new InterfaceC1239440iFX() { // from class: X.0iDl
                    @Override // X.InterfaceC1239440iFX
                    public final void LIZ(float f) {
                        AtomicInteger atomicInteger2 = LiveScenesInitManager.LIZ;
                        Object obj = LiveScenesInitManager.LIZLLL;
                        synchronized (obj) {
                            LiveScenesInitManager.LIZJ = f;
                            obj.notifyAll();
                        }
                    }
                });
            }
            if ((LiveInitOptNewAB.LIZIZ().LIZLLL() & 64) > 0 && iLiveOuterServiceLLLLLLIL != 0) {
                iLiveOuterServiceLLLLLLIL.LJIIIZ(new InterfaceC1238460iDx() { // from class: X.0iDZ
                    @Override // X.InterfaceC1238460iDx
                    public final void LIZ(String str, boolean z3) {
                        C1251120iYN c1251120iYN2 = C1251150iYQ.LIZLLL;
                        if ((c1251120iYN2 == null || c1251120iYN2.LJ()) && !z3) {
                            if ((TextUtils.equals("SCENES_WITH_INIT", str) || TextUtils.isEmpty(str)) && !Lego.INSTANCE.isBootFinish()) {
                                Ensure.ensureNotReachHere(new RuntimeException(), "may unexpected live init call");
                            }
                        }
                    }
                });
            }
        }
        if (this.a) {
            if (!LiveInitOptNewAB.LJI() || LiveInitOptNewAB.LJ(4)) {
                LiveScenesInitManager.LIZIZ(3, null);
                return;
            }
            return;
        }
        if (iLiveOuterServiceLLLLLLIL.LJJIZ()) {
            iLiveOuterServiceLLLLLLIL.LLJJI();
        }
        if (!((Boolean) LiveInitOptNewAB.LJ.getValue()).booleanValue() || (LiveInitOptNewAB.LIZJ().LIZ() & 1) <= 0) {
            LiveScenesInitManager.LIZIZ(1, null);
        }
        if (LiveInitOptNewAB.LJ(512)) {
            LiveScenesInitManager.LIZIZ(10, null);
            return;
        }
        if (!C372501Qa.LIZIZ.LJFF() && ((!LiveInitOptNewAB.LJI() || (LiveInitOptNewAB.LIZJ().LJI() & 2) > 0) && (c1251120iYN = C1251150iYQ.LIZLLL) != null && c1251120iYN.LIZJ)) {
            if ((LiveInitOptNewAB.LIZIZ().LIZLLL() & 32) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 ? !(TextUtils.isEmpty(c1251120iYN.LJII) ? c1251120iYN.LJ() : Intrinsics.areEqual(c1251120iYN.LJII, "com.ss.android.ugc.aweme.main.MainActivity") || Intrinsics.areEqual(c1251120iYN.LJII, "com.ss.android.ugc.aweme.splash.SplashActivity")) : !(Intrinsics.areEqual(c1251120iYN.LJII, "com.ss.android.ugc.aweme.main.MainActivity") || Intrinsics.areEqual(c1251120iYN.LJII, "com.ss.android.ugc.aweme.splash.SplashActivity"))) {
                LiveScenesInitManager.LIZIZ(2, null);
                return;
            }
        }
        final long j = 0;
        if (LiveInitOptNewAB.LJ(1024)) {
            long jLJFF = LiveInitOptNewAB.LIZJ().LJFF();
            if (jLJFF > 0) {
                LiveScenesInitManager.LIZ().schedule(new Runnable() { // from class: X.0iDb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iDc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LiveScenesInitManager.LIZIZ(11, null);
                            }
                        });
                    }
                }, jLJFF, TimeUnit.MILLISECONDS);
                return;
            }
        }
        if (LiveInitOptNewAB.LJ(128)) {
            long jLIZIZ = LiveInitOptNewAB.LIZJ().LIZIZ();
            Lego lego = Lego.INSTANCE;
            if (jLIZIZ <= 0) {
                jLIZIZ = 0;
            }
            lego.commit(new LiveFirstFrameInitTask(jLIZIZ));
        }
        if (LiveInitOptNewAB.LJ(256)) {
            final long jLIZLLL = (LiveInitOptNewAB.LIZJ().LIZLLL() % 10000) * 1000;
            final long jLIZLLL2 = LiveInitOptNewAB.LIZJ().LIZLLL() / 10000;
            if (jLIZLLL <= 0) {
                jLIZLLL = 120000;
            }
            if (jLIZLLL2 <= 0) {
                jLIZLLL2 = 0;
            }
            this.b = AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() { // from class: X.0iDJ
                public long a = System.currentTimeMillis();

                @Override // io.reactivex.functions.Consumer
                public final void accept(Boolean bool) {
                    if (!bool.booleanValue()) {
                        if (System.currentTimeMillis() - this.a >= jLIZLLL) {
                            long j2 = jLIZLLL2;
                            if (j2 > 0) {
                                LiveScenesInitManager.LIZ().schedule(new RunnableC1238040iDH(9), j2, TimeUnit.MILLISECONDS);
                            } else {
                                ThreadPoolHelper.getIOExecutor().execute(new RunnableC1238070iDK(9));
                            }
                            LiveLaunchInitTask liveLaunchInitTask = this;
                            Disposable disposable = liveLaunchInitTask.b;
                            if (disposable != null) {
                                disposable.dispose();
                                liveLaunchInitTask.b = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.a = System.currentTimeMillis();
                }
            });
        }
        if (!LiveInitOptNewAB.LJ(4096)) {
            return;
        }
        if ((LiveInitOptNewAB.LIZJ().LIZJ() & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        LiveInitOptNewAB.LIZJ().LIZJ();
        long jLIZJ = LiveInitOptNewAB.LIZJ().LIZJ() / 10000;
        if (jLIZJ > 0) {
            j = jLIZJ;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C395190FUs() { // from class: X.0iDM
            @Override // X.C395190FUs, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                application.unregisterActivityLifecycleCallbacks(this);
                if (!MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity)) {
                    return;
                }
                if (z) {
                    FeedCacheLoader.LIZ.getClass();
                    if (FeedCacheLoader.LJIIJ()) {
                        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                        final long j2 = j;
                        iOExecutor.execute(new Runnable() { // from class: X.0iDL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                FeedCacheLoader.LIZ.getClass();
                                if (FeedCacheLoader.LJI(true)) {
                                    long j3 = j2;
                                    if (j3 > 0) {
                                        LiveScenesInitManager.LIZ().schedule(new RunnableC1238040iDH(13), j3, TimeUnit.MILLISECONDS);
                                    } else {
                                        ThreadPoolHelper.getIOExecutor().execute(new RunnableC1238070iDK(13));
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                long j3 = j;
                if (j3 > 0) {
                    LiveScenesInitManager.LIZ().schedule(new RunnableC1238040iDH(13), j3, TimeUnit.MILLISECONDS);
                } else {
                    ThreadPoolHelper.getIOExecutor().execute(new RunnableC1238070iDK(13));
                }
            }
        });
    }
}
