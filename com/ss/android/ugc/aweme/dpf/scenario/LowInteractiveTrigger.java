package com.ss.android.ugc.aweme.dpf.scenario;

import X.C1IB5;
import X.C1IB7;
import Y.AConsumerS139S0100000_52;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;

/* loaded from: classes49.dex */
public final class LowInteractiveTrigger {
    public static LowInteractiveScenario LIZ;
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();

    public static void LIZ() {
        if (LIZ == null) {
            LIZ = new LowInteractiveScenario((C1IB5) LowInteractiveParamAB.LIZIZ.getValue());
        }
        CompositeDisposable compositeDisposable = LIZIZ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        compositeDisposable.add(appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS139S0100000_52((Function1) AFLambdaS412S0000000_52.get$arr$(24), 17)));
        compositeDisposable.add(appMonitor.getActivityStartedOb().filter(new C1IB7(AFLambdaS358S0000000_6.get$arr$(274))).subscribe(new AConsumerS139S0100000_52((Function1) AFLambdaS412S0000000_52.get$arr$(25), 17)));
        compositeDisposable.add(appMonitor.getActivityStoppedOb().filter(new C1IB7(AFLambdaS358S0000000_6.get$arr$(275))).subscribe(new AConsumerS139S0100000_52((Function1) AFLambdaS412S0000000_52.get$arr$(26), 17)));
        LowInteractiveScenario lowInteractiveScenario = LIZ;
        if (lowInteractiveScenario != null) {
            lowInteractiveScenario.LJJJJI();
        }
    }
}
