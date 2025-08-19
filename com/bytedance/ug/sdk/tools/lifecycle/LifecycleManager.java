package com.bytedance.ug.sdk.tools.lifecycle;

import X.C154B;
import X.C154C;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.MessageQueue;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleManager;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public class LifecycleManager {
    public static final Set<String> LJIIJ;
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public String LJIIIZ;
    public int LIZLLL = 1;
    public final CopyOnWriteArraySet<WeakReference<AppLifecycleCallback>> LJII = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<WeakReference<AppStatusCallback>> LJIIIIZZ = new CopyOnWriteArraySet<>();
    public final LinkedList<Activity> LJI = new LinkedList<>();

    public static List LIZJ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(1);
        }
        Object[] objArr = {1};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1083314984);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(1);
    }

    public static LifecycleManager getInstance() {
        return C154C.LIZ;
    }

    public boolean isAppForeground() {
        return this.LIZJ;
    }

    public Activity[] getActivityStack() {
        return (Activity[]) this.LJI.toArray(new Activity[this.LJI.size()]);
    }

    public Activity getTopActivity() {
        LinkedList<Activity> linkedList = this.LJI;
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        return this.LJI.getLast();
    }

    static {
        HashSet hashSet = new HashSet();
        LJIIJ = hashSet;
        hashSet.add("com.ss.android.article.base.feature.app.schema.AdsAppActivity");
        hashSet.add("com.bytedance.news.schema.AdsAppActivity");
        hashSet.add("com.dragon.read.push.AppSdkActivity");
        hashSet.add("com.dragon.read.push.AppSdkActivity");
        hashSet.add("com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity");
        hashSet.add("com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity");
        hashSet.add("com.ss.android.ugc.aweme.app.AppLinkHandler");
        hashSet.add("com.ixigua.schema.specific.AdsAppActivity");
        hashSet.add("com.ixigua.schema.specific.OppoAdsAppActivity");
        hashSet.add("com.ss.android.ugc.live.schema.SchemaActivity");
        hashSet.add("com.ss.android.ugc.live.schema.SingleTaskSchemaActivity");
    }

    public static boolean LJIIIZ(Activity activity) {
        if (activity != null) {
            boolean zContains = ((HashSet) LJIIJ).contains(activity.getClass().getName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity.getClass().getSimpleName());
            sb.append(" ");
            sb.append(zContains);
            StringBuilderCache.release(sb);
            return zContains;
        }
        return false;
    }

    public final void LIZ(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append(" ");
        sb.append(this.LIZ);
        StringBuilderCache.release(sb);
        int i = this.LIZ - 1;
        this.LIZ = i;
        if (i <= 0) {
            this.LIZ = 0;
            if (this.LIZJ) {
                this.LIZJ = false;
                LJFF(activity, true);
                this.LIZLLL = 2;
            }
        }
        LJFF(activity, false);
    }

    public final void LIZIZ(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append(" ");
        sb.append(this.LIZ);
        StringBuilderCache.release(sb);
        if (this.LIZ <= 0) {
            this.LIZ = 0;
            if (!this.LIZJ) {
                this.LIZJ = true;
                LIZLLL(activity, true);
            }
        }
        this.LIZ++;
        LIZLLL(activity, false);
    }

    public final void LJ(Activity activity) {
        AppLifecycleCallback appLifecycleCallback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append(" handleActivityDestroyed");
        StringBuilderCache.release(sb);
        Iterator<WeakReference<AppLifecycleCallback>> it = this.LJII.iterator();
        while (it.hasNext()) {
            WeakReference<AppLifecycleCallback> next = it.next();
            if (next != null && (appLifecycleCallback = next.get()) != null) {
                appLifecycleCallback.onActivityDestroyed(activity);
            }
        }
    }

    public void registerLAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        if (appLifecycleCallback != null) {
            Iterator<WeakReference<AppLifecycleCallback>> it = this.LJII.iterator();
            while (it.hasNext()) {
                WeakReference<AppLifecycleCallback> next = it.next();
                if (next != null && appLifecycleCallback.equals(next.get())) {
                    return;
                }
            }
            this.LJII.add(new WeakReference<>(appLifecycleCallback));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1548] */
    public final void LJIIIIZZ(C154B c154b, boolean z) {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        c154b.LIZ(new Application.ActivityLifecycleCallbacks() { // from class: X.1548
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                try {
                    this.a.getClass();
                    if (LifecycleManager.LJIIIZ(activity)) {
                        return;
                    }
                    this.a.LJ(activity);
                    if (this.a.LJI.contains(activity)) {
                        this.a.LJI.remove(activity);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "onActivityDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                try {
                    this.a.getClass();
                    if (LifecycleManager.LJIIIZ(activity)) {
                        return;
                    }
                    if (!this.a.LJI.contains(activity)) {
                        this.a.LJI.add(activity);
                    }
                    this.a.LJ = false;
                    activity.getClass();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "onActivityPaused", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                try {
                    this.a.getClass();
                    if (LifecycleManager.LJIIIZ(activity)) {
                        return;
                    }
                    if (!this.a.LJI.contains(activity)) {
                        this.a.LJI.add(activity);
                    }
                    this.a.LIZIZ(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                try {
                    this.a.getClass();
                    if (LifecycleManager.LJIIIZ(activity)) {
                        return;
                    }
                    if (!this.a.LJI.contains(activity)) {
                        this.a.LJI.add(activity);
                    }
                    this.a.LIZ(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "onActivityStopped", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                try {
                    this.a.getClass();
                    if (LifecycleManager.LJIIIZ(activity)) {
                        return;
                    }
                    Activity topActivity = this.a.getTopActivity();
                    if (topActivity != null) {
                        if (topActivity.equals(activity)) {
                            this.a.LJIIIZ = null;
                        } else {
                            this.a.LJIIIZ = topActivity.getClass().getName();
                        }
                    }
                    if (!this.a.LJI.contains(activity)) {
                        this.a.LJI.add(activity);
                    }
                    LifecycleManager lifecycleManager = this.a;
                    if (!lifecycleManager.LIZJ) {
                        lifecycleManager.LIZIZ(activity);
                    }
                    this.a.LJ = true;
                    activity.getClass();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                try {
                    this.a.getClass();
                    if (LifecycleManager.LJIIIZ(activity)) {
                        return;
                    }
                    activity.getClass();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "oacsains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                try {
                    this.a.getClass();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager$1", "oaccr", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (LifecycleManager.LJIIIZ(activity)) {
                    return;
                }
                LifecycleManager lifecycleManager = this.a;
                lifecycleManager.LJIIIZ = null;
                if (lifecycleManager.LJI.contains(activity)) {
                    this.a.LJI.remove(activity);
                }
                this.a.LJI.add(activity);
                activity.getClass();
            }
        });
        if (z) {
            final Application application = c154b.getApplication();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0H8j
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    LifecycleManager lifecycleManager = this.LIZIZ;
                    Application application2 = application;
                    lifecycleManager.getClass();
                    try {
                        Field declaredField = Application.class.getDeclaredField("mLoadedApk");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(application2);
                        Field declaredField2 = obj.getClass().getDeclaredField("mActivityThread");
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(obj);
                        Field declaredField3 = obj2.getClass().getDeclaredField("mActivities");
                        declaredField3.setAccessible(true);
                        Object obj3 = declaredField3.get(obj2);
                        ActivityManager activityManager = (ActivityManager) application2.getSystemService("activity");
                        String className = ((ActivityManager.RunningTaskInfo) LifecycleManager.LIZJ(activityManager).get(0)).topActivity.getClassName();
                        lifecycleManager.LIZIZ = ((ActivityManager.RunningTaskInfo) LifecycleManager.LIZJ(activityManager).get(0)).numActivities;
                        if (obj3 instanceof Map) {
                            Iterator it = ((Map) obj3).entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object value = ((Map.Entry) it.next()).getValue();
                                Field declaredField4 = value.getClass().getDeclaredField("activity");
                                declaredField4.setAccessible(true);
                                Activity activity = (Activity) declaredField4.get(value);
                                if (activity != null) {
                                    String name = activity.getClass().getName();
                                    if (!TextUtils.isEmpty(name) && name.equals(className)) {
                                        this.LIZIZ.getClass();
                                        if (LifecycleManager.LJIIIZ(activity)) {
                                            return false;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(activity.getClass().getSimpleName());
                                        sb.append(" had create");
                                        StringBuilderCache.release(sb);
                                        if (!this.LIZIZ.LJI.contains(activity)) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(activity.getClass().getSimpleName());
                                            sb2.append(" force enter");
                                            StringBuilderCache.release(sb2);
                                            this.LIZIZ.LJI.add(activity);
                                            LifecycleManager lifecycleManager2 = this.LIZIZ;
                                            if (!lifecycleManager2.LIZJ) {
                                                lifecycleManager2.LIZIZ(activity);
                                            }
                                            LifecycleManager lifecycleManager3 = this.LIZIZ;
                                            int i = lifecycleManager3.LIZIZ;
                                            if (i > 1) {
                                                lifecycleManager3.LIZ = i;
                                            }
                                            lifecycleManager3.LJ = true;
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager", "getInitTopActivity", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    return false;
                }
            });
        }
    }

    public final void LIZLLL(final Activity activity, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append(" executeAppForeground");
        StringBuilderCache.release(sb);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                if (activity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()) != null) {
                    TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Runnable() { // from class: X.1549
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.c.LJI(activity, z);
                        }
                    });
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.154A
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            this.LIZJ.LJI(activity, z);
                            return false;
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.t.lif.LifecycleManager", "executeAppOrActivityForeground", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        } else {
            LJI(activity, z);
        }
        if (z) {
            LJII(activity, true);
        }
    }

    public final void LJFF(Activity activity, boolean z) {
        AppLifecycleCallback appLifecycleCallback;
        AppLifecycleCallback appLifecycleCallback2;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity.getClass().getSimpleName());
            sb.append(" handleAppBackground");
            StringBuilderCache.release(sb);
            Iterator<WeakReference<AppLifecycleCallback>> it = this.LJII.iterator();
            while (it.hasNext()) {
                WeakReference<AppLifecycleCallback> next = it.next();
                if (next != null && (appLifecycleCallback2 = next.get()) != null) {
                    appLifecycleCallback2.onEnterBackground(activity);
                }
            }
            LJII(activity, false);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(activity.getClass().getSimpleName());
        sb2.append(" handleActivityBackground");
        StringBuilderCache.release(sb2);
        Iterator<WeakReference<AppLifecycleCallback>> it2 = this.LJII.iterator();
        while (it2.hasNext()) {
            WeakReference<AppLifecycleCallback> next2 = it2.next();
            if (next2 != null && (appLifecycleCallback = next2.get()) != null) {
                appLifecycleCallback.onEnterActivityBackground(activity);
            }
        }
    }

    public final void LJI(Activity activity, boolean z) {
        AppLifecycleCallback appLifecycleCallback;
        AppLifecycleCallback appLifecycleCallback2;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity.getClass().getSimpleName());
            sb.append(" handleAppForeground");
            StringBuilderCache.release(sb);
            Iterator<WeakReference<AppLifecycleCallback>> it = this.LJII.iterator();
            while (it.hasNext()) {
                WeakReference<AppLifecycleCallback> next = it.next();
                if (next != null && (appLifecycleCallback2 = next.get()) != null) {
                    appLifecycleCallback2.onEnterForeground(activity);
                }
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(activity.getClass().getSimpleName());
        sb2.append(" handleActivityForeground");
        StringBuilderCache.release(sb2);
        Iterator<WeakReference<AppLifecycleCallback>> it2 = this.LJII.iterator();
        while (it2.hasNext()) {
            WeakReference<AppLifecycleCallback> next2 = it2.next();
            if (next2 != null && (appLifecycleCallback = next2.get()) != null) {
                appLifecycleCallback.onEnterActivityForeground(activity);
            }
        }
    }

    public final void LJII(Activity activity, boolean z) {
        AppStatusCallback appStatusCallback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append(" enterForeGround? ");
        sb.append(z);
        StringBuilderCache.release(sb);
        Iterator<WeakReference<AppStatusCallback>> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            WeakReference<AppStatusCallback> next = it.next();
            if (next != null && (appStatusCallback = next.get()) != null) {
                if (z) {
                    appStatusCallback.onEnterForeground(activity);
                } else {
                    appStatusCallback.onEnterBackground(activity);
                }
            }
        }
    }
}
