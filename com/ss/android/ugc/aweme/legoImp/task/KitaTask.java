package com.ss.android.ugc.aweme.legoImp.task;

import X.AnonymousClass0106;
import X.C02P6;
import X.C1IIL;
import X.C657302ae;
import X.C662402bT;
import X.C662702bW;
import X.C684902f6;
import X.C685002f7;
import X.C685202f9;
import X.C685602fD;
import X.C978530bSi;
import X.ChoreographerFrameCallbackC685102f8;
import X.ChoreographerFrameCallbackC685302fA;
import X.InterfaceC1268560j0V;
import X.InterfaceC152700bS;
import X.InterfaceC657702ai;
import X.InterfaceC685402fB;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.experiment.CommitOptAB;
import com.ss.android.ugc.aweme.experiment.CommitOptSceneAB;
import com.ss.android.ugc.aweme.experiment.KitaAnimationCallAB;
import com.ss.android.ugc.aweme.experiment.KitaBlockReliefExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.extension.DisposalAction;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.KitaTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class KitaTask implements LegoTask {
    public boolean a;
    public Choreographer.FrameCallback d;
    public final ChoreographerFrameCallbackC685302fA b = new Choreographer.FrameCallback() { // from class: X.02fA
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            C685602fD c685602fD = CommitOptSceneAB.LIZ;
            KitaTask kitaTask = this.a;
            kitaTask.a = true;
            Choreographer.FrameCallback frameCallback = kitaTask.d;
            if (frameCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realCallback");
                frameCallback = null;
            }
            frameCallback.doFrame(j);
            this.a.a = false;
        }
    };
    public final ChoreographerFrameCallbackC685102f8 c = new Choreographer.FrameCallback() { // from class: X.02f8
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            Choreographer.FrameCallback frameCallback = null;
            if (CommitOptSceneAB.LIZJ) {
                Choreographer choreographer = Choreographer.getInstance();
                Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
                Choreographer.FrameCallback frameCallback2 = this.a.d;
                if (frameCallback2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realCallback");
                } else {
                    frameCallback = frameCallback2;
                }
                C2272091Dpk.LIZ(choreographer, frameCallback);
                return;
            }
            Choreographer.FrameCallback frameCallback3 = this.a.d;
            if (frameCallback3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realCallback");
            } else {
                frameCallback = frameCallback3;
            }
            frameCallback.doFrame(j);
        }
    };
    public final C684902f6 e = new InterfaceC657702ai() { // from class: X.02f6
        @Override // X.InterfaceC657702ai
        public final /* synthetic */ boolean intercept() {
            return true;
        }

        @Override // X.InterfaceC657702ai
        public final void onError() {
            this.LIZ.g.LIZIZ.getValue();
        }

        @Override // X.InterfaceC657702ai
        public final void LIZ(Choreographer.FrameCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            KitaTask kitaTask = this.LIZ;
            kitaTask.d = callback;
            if (CommitOptSceneAB.LIZJ) {
                if (kitaTask.a) {
                    Choreographer.getInstance().postFrameCallback(this.LIZ.c);
                    return;
                }
                Choreographer choreographer = Choreographer.getInstance();
                Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
                Choreographer.FrameCallback frameCallback = this.LIZ.d;
                if (frameCallback == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("realCallback");
                    frameCallback = null;
                }
                C2272091Dpk.LIZ(choreographer, frameCallback);
                return;
            }
            Choreographer.getInstance().postFrameCallback(this.LIZ.b);
        }

        @Override // X.InterfaceC657702ai
        public final void LIZIZ(Object origin, Method method, Choreographer.FrameCallback callback) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(callback, "callback");
            LIZ(callback);
        }
    };
    public final C685002f7 f = new InterfaceC657702ai() { // from class: X.02f7
        @Override // X.InterfaceC657702ai
        public final /* synthetic */ boolean intercept() {
            return true;
        }

        @Override // X.InterfaceC657702ai
        public final void onError() {
            this.LIZ.g.LIZIZ.getValue();
        }

        @Override // X.InterfaceC657702ai
        public final void LIZ(Choreographer.FrameCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Choreographer choreographer = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
            C2272091Dpk.LIZ(choreographer, callback);
        }

        @Override // X.InterfaceC657702ai
        public final void LIZIZ(Object origin, Method method, Choreographer.FrameCallback callback) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(callback, "callback");
            LIZ(callback);
        }
    };
    public final DisposalAction g = new DisposalAction((KitaTask$printSupportLog$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.KitaTask$printSupportLog$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            CrashlyticsWrapper.logException(new Exception("ValueAnimatorProxyNPE"));
            return Unit.INSTANCE;
        }
    });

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final boolean zBooleanValue = ((Boolean) KitaAnimationCallAB.LIZ.getValue()).booleanValue();
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && (((Number) CommitOptAB.LIZ.getValue()).intValue() & 1) == 1) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.KitaTask.run.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    try {
                        if (((C685602fD) CommitOptSceneAB.LIZIZ.getValue()).LIZJ()) {
                            C684902f6 c684902f6 = KitaTask.this.e;
                            C662402bT.LJ = zBooleanValue;
                            C657302ae.LIZJ(c684902f6);
                        } else {
                            C685002f7 c685002f7 = KitaTask.this.f;
                            C662402bT.LJ = zBooleanValue;
                            C657302ae.LIZJ(c685002f7);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.KitaTask$run$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return Unit.INSTANCE;
                }
            };
            c978530bSi.getClass();
            C978530bSi.LIZJ(function0);
        }
        Lazy lazy = CommitOptAB.LIZ;
        final int i2 = InterfaceC685402fB.LIZ;
        if (i2 > 0) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = Boolean.TRUE;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            boolean zBooleanValue2 = ((Boolean) callScope.getCallResult().value).booleanValue();
            if (InterfaceC152700bS.LIZ && i >= 34) {
                C662702bW.LIZIZ = true;
                synchronized (C662702bW.LIZJ) {
                    if (C662702bW.LIZ) {
                        try {
                            C662702bW.LIZ = false;
                            C662402bT.LIZ = Boolean.FALSE;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.Kita", "dis4", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
            C662702bW.LIZ(i2, currentActivity, zBooleanValue2, zBooleanValue);
            C662702bW.LIZLLL = (ArrayList) SettingsManager.getInstance().getValueSafely("kita_disable_activity_name", ArrayList.class, AnonymousClass0106.LIZ);
            if (!C1IIL.LJ()) {
                Lazy lazy2 = KitaBlockReliefExp.LIZIZ;
                if (((C685202f9) lazy2.getValue()).LIZIZ()) {
                    final int iLIZJ = ((C685202f9) lazy2.getValue()).LIZJ();
                    final int iLIZLLL = ((C685202f9) lazy2.getValue()).LIZLLL();
                    final float fLIZ = ((C685202f9) lazy2.getValue()).LIZ();
                    final long jLJ = ((C685202f9) lazy2.getValue()).LJ();
                    if (iLIZLLL != 1 || iLIZJ != i2) {
                        BlockCheckServiceImpl.LJI().LJ(new InterfaceC1268560j0V() { // from class: X.02ex
                            @Override // X.InterfaceC1268560j0V
                            public final void LJJIL(C1263970it6 profile) {
                                Intrinsics.checkNotNullParameter(profile, "profile");
                                if (profile.LIZ != 2 && profile.LJI >= fLIZ) {
                                    KitaTask kitaTask = this;
                                    final int i3 = i2;
                                    final int i4 = iLIZLLL;
                                    final int i5 = iLIZJ;
                                    long j = jLJ;
                                    kitaTask.getClass();
                                    if (i4 == 1) {
                                        C662402bT.LIZ(i5);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("StrategyAI-start: ");
                                        sb.append(i3);
                                        sb.append(" -> ");
                                        sb.append(i5);
                                        StringBuilderCache.release(sb);
                                    } else {
                                        C662702bW.LIZJ();
                                    }
                                    LegoExecutor.INSTANCE.getUIResource().postDelayed(new Runnable() { // from class: X.02bY
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (i4 == 1) {
                                                C662402bT.LIZ(i3);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("StrategyAI-restore: ");
                                                sb2.append(i5);
                                                sb2.append(" -> ");
                                                sb2.append(i3);
                                                StringBuilderCache.release(sb2);
                                                return;
                                            }
                                            C662702bW.LIZLLL();
                                        }
                                    }, j);
                                }
                            }
                        });
                    }
                }
            }
        }
        C02P6.LIZJ(3);
    }
}
