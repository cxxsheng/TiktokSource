package com.bytedance.realx;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public class RXAppStateMonitorAndroid implements Application.ActivityLifecycleCallbacks {
    public Context mContext;
    public Handler mHandler;
    public boolean mIsBackground;
    public HandlerThread mThread;
    public long nativeMonitor;
    public final String TAG = "ASMonitorAndroid";
    public final Set<Integer> mStartedActivitySet = new HashSet();
    public final Set<Integer> mPausedActivitySet = new HashSet();

    public static int com_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(1176464511);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    public static List com_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1176464511);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    private native void nativeOnStateChange(long j, boolean z);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    private synchronized boolean getState() {
        return this.mIsBackground;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStateChange$0() {
        synchronized (this) {
            long j = this.nativeMonitor;
            if (j == 0) {
                RXLogging.e("ASMonitorAndroid", "state monitor is reset.");
            } else {
                nativeOnStateChange(j, this.mIsBackground);
            }
        }
    }

    private synchronized void reset() {
        Context context = this.mContext;
        if (context != null && (context instanceof Application)) {
            ((Application) context).unregisterActivityLifecycleCallbacks(this);
        }
        this.nativeMonitor = 0L;
        this.mHandler = null;
        HandlerThread handlerThread = this.mThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.mThread = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.mPausedActivitySet.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.mStartedActivitySet.add(Integer.valueOf(activity.hashCode()));
        onStateChange(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.mStartedActivitySet.add(Integer.valueOf(activity.hashCode()));
        onStateChange(false);
    }

    private synchronized void onStateChange(boolean z) {
        if (z == this.mIsBackground) {
            return;
        }
        this.mIsBackground = z;
        if (this.nativeMonitor == 0) {
            return;
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: X.0H7T
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onStateChange$0();
            }
        });
    }

    public RXAppStateMonitorAndroid(long j) {
        this.nativeMonitor = 0L;
        Context applicationContext = ContextUtils.getApplicationContext();
        this.mContext = applicationContext;
        if (applicationContext == null) {
            RXLogging.e("ASMonitorAndroid", "context is null.");
            return;
        }
        Context applicationContext2 = applicationContext.getApplicationContext();
        this.mContext = applicationContext2;
        this.nativeMonitor = j;
        if (applicationContext2 instanceof Application) {
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(this);
        } else {
            RXLogging.e("ASMonitorAndroid", "context not a Application obj.");
        }
        this.mIsBackground = checkBackground(this.mContext);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("appStatePoster");
        this.mThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mThread.getLooper());
        QmiHandler.setName2(transmitHandler, "RXAppStateMonitorAndroid_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    private boolean checkBackground(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                RXLogging.e("ASMonitorAndroid", "activityManager is null.");
                return false;
            }
            List<ActivityManager.RunningAppProcessInfo> listCom_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager_getRunningAppProcesses = com_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager_getRunningAppProcesses(activityManager);
            if (listCom_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager_getRunningAppProcesses == null) {
                RXLogging.e("ASMonitorAndroid", "processInfoList is null.");
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listCom_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager_getRunningAppProcesses) {
                if (com_bytedance_realx_RXAppStateMonitorAndroid_1176464511_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 100 && context.getPackageName().equals(runningAppProcessInfo.processName)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rea.RXAppStateMonitorAndroid", "checkBackground", "java/lang/Exception", ProfileManager.VERSION);
            RXLogging.e("ASMonitorAndroid", "Get App background state failed. " + e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityStopped(android.app.Activity r5) {
        /*
            r4 = this;
            int r3 = r5.hashCode()
            boolean r2 = r4.mIsBackground
            java.util.Set<java.lang.Integer> r1 = r4.mStartedActivitySet
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L31
            java.util.Set<java.lang.Integer> r1 = r4.mStartedActivitySet
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.remove(r0)
            java.util.Set<java.lang.Integer> r0 = r4.mStartedActivitySet
            int r0 = r0.size()
            if (r0 != 0) goto L5c
        L23:
            r2 = 1
        L24:
            r4.onStateChange(r2)
            java.util.Set<java.lang.Integer> r1 = r4.mPausedActivitySet
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.remove(r0)
            return
        L31:
            java.util.Set<java.lang.Integer> r0 = r4.mStartedActivitySet
            int r0 = r0.size()
            if (r0 != 0) goto L5c
            java.util.Set<java.lang.Integer> r1 = r4.mPausedActivitySet
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L23
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "started set not contain activity"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ASMonitorAndroid"
            com.bytedance.realx.base.RXLogging.w(r0, r1)
            goto L24
        L5c:
            r2 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.realx.RXAppStateMonitorAndroid.onActivityStopped(android.app.Activity):void");
    }
}
