package com.bytedance.ug.sdk.tools.lifecycle;

import X.C154B;
import android.app.Activity;
import android.app.Application;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes37.dex */
public class LifecycleSDK {
    public static void setDebug(boolean z) {
    }

    public static String getLastCoverActivityName() {
        return LifecycleManager.getInstance().LJIIIZ;
    }

    public static boolean isAppVisible() {
        return LifecycleManager.getInstance().LJ;
    }

    public static boolean LIZ() {
        if (LifecycleManager.getInstance().LIZLLL == 1) {
            return true;
        }
        return false;
    }

    public static Activity[] getActivityStack() {
        return LifecycleManager.getInstance().getActivityStack();
    }

    public static Activity getTopActivity() {
        return LifecycleManager.getInstance().getTopActivity();
    }

    public static boolean isAppForeground() {
        return LifecycleManager.getInstance().isAppForeground();
    }

    public static void register(Application application) {
        register(application, true);
    }

    public static void registerAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        LifecycleManager.getInstance().registerLAppLifecycleCallback(appLifecycleCallback);
    }

    public static void registerAppLifecycleCallbackWithoutPost(AppStatusCallback appStatusCallback) {
        LifecycleManager lifecycleManager = LifecycleManager.getInstance();
        if (appStatusCallback != null) {
            Iterator<WeakReference<AppStatusCallback>> it = lifecycleManager.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                WeakReference<AppStatusCallback> next = it.next();
                if (next != null && next.get() == appStatusCallback) {
                    return;
                }
            }
            lifecycleManager.LJIIIIZZ.add(new WeakReference<>(appStatusCallback));
            return;
        }
        lifecycleManager.getClass();
    }

    public static void unRegisterAppLifecycleCallback(AppLifecycleCallback appLifecycleCallback) {
        LifecycleManager lifecycleManager = LifecycleManager.getInstance();
        if (appLifecycleCallback == null) {
            lifecycleManager.getClass();
            return;
        }
        Iterator<WeakReference<AppLifecycleCallback>> it = lifecycleManager.LJII.iterator();
        while (it.hasNext()) {
            WeakReference<AppLifecycleCallback> next = it.next();
            if (next != null && next.get() == appLifecycleCallback) {
                lifecycleManager.LJII.remove(next);
            }
        }
    }

    public static void register(final Application application, boolean z) {
        LifecycleManager lifecycleManager = LifecycleManager.getInstance();
        if (!lifecycleManager.LJFF) {
            lifecycleManager.LJIIIIZZ(new C154B(application) { // from class: X.153z
                public final Application LIZ;

                @Override // X.C154B
                public final Application getApplication() {
                    return this.LIZ;
                }

                {
                    this.LIZ = application;
                }

                @Override // X.C154B
                public final void LIZ(AnonymousClass1548 anonymousClass1548) {
                    this.LIZ.registerActivityLifecycleCallbacks(anonymousClass1548);
                }
            }, z);
        }
    }
}
