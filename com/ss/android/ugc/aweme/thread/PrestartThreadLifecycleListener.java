package com.ss.android.ugc.aweme.thread;

import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.PageCreatePrestartThreadExp;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PrestartThreadLifecycleListener implements Application.ActivityLifecycleCallbacks {
    public static final PrestartThreadLifecycleListener a = new PrestartThreadLifecycleListener();
    public static IAdaptiveController b;
    public static boolean c;
    public static boolean d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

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
    public final void onActivityPreStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPreStarted(activity);
        if (d) {
            LIZIZ(PageCreatePrestartThreadExp.LIZ() % 100);
        }
    }

    public static void LIZIZ(int i) {
        boolean z;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareCount: ");
        sb.append(i);
        sb.append("  ");
        if (b == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        log.d("PrestartThread", StringBuilderCache.release(sb));
        IAdaptiveController iAdaptiveController = b;
        if (iAdaptiveController != null) {
            iAdaptiveController.prepareBuffer(i);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPreCreated(activity, bundle);
        if (!c) {
            LIZIZ((PageCreatePrestartThreadExp.LIZ() / 100) % 100);
        }
    }

    public final void LIZ(IAdaptiveController iAdaptiveController, Function1<? super Function0<Unit>, Unit> startActivityRegister) {
        boolean z;
        Intrinsics.checkNotNullParameter(startActivityRegister, "startActivityRegister");
        b = iAdaptiveController;
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(101), 69));
        if (PageCreatePrestartThreadExp.LIZ() >= 10000) {
            z = true;
        } else {
            z = false;
        }
        c = z;
        MapModeKtxKt.runOnUiThread(this, 0L, AFLambdaS325S0000000_27.get$arr$(1395));
        if (c) {
            startActivityRegister.invoke(AFLambdaS325S0000000_27.get$arr$(1396));
        }
    }
}
