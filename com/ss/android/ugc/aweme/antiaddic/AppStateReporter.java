package com.ss.android.ugc.aweme.antiaddic;

import X.AnonymousClass1403;
import X.C1277200jER;
import X.C19512111Fk;
import X.C197500ig;
import X.InterfaceC1277160jEN;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.net.ConnectivityManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.experiment.EcsdkAsyncInitOptAB;
import com.ss.android.ugc.aweme.degrade.experiment.EcsdkServiceLazyInitOptAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.services.HomeMainServiceImpl;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppStateReporter implements InterfaceC1277160jEN, AnonymousClass1403 {
    public static AppStateReporter e;
    public volatile boolean a;
    public final List<InterfaceC1277160jEN> b = new CopyOnWriteArrayList();
    public final byte[] c = new byte[0];
    public volatile boolean d = false;

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        boolean zPush = SceneContextTracker.push(this, "onAppEnterBackGround", "business");
        try {
            LIZIZ();
        } finally {
            SceneContextTracker.pop(zPush);
        }
    }

    /* loaded from: classes.dex */
    public class InitTask implements LegoTask {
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
            return WorkType.BACKGROUND;
        }

        public InitTask() {
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            AppStateReporter.this.LJII(true);
        }
    }

    public static AppStateReporter LJI() {
        if (e == null) {
            synchronized (AppStateReporter.class) {
                if (e == null) {
                    e = new AppStateReporter();
                }
            }
        }
        return e;
    }

    public final void LIZLLL() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new InitTask());
        taskTransaction.commit();
    }

    public final void LIZIZ() {
        LJII(false);
        synchronized (AppStateReporter.class) {
            Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
            while (it.hasNext()) {
                InterfaceC1277160jEN interfaceC1277160jEN = (InterfaceC1277160jEN) it.next();
                if (interfaceC1277160jEN != null) {
                    interfaceC1277160jEN.onAppEnterBackGround();
                }
            }
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        boolean zPush = SceneContextTracker.push(this, "onAppEnterForeground", "business");
        try {
            LJII(false);
            synchronized (AppStateReporter.class) {
                Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
                while (it.hasNext()) {
                    InterfaceC1277160jEN interfaceC1277160jEN = (InterfaceC1277160jEN) it.next();
                    if (interfaceC1277160jEN != null) {
                        interfaceC1277160jEN.onAppEnterForeground();
                    }
                }
            }
        } finally {
            SceneContextTracker.pop(zPush);
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
        LJII(false);
        synchronized (AppStateReporter.class) {
            Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
            while (it.hasNext()) {
                InterfaceC1277160jEN interfaceC1277160jEN = (InterfaceC1277160jEN) it.next();
                if (interfaceC1277160jEN != null) {
                    interfaceC1277160jEN.onMainActivityResumed();
                }
            }
        }
    }

    public final void LJ() {
        System.currentTimeMillis();
        InitAllServiceDefaultImpl.LJJI().LJIIL();
        LJI().LIZJ(ComplianceServiceProvider.antiAddictionService().LJJJ());
        LJI().LIZJ(new InterfaceC1277160jEN() { // from class: X.0HST
            public static volatile boolean a;

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            static {
                new Object() { // from class: X.0HSU
                };
                a = true;
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                try {
                    if (AccountProxyService.userService() == null || a) {
                        a = false;
                        return;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.new20.uti.bac11", "oappenfor3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                a = false;
                try {
                    Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("connectivity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    NetworkStateManager.getInstance().LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.new20.uti.bac11", "unet1wor", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        });
        LJI().LIZJ(C19512111Fk.LIZIZ.createUpdateUserInfoTimeWatcher());
        LJI().LIZJ(ComplianceServiceProvider.teenModeService().provideTeenModeBackGround());
        LJI().LIZJ(MuteModeService.LIZIZ.LJI());
        AppStateReporter appStateReporterLJI = LJI();
        appStateReporterLJI.LIZJ(HomeMainServiceImpl.createHomeMainServicebyMonsterPlugin(false).getOpenAppBackLogWatcher());
        if (!((Boolean) EcsdkAsyncInitOptAB.LIZ.getValue()).booleanValue() && !TeenQualityServiceProxy.INSTANCE.LIZIZ()) {
            if (((Boolean) EcsdkServiceLazyInitOptAB.LIZ.getValue()).booleanValue()) {
                appStateReporterLJI.LIZJ(new C1277200jER());
                return;
            } else {
                appStateReporterLJI.LIZJ(CommerceService.createICommerceServicebyMonsterPlugin(false).getAppLifecycleObserver());
                return;
            }
        }
        Task.callInBackground(new ACallableS414S0100000_27(appStateReporterLJI, 44));
    }

    @Override // X.AnonymousClass1403
    public final void LIZ(InterfaceC1277160jEN interfaceC1277160jEN) {
        synchronized (AppStateReporter.class) {
            ((CopyOnWriteArrayList) this.b).remove(interfaceC1277160jEN);
        }
    }

    @Override // X.AnonymousClass1403
    public final void LIZJ(InterfaceC1277160jEN interfaceC1277160jEN) {
        synchronized (AppStateReporter.class) {
            if (interfaceC1277160jEN != null) {
                if (!((CopyOnWriteArrayList) this.b).contains(interfaceC1277160jEN)) {
                    ((CopyOnWriteArrayList) this.b).add(interfaceC1277160jEN);
                }
            }
        }
    }

    public final void LJFF(boolean z) {
        if (!this.a) {
            if (z && this.d) {
                return;
            }
            synchronized (this.c) {
                this.d = true;
                if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
                    LJ();
                }
                this.d = false;
                this.a = true;
            }
        }
    }

    public final void LJII(boolean z) {
        if (C197500ig.LIZ) {
            LJFF(z);
            return;
        }
        synchronized (this) {
            if (this.a) {
                return;
            }
            if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
                LJ();
            }
            this.a = true;
        }
    }
}
