package com.ss.android.ugc.aweme.requesttask.idle;

import X.C1297560jlH;
import X.C13WV;
import X.C20135213jf;
import X.C20135513ji;
import X.C20159813nd;
import X.C20159913ne;
import X.C20210913vs;
import Y.AContinuationS271S0000000_40;
import Y.AContinuationS319S0200000_40;
import Y.AContinuationS685S0100000_40;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.experiment.NetRequestGeckoOpt;
import com.ss.android.ugc.aweme.experiment.NetRequestGeckoOptDL;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.player.dasp.DaspPlayerListeners;
import com.ss.android.ugc.aweme.requesttask.idle.GeckoCustomizeRequest;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class GeckoCustomizeRequest implements LegoTask {
    public long a;
    public long b;
    public long c;
    public long d;
    public final String e = "prf_cold_start_flow_cost";
    public final String f = "flow_cost";
    public final String g = "seven_days_in";
    public final String h = "is_first_install_first_start";
    public final String i = "take_background_time_in10min";
    public final String j = "is_flow_opt_open";
    public final String k = "net_available";
    public final String l = "flow_start_data";

    /* renamed from: m, reason: collision with root package name */
    public final String f11965m = "has_ever_trigger_download";
    public C1297560jlH n;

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
        return -1;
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

    @Subscribe
    public final void onEvent(C1297560jlH c1297560jlH) {
        if (c1297560jlH != null && c1297560jlH.LIZ == 0) {
            return;
        }
        C1297560jlH c1297560jlH2 = this.n;
        if (c1297560jlH2 != null) {
            Integer numValueOf = null;
            Integer numValueOf2 = Integer.valueOf(c1297560jlH2.LIZ);
            if (c1297560jlH != null) {
                numValueOf = Integer.valueOf(c1297560jlH.LIZ);
            }
            if (Intrinsics.areEqual(numValueOf2, numValueOf)) {
                return;
            }
        }
        this.n = c1297560jlH;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ABManager.getInstance().getIntValue(true, "gecko_opt_flow_report", 31744, 1) == 1 && (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() || ApmAgent.getServiceSwitch(this.e))) {
                this.b = System.currentTimeMillis();
                Task.delay(600000L).continueWith(new AContinuationS319S0200000_40(this, context, 6), Task.BACKGROUND_EXECUTOR);
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new Observer<Boolean>() { // from class: X.13nc
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(Boolean bool) {
                        if (bool.booleanValue()) {
                            this.a.b = SystemClock.uptimeMillis();
                        } else {
                            this.a.c = SystemClock.uptimeMillis();
                            GeckoCustomizeRequest geckoCustomizeRequest = this.a;
                            geckoCustomizeRequest.d += geckoCustomizeRequest.c - geckoCustomizeRequest.b;
                        }
                    }
                });
            }
            C20159913ne c20159913ne = C20159813nd.LIZ;
            NetworkDancer networkDancerLIZIZ = NetworkDancer.LIZIZ();
            C13WV c13wv = new C13WV() { // from class: X.13vr
                @Override // X.C13WV
                public final void LIZ() {
                }

                @Override // X.C13WV
                public final void LIZJ() {
                }

                @Override // X.C13WV
                public final void LIZLLL() {
                }

                @Override // X.C13WV
                public final void LJFF() {
                }

                @Override // X.C13WV
                public final void LJI() {
                }

                @Override // X.C13WV
                public final void LJII() {
                }

                @Override // X.C13WV
                public final void LJIIIIZZ() {
                }

                @Override // X.C13WV
                public final void LJIIIZ(Bundle bundle) {
                }

                @Override // X.C13WV
                public final void LIZIZ(boolean z) {
                    if (AppContextManager.INSTANCE.isDouyinLite()) {
                        if (!((Boolean) NetRequestGeckoOptDL.LIZ.getValue()).booleanValue()) {
                            return;
                        }
                    } else if (!((Boolean) NetRequestGeckoOpt.LIZ.getValue()).booleanValue()) {
                        return;
                    }
                    if (!z) {
                        return;
                    }
                    GeckoGlobalManager.inst().pauseAllUpdate(SettingsManager.getInstance().getIntValue("gecko_resume_time", 20));
                    Task.delay(PageSessionHandleDelay.DEFAULT).continueWith(new AContinuationS271S0000000_40(7), Task.BACKGROUND_EXECUTOR);
                }
            };
            networkDancerLIZIZ.getClass();
            synchronized (NetworkDancer.LJIILIIL) {
                networkDancerLIZIZ.LJIIIZ.add(c13wv);
            }
            C20210913vs.LIZ = c20159913ne;
            EventBusWrapper.register(this);
            C20135513ji c20135513jiLIZIZ = C20135513ji.LIZIZ();
            c20135513jiLIZIZ.LIZ = context;
            C20135213jf.LIZ().a = c20135513jiLIZIZ;
            DaspPlayerListeners.LIZIZ.add(new DaspPlayerListeners.PlayerDemandListener() { // from class: X.13jj
                @Override // com.ss.android.ugc.aweme.player.dasp.DaspPlayerListeners.PlayerDemandListener
                public final void LIZ(DaspPlayerListeners.PlayerDemandListener.DemandType demandType, int i) {
                    if (demandType == DaspPlayerListeners.PlayerDemandListener.DemandType.Label) {
                        C20135513ji c20135513jiLIZIZ2 = C20135513ji.LIZIZ();
                        c20135513jiLIZIZ2.getClass();
                        int i2 = C154000bf.LIZ;
                        if (i2 != 0) {
                            if (i == 2) {
                                c20135513jiLIZIZ2.LIZ(false);
                                if (!c20135513jiLIZIZ2.LIZIZ.get()) {
                                    Task.delay(i2).continueWithTask(new AContinuationS685S0100000_40(c20135513jiLIZIZ2, 17), Task.BACKGROUND_EXECUTOR);
                                }
                                c20135513jiLIZIZ2.LIZIZ.compareAndSet(false, true);
                                C20135513ji.LJ = i;
                                return;
                            }
                            if ((i != 1 && i != 0) || C20135513ji.LJ != 2 || c20135513jiLIZIZ2.LIZIZ.get()) {
                                return;
                            }
                            c20135513jiLIZIZ2.LIZJ();
                            C20135513ji.LJ = i;
                        }
                    }
                }
            });
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
