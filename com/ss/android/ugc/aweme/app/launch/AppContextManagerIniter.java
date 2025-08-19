package com.ss.android.ugc.aweme.app.launch;

import X.C1233200i5T;
import X.C1A36;
import android.app.Application;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.libcore.perfcollector.ScalpelTaskPerfCollector;
import com.ss.android.ugc.aweme.app.launch.AppContextManagerIniter;
import com.ss.android.ugc.aweme.experiment.TaskAfterBootFinishPriorityDegradeExperiment;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.lego.component.LegoResult;
import com.ss.android.ugc.aweme.lego.component.MetricsLogger;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.ThreadPoolService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS404S0000000_45;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppContextManagerIniter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(423));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(422));
    public static C1233200i5T LIZJ;

    public static Keva LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0iD3] */
    public static MetricsLogger LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new MetricsLogger<LegoResult>() { // from class: X.0iD3
                public final boolean LIZ = AppContextManagerIniter.LIZ().getBoolean("slow_launch_monitor", false);

                @Override // com.ss.android.ugc.aweme.lego.component.MetricsLogger
                public final void end(LegoResult legoResult) {
                    LegoResult legoResult2 = legoResult;
                    if (legoResult2 != null) {
                        C997103oM.LIZ.LJI(legoResult2.getComponentName(), false);
                        if (this.LIZ) {
                            ScalpelTaskPerfCollector.LIZIZ.LJI(legoResult2.getEnd(), SystemClock.currentThreadTimeMillis(), legoResult2.getComponentName());
                        }
                        String componentName = legoResult2.getComponentName();
                        C1286050jSi c1286050jSi = C1284600jQN.LIZ;
                        if (c1286050jSi != null) {
                            c1286050jSi.LIZ("launch", componentName);
                        }
                    }
                    TaskAfterBootFinishPriorityDegradeExperiment.LIZJ();
                }

                @Override // com.ss.android.ugc.aweme.lego.component.MetricsLogger
                public final void start(LegoResult legoResult) {
                    LegoResult legoResult2 = legoResult;
                    if (legoResult2 != null) {
                        C997103oM.LIZ.LIZLLL(legoResult2.getComponentName(), false);
                        if (this.LIZ) {
                            ScalpelTaskPerfCollector.LIZIZ.LJFF(legoResult2.getStart(), SystemClock.currentThreadTimeMillis(), legoResult2.getComponentName(), legoResult2.getThreadName());
                        }
                        String componentName = legoResult2.getComponentName();
                        C1286050jSi c1286050jSi = C1284600jQN.LIZ;
                        if (c1286050jSi != null) {
                            c1286050jSi.LIZLLL("launch", componentName);
                        }
                    }
                    TaskAfterBootFinishPriorityDegradeExperiment.LIZIZ();
                }
            };
        }
        return (MetricsLogger) callScope.getCallResult().value;
    }

    public static TransmitThreadPoolExecutor LIZIZ() {
        TaskScheduleExperiment taskScheduleExperiment = TaskScheduleExperiment.INSTANCE;
        if (taskScheduleExperiment.getEnable()) {
            if (taskScheduleExperiment.getHighThreadSize() > 0) {
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(taskScheduleExperiment.getHighThreadSize(), taskScheduleExperiment.getHighThreadSize(), 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ThreadPoolService.INSTANCE.createPriorityThreadFactory(11));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                return transmitThreadPoolExecutor;
            }
            return new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), ThreadPoolService.INSTANCE.createPriorityThreadFactory(11));
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public static void LIZJ(Application app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        AFLambdaS404S0000000_45 init = AFLambdaS404S0000000_45.get$arr$(1);
        Intrinsics.checkNotNullParameter(init, "init");
        C1A36 c1a36 = new C1A36();
        c1a36.LIZ = app2;
        init.invoke(c1a36);
        AppContextManager.INSTANCE.init(c1a36);
        FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
        if (flavorConfig.getFlavor() == -1) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                flavorConfig.setFlavor(0);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }
}
