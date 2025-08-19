package com.bytedance.minigame.merge.appbase.service.shortcut;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SystemShortcutDialogWatcher implements Application.ActivityLifecycleCallbacks {
    public Handler mHandler;
    public OnDialogStateChangedListener mListener;
    public boolean mRealShow;
    public Runnable mShowCallback;
    public long mStartTime;
    public Activity mTarget;
    public final int sDuration = LivePhotoEditExperiments.DEFAULT;
    public final long sCallbackDelay = 150;

    public interface OnDialogStateChangedListener {
        void onHide();

        void onShow();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void setTargetActivity(Activity activity) {
        this.mTarget = activity;
    }

    public final void stopWatch(Application application) {
        Handler handler;
        Intrinsics.checkNotNullParameter(application, "application");
        application.unregisterActivityLifecycleCallbacks(this);
        Runnable runnable = this.mShowCallback;
        if (runnable != null && (handler = this.mHandler) != null) {
            QmiHandler.removeCallbacks2(handler, runnable);
        }
        this.mTarget = null;
        this.mListener = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(activity, this.mTarget) && SystemClock.elapsedRealtime() - this.mStartTime < this.sDuration) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.SystemShortcutDialogWatcher.onActivityPaused.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SystemShortcutDialogWatcher systemShortcutDialogWatcher = SystemShortcutDialogWatcher.this;
                    systemShortcutDialogWatcher.mShowCallback = null;
                    systemShortcutDialogWatcher.mRealShow = true;
                    OnDialogStateChangedListener onDialogStateChangedListener = systemShortcutDialogWatcher.mListener;
                    if (onDialogStateChangedListener != null) {
                        onDialogStateChangedListener.onShow();
                    }
                }
            };
            this.mShowCallback = runnable;
            Handler handler = this.mHandler;
            if (handler != null) {
                Intrinsics.checkNotNull(runnable);
                handler.postDelayed(runnable, this.sCallbackDelay);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        OnDialogStateChangedListener onDialogStateChangedListener;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Runnable runnable = this.mShowCallback;
        if (runnable != null) {
            Handler handler = this.mHandler;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, runnable);
                return;
            }
            return;
        }
        if (activity == this.mTarget && this.mRealShow && (onDialogStateChangedListener = this.mListener) != null) {
            onDialogStateChangedListener.onHide();
        }
    }

    public final void startWatch(Application application, OnDialogStateChangedListener listener) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
        application.registerActivityLifecycleCallbacks(this);
        this.mStartTime = SystemClock.elapsedRealtime();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        BdpHandler bdpHandler = new BdpHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(bdpHandler, "SystemShortcutDialogWatcher_startWatch");
        this.mHandler = bdpHandler;
    }
}
