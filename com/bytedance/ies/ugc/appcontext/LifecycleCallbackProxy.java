package com.bytedance.ies.ugc.appcontext;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.android.ug.UGActivityLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryActivityLifecycleCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.ActivityMonitor;
import com.ss.android.ugc.aweme.app.application.callback.DefaultActivityLifecycleCallbacks;
import com.ss.android.ugc.aweme.autoregister.runtime.AutoRegisterStatus;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.cloudcontrol.CloudControlActivityLifeCycle;
import com.ss.android.ugc.aweme.frontier.ws.WsActivityLifecycleCallbacks;
import com.ss.android.ugc.aweme.im.NotificationActivityLifecycleCallbacks;
import com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask;
import com.ss.android.ugc.aweme.legoImp.task.main_miniapp.ConfigLaunchRegister;
import com.ss.android.ugc.aweme.power.util.BatteryLifeCycle;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import com.ss.android.ugc.aweme.utils.PreventServerSideCrashes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LifecycleCallbackProxy {
    public static final Companion Companion = new Companion();
    public static final LifecycleCallbackProxy instance = new LifecycleCallbackProxy();
    public final String TAG = "AutoRegister";
    public HashMap<String, LifecycleAutoRegisterCallback> instanceMap;

    @JvmStatic
    public static final Application.ActivityLifecycleCallbacks getCallBack(String str) {
        return Companion.getCallBack(str);
    }

    @JvmStatic
    public static final boolean isEnable() {
        return Companion.isEnable();
    }

    @JvmStatic
    public static final void preload() {
        Companion.preload();
    }

    @JvmStatic
    public static final void registerCallBack(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback) {
        Companion.registerCallBack(lifecycleAutoRegisterCallback);
    }

    @JvmStatic
    public static final void unregisterCallBack(String str) {
        Companion.unregisterCallBack(str);
    }

    public static final class Companion {
        public final LifecycleCallbackProxy getInstance() {
            return LifecycleCallbackProxy.instance;
        }

        @JvmStatic
        public final boolean isEnable() {
            return AutoRegisterStatus.INSTANCE.isLifecycleReady();
        }

        @JvmStatic
        public final void preload() {
            getInstance().getInstanceMap();
        }

        @JvmStatic
        public final Application.ActivityLifecycleCallbacks getCallBack(String clazzName) {
            Intrinsics.checkNotNullParameter(clazzName, "clazzName");
            return getInstance().getInstanceMap().get(clazzName);
        }

        @JvmStatic
        public final void registerCallBack(LifecycleAutoRegisterCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            getInstance().getInstanceMap().put(callback.getClass().getSimpleName(), callback);
        }

        @JvmStatic
        public final void unregisterCallBack(String clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            getInstance().getInstanceMap().remove(clazz);
        }
    }

    public final HashMap<String, LifecycleAutoRegisterCallback> getInstanceMap() {
        return this.instanceMap;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public LifecycleCallbackProxy() {
        this.instanceMap = new HashMap<>();
        try {
            this.instanceMap = initInstanceMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.LifecycleCallbackProxy", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.instanceMap = new HashMap<>();
        }
    }

    private final HashMap<String, LifecycleAutoRegisterCallback> initInstanceMap() {
        HashMap<String, LifecycleAutoRegisterCallback> map = new HashMap<>();
        map.put("com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle", new BootFlowMonitorLifecycle());
        map.put("com.bytedance.android.ug.UGActivityLifecycle", new UGActivityLifecycle());
        map.put("com.ss.android.ugc.aweme.utils.PreventServerSideCrashes$CrashCatchLifecycleCallback", new PreventServerSideCrashes.CrashCatchLifecycleCallback());
        map.put("com.ss.android.ugc.aweme.frontier.ws.WsActivityLifecycleCallbacks", new WsActivityLifecycleCallbacks());
        map.put("com.ss.android.ugc.aweme.power.util.BatteryLifeCycle", new BatteryLifeCycle());
        map.put("com.ss.android.ugc.aweme.cloudcontrol.CloudControlActivityLifeCycle", new CloudControlActivityLifeCycle());
        map.put("com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryActivityLifecycleCallback", new SplashAdEntryActivityLifecycleCallback());
        map.put("com.ss.android.ugc.aweme.app.ActivityMonitor$LifecycleCallback", new ActivityMonitor.LifecycleCallback());
        map.put("com.ss.android.ugc.aweme.app.application.callback.DefaultActivityLifecycleCallbacks", new DefaultActivityLifecycleCallbacks());
        map.put("com.ss.android.ugc.aweme.legoImp.task.main_miniapp.ConfigLaunchRegister$ActivityPauseCallback", new ConfigLaunchRegister.ActivityPauseCallback());
        map.put("com.ss.android.ugc.aweme.im.NotificationActivityLifecycleCallbacks", new NotificationActivityLifecycleCallbacks());
        map.put("com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask$ActivityLifecycleCallbacksForALog", new RegisterLifecycleTask.ActivityLifecycleCallbacksForALog());
        map.put("com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask$AppLaunchMonitorCallback", new RegisterLifecycleTask.AppLaunchMonitorCallback());
        map.put("com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask$LifecycleCallbackImpl", new RegisterLifecycleTask.LifecycleCallbackImpl());
        map.put("com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask$SplashAppLifecycleImpl", new RegisterLifecycleTask.SplashAppLifecycleImpl());
        return map;
    }

    public final void setInstanceMap(HashMap<String, LifecycleAutoRegisterCallback> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.instanceMap = map;
    }

    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(6, activity, null);
    }

    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(3, activity, null);
    }

    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(2, activity, null);
    }

    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(1, activity, null);
    }

    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(4, activity, null);
    }

    public final void onAppEnterBackGround(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(8, activity, null);
    }

    public final void onAppEnterForeground(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(7, activity, null);
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        execute(0, activity, bundle);
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        execute(5, activity, outState);
    }

    private final void execute(int i, Activity activity, Bundle bundle) {
        if (this.instanceMap.size() != 0 && Companion.isEnable()) {
            Iterator<Map.Entry<String, LifecycleAutoRegisterCallback>> it = this.instanceMap.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    LifecycleAutoRegisterCallback value = it.next().getValue();
                    if (value != null && value.isEnable()) {
                        switch (i) {
                            case 0:
                                value.onActivityCreated(activity, bundle);
                                break;
                            case 1:
                                value.onActivityStarted(activity);
                                break;
                            case 2:
                                value.onActivityResumed(activity);
                                break;
                            case 3:
                                value.onActivityPaused(activity);
                                break;
                            case 4:
                                value.onActivityStopped(activity);
                                break;
                            case 5:
                                if (bundle == null) {
                                    break;
                                } else {
                                    value.onActivitySaveInstanceState(activity, bundle);
                                    break;
                                }
                            case 6:
                                value.onActivityDestroyed(activity);
                                break;
                            case 7:
                                value.onAppEnterForeground(activity);
                                break;
                            case 8:
                                value.onAppEnterBackGround(activity);
                                break;
                        }
                    }
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.LifecycleCallbackProxy", "exe", "java/lang/ClassCastException", ProfileManager.VERSION);
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.app8.LifecycleCallbackProxy", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
