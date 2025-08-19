package com.ss.android.ugc.aweme.power.util;

import X.C0X56;
import X.C189400hN;
import X.C20038213Lt;
import X.C20152713mU;
import X.C709802j7;
import Y.ACallableS427S0100000_40;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Choreographer;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.power.frame.DynamicFrameRate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes36.dex */
public class BatteryLifeCycle implements LifecycleAutoRegisterCallback {
    public Choreographer choreographer;
    public WeakReference<Activity> mCurrentActivity;

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterForeground(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        return C709802j7.LIZIZ();
    }

    public static /* synthetic */ Object lambda$onActivityPaused$1(Activity activity) {
        ApmAgent.stopCollectCurrent(activity.getClass().getSimpleName());
        return null;
    }

    public static /* synthetic */ Object lambda$onActivityResumed$0(Activity activity) {
        ApmAgent.startCollectCurrent(activity.getClass().getSimpleName());
        return null;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C20152713mU c20152713mULJI = C20152713mU.LJI();
        c20152713mULJI.f.remove(activity.getClass().getName());
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Task.call(new ACallableS427S0100000_40(activity, 47), MobClickHelper.getExecutorService());
        WeakReference<Activity> weakReference = this.mCurrentActivity;
        if (weakReference != null && weakReference.get() != null && activity == this.mCurrentActivity.get()) {
            this.mCurrentActivity = null;
            DynamicFrameRate dynamicFrameRateLIZ = DynamicFrameRate.LIZ();
            synchronized (dynamicFrameRateLIZ) {
                dynamicFrameRateLIZ.s = null;
            }
            C20152713mU.LJI().LJIIIZ(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = C189400hN.LIZ;
        if ((i == 2 || i == 3) && C0X56.n && "com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity".equals(activity.getClass().getName())) {
            C20038213Lt.LIZ().LIZIZ(0L, new Runnable() { // from class: X.0X4z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Keva keva = C0X56.b;
                    C0X55.LIZ();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Task.call(new ACallableS427S0100000_40(activity, 46), MobClickHelper.getExecutorService());
        if (this.choreographer == null) {
            this.choreographer = Choreographer.getInstance();
            DynamicFrameRate.LIZ().v = this.choreographer;
        }
        C20152713mU c20152713mULJI = C20152713mU.LJI();
        String name = activity.getClass().getName();
        if (!TextUtils.equals(name, c20152713mULJI.d)) {
            c20152713mULJI.e = c20152713mULJI.d;
            c20152713mULJI.d = name;
            c20152713mULJI.g = c20152713mULJI.LJII(name);
            c20152713mULJI.LJIIL(C20152713mU.u);
        }
        this.mCurrentActivity = new WeakReference<>(activity);
        DynamicFrameRate dynamicFrameRateLIZ = DynamicFrameRate.LIZ();
        WeakReference<Activity> weakReference = this.mCurrentActivity;
        synchronized (dynamicFrameRateLIZ) {
            if (weakReference == null) {
                dynamicFrameRateLIZ.s = null;
            } else {
                dynamicFrameRateLIZ.s = weakReference;
            }
        }
        C20152713mU.LJI().LJIIIZ(this.mCurrentActivity);
    }
}
