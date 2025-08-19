package com.bytedance.ies.bullet.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.LifeCycleManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LifeCycleManager {
    public static volatile boolean LIZ;
    public static final LifeCycleManager INSTANCE = new LifeCycleManager();
    public static final LinkedList<Activity> LIZIZ = new LinkedList<>();

    public final synchronized void register(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (LIZ) {
            return;
        }
        LIZ = true;
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0WTc
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    LinkedList<Activity> linkedList = LifeCycleManager.LIZIZ;
                    if (linkedList.contains(activity)) {
                        linkedList.remove(activity);
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.getClass().getSimpleName());
                    sb.append(" onActivityDestroyed");
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "onActivityDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    LinkedList<Activity> linkedList = LifeCycleManager.LIZIZ;
                    if (!linkedList.contains(activity)) {
                        linkedList.add(activity);
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.getClass().getSimpleName());
                    sb.append(" onActivityPaused");
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "onActivityPaused", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    LinkedList<Activity> linkedList = LifeCycleManager.LIZIZ;
                    if (!linkedList.contains(activity)) {
                        linkedList.add(activity);
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.getClass().getSimpleName());
                    sb.append(" onActivityResumed");
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    LinkedList<Activity> linkedList = LifeCycleManager.LIZIZ;
                    if (!linkedList.contains(activity)) {
                        linkedList.add(activity);
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.getClass().getSimpleName());
                    sb.append(" onActivityStarted");
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    LinkedList<Activity> linkedList = LifeCycleManager.LIZIZ;
                    if (!linkedList.contains(activity)) {
                        linkedList.add(activity);
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.getClass().getSimpleName());
                    sb.append(" onActivityStopped");
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "onActivityStopped", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    LinkedList<Activity> linkedList = LifeCycleManager.LIZIZ;
                    if (linkedList.contains(activity)) {
                        linkedList.remove(activity);
                    }
                    linkedList.add(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "oaccr", "java/lang/Throwable", ProfileManager.VERSION);
                }
                BulletLogger.INSTANCE.printLog(activity.getClass().getSimpleName().concat(" onActivityCreated"), LogLevel.I, "");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
                try {
                    LifeCycleManager.INSTANCE.getClass();
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(activity.getClass().getSimpleName());
                    sb.append(" onActivitySaveInstanceState");
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.LifeCycleManager$register$1", "oacsains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}
