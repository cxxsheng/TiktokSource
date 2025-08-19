package com.ss.android.socialbase.downloader.common;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes35.dex */
public class AppStatusManager {
    public volatile boolean isActivityOnPause;
    public volatile int mAppStatus;
    public final List<AppStatusChangeListener> mAppStatusChangeListeners;
    public Application mApplication;
    public final Application.ActivityLifecycleCallbacks mCallbacks;
    public WeakReference<Activity> mTopActivity;
    public int mTopActivityHashCode;

    public interface AppStatusChangeListener {
        void onAppBackground();

        void onAppForeground();
    }

    public static class Holder {
        public static final AppStatusManager INSTANCE = new AppStatusManager();
    }

    public interface InnerAppStatusChangeCaller {
        boolean isAppInBackground();
    }

    public static int com_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(1230999017);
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

    public static List com_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1230999017);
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

    public void setInnerAppStatusChangeCaller(InnerAppStatusChangeCaller innerAppStatusChangeCaller) {
    }

    public static AppStatusManager getInstance() {
        return Holder.INSTANCE;
    }

    private int getRealStatus() {
        int i = this.mAppStatus;
        if (i == -1) {
            boolean zCheckAppForeground = checkAppForeground();
            this.mAppStatus = zCheckAppForeground ? 1 : 0;
            return zCheckAppForeground ? 1 : 0;
        }
        return i;
    }

    public Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.mTopActivity;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public boolean isAppBackground() {
        if (getRealStatus() == 0) {
            return true;
        }
        return false;
    }

    public boolean isAppFocus() {
        if (isAppForeground() && !this.isActivityOnPause) {
            return true;
        }
        return false;
    }

    public boolean isAppForeground() {
        if (getRealStatus() == 1) {
            return true;
        }
        return false;
    }

    public AppStatusManager() {
        this.mAppStatusChangeListeners = new ArrayList();
        this.mAppStatus = -1;
        this.isActivityOnPause = false;
        this.mCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.socialbase.downloader.common.AppStatusManager.1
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
            public void onActivityPaused(Activity activity) {
                AppStatusManager.this.isActivityOnPause = true;
                AppStatusManager appStatusManager = AppStatusManager.this;
                if (appStatusManager.mTopActivityHashCode == 0 && activity != null) {
                    appStatusManager.mTopActivityHashCode = activity.hashCode();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                int iHashCode;
                AppStatusManager appStatusManager = AppStatusManager.this;
                int i = appStatusManager.mTopActivityHashCode;
                appStatusManager.isActivityOnPause = false;
                AppStatusManager appStatusManager2 = AppStatusManager.this;
                if (activity != null) {
                    iHashCode = activity.hashCode();
                } else {
                    iHashCode = i;
                }
                appStatusManager2.mTopActivityHashCode = iHashCode;
                if (i == 0) {
                    AppStatusManager.this.dispatchAppForeground();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (activity != null) {
                    int iHashCode = activity.hashCode();
                    AppStatusManager appStatusManager = AppStatusManager.this;
                    if (iHashCode == appStatusManager.mTopActivityHashCode) {
                        appStatusManager.mTopActivityHashCode = 0;
                        appStatusManager.dispatchAppBackground();
                    }
                }
                AppStatusManager.this.isActivityOnPause = false;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                int iHashCode;
                AppStatusManager.this.mTopActivity = new WeakReference<>(activity);
                AppStatusManager appStatusManager = AppStatusManager.this;
                int i = appStatusManager.mTopActivityHashCode;
                if (activity != null) {
                    iHashCode = activity.hashCode();
                } else {
                    iHashCode = i;
                }
                appStatusManager.mTopActivityHashCode = iHashCode;
                AppStatusManager.this.isActivityOnPause = false;
                if (i == 0) {
                    AppStatusManager.this.dispatchAppForeground();
                }
            }
        };
    }

    private Object[] collectAppSwitchListeners() {
        Object[] array;
        synchronized (this.mAppStatusChangeListeners) {
            if (this.mAppStatusChangeListeners.size() > 0) {
                array = this.mAppStatusChangeListeners.toArray();
            } else {
                array = null;
            }
        }
        return array;
    }

    public void dispatchAppBackground() {
        this.mAppStatus = 0;
        Object[] objArrCollectAppSwitchListeners = collectAppSwitchListeners();
        if (objArrCollectAppSwitchListeners != null) {
            for (Object obj : objArrCollectAppSwitchListeners) {
                ((AppStatusChangeListener) obj).onAppBackground();
            }
        }
    }

    public void dispatchAppForeground() {
        this.mAppStatus = 1;
        Object[] objArrCollectAppSwitchListeners = collectAppSwitchListeners();
        if (objArrCollectAppSwitchListeners != null) {
            for (Object obj : objArrCollectAppSwitchListeners) {
                ((AppStatusChangeListener) obj).onAppForeground();
            }
        }
    }

    private boolean checkAppForeground() {
        try {
            Application application = this.mApplication;
            if (application == null) {
                return false;
            }
            ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
            String packageName = application.getPackageName();
            List<ActivityManager.RunningAppProcessInfo> listCom_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager_getRunningAppProcesses = com_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager_getRunningAppProcesses(activityManager);
            if (listCom_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager_getRunningAppProcesses == null || listCom_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager_getRunningAppProcesses.isEmpty()) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listCom_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager_getRunningAppProcesses) {
                if (com_ss_android_socialbase_downloader_common_AppStatusManager_1230999017_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 100 && TextUtils.equals(runningAppProcessInfo.processName, packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.com.AppStatusManager", "checkAppForeground", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public void unregisterAppSwitchListener(AppStatusChangeListener appStatusChangeListener) {
        synchronized (this.mAppStatusChangeListeners) {
            this.mAppStatusChangeListeners.remove(appStatusChangeListener);
        }
    }

    public void init(Context context) {
        if (this.mApplication == null && (context instanceof Application)) {
            synchronized (this) {
                if (this.mApplication == null) {
                    Application application = (Application) context;
                    this.mApplication = application;
                    application.registerActivityLifecycleCallbacks(this.mCallbacks);
                }
            }
        }
    }

    public void registerAppSwitchListener(AppStatusChangeListener appStatusChangeListener) {
        if (appStatusChangeListener == null) {
            return;
        }
        synchronized (this.mAppStatusChangeListeners) {
            if (!this.mAppStatusChangeListeners.contains(appStatusChangeListener)) {
                this.mAppStatusChangeListeners.add(appStatusChangeListener);
            }
        }
    }
}
