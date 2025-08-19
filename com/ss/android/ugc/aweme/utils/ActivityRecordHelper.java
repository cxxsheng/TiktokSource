package com.ss.android.ugc.aweme.utils;

import X.C3152013z;
import X.C840820Wrt;
import Y.AObjectS34S0000000_26;
import Y.ARunnableS362S0100000_26;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ActivityRecordHelper implements Application.ActivityLifecycleCallbacks {
    public static final Companion Companion = new Companion();
    public static final Lazy<ActivityRecordHelper> b = LazyKt__LazyJVMKt.lazy(new AObjectS34S0000000_26(2));
    public final List<WeakReference<Activity>> a = new ArrayList();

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

    public static final class Companion {
        public final void init() {
            get();
        }

        public final ActivityRecordHelper get() {
            if (((Boolean) C3152013z.LIZ.getValue()).booleanValue()) {
                return ActivityRecordHelper.b.getValue();
            }
            return null;
        }
    }

    public ActivityRecordHelper() {
        Thread looperThread;
        if (((Boolean) C3152013z.LIZ.getValue()).booleanValue()) {
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            } else {
                looperThread = null;
            }
            if (threadCurrentThread == looperThread) {
                LIZ();
            } else {
                ThreadUtils.runOnUiThread(new ARunnableS362S0100000_26(this, 10));
            }
        }
    }

    public final void LIZ() {
        Application application;
        Context contextLIZJ = C840820Wrt.LIZJ();
        if ((contextLIZJ instanceof Application) && (application = (Application) contextLIZJ) != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
        Activity[] activityArrLIZ = ActivityUtil.INSTANCE.LIZ();
        if (activityArrLIZ != null) {
            for (Activity activity : activityArrLIZ) {
                if (activity != null) {
                    ((ArrayList) this.a).add(new WeakReference(activity));
                }
            }
        }
    }

    public final void forEachAllActivities(Function1<? super Activity, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj == 0) {
                it.remove();
            } else {
                block.invoke(obj);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((ArrayList) this.a).add(new WeakReference(activity));
    }
}
