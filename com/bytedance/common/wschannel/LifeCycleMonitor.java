package com.bytedance.common.wschannel;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes44.dex */
public class LifeCycleMonitor implements Application.ActivityLifecycleCallbacks {
    public static WeakHandler sHandler;
    public boolean mAppAlive;
    public AppStateListener mListener;
    public Runnable mRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.LifeCycleMonitor.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            Logger.debug();
            LifeCycleMonitor lifeCycleMonitor = LifeCycleMonitor.this;
            if (lifeCycleMonitor.mAppAlive) {
                lifeCycleMonitor.mAppAlive = false;
                AppStateListener appStateListener = lifeCycleMonitor.mListener;
                if (appStateListener != null) {
                    appStateListener.onEnterToBackground();
                }
            }
        }
    };

    public interface AppStateListener {
        void onEnterToBackground();

        void onEnterToForeground();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: com.bytedance.common.wschannel.LifeCycleMonitor.1
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "LifeCycleMonitor_<clinit>_sHandler");
        sHandler = weakHandler;
    }

    public void setAppStateChangedListener(AppStateListener appStateListener) {
        this.mListener = appStateListener;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.mAppAlive) {
            sHandler.postDelayed(this.mRunnable, PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (!this.mAppAlive) {
            this.mAppAlive = true;
            AppStateListener appStateListener = this.mListener;
            if (appStateListener != null) {
                appStateListener.onEnterToForeground();
            }
        }
        Logger.debug();
        QmiHandler.removeCallbacks2(sHandler, this.mRunnable);
    }
}
