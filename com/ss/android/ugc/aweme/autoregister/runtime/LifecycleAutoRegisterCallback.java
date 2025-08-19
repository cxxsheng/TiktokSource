package com.ss.android.ugc.aweme.autoregister.runtime;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes21.dex */
public interface LifecycleAutoRegisterCallback extends Application.ActivityLifecycleCallbacks {

    /* renamed from: com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$getPriority(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback) {
            return 0;
        }

        public static boolean $default$isEnable(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback) {
            return true;
        }

        public static void $default$onActivityCreated(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity, Bundle bundle) {
        }

        public static void $default$onActivityDestroyed(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }

        public static void $default$onActivityPaused(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }

        public static void $default$onActivityResumed(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }

        public static void $default$onActivitySaveInstanceState(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity, Bundle bundle) {
        }

        public static void $default$onActivityStarted(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }

        public static void $default$onActivityStopped(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }

        public static void $default$onAppEnterBackGround(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }

        public static void $default$onAppEnterForeground(LifecycleAutoRegisterCallback lifecycleAutoRegisterCallback, Activity activity) {
        }
    }

    int getPriority();

    boolean isEnable();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivityCreated(Activity activity, Bundle bundle);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivityDestroyed(Activity activity);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivityPaused(Activity activity);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivityResumed(Activity activity);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivitySaveInstanceState(Activity activity, Bundle bundle);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivityStarted(Activity activity);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    void onActivityStopped(Activity activity);

    void onAppEnterBackGround(Activity activity);

    void onAppEnterForeground(Activity activity);
}
