package com.bytedance.ies.uikit.base;

import X.AbstractC1270880j4F;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public class AppHooks {
    public static ActivityLifeCycleHook mActivityHook;
    public static ActivityResultHook mActivityResultHook;
    public static AppBackgroundHook mAppBackgroundHook;
    public static InitHook mInitHook;
    public static final AtomicBoolean mActivityHook_config_Lazy_lock = new AtomicBoolean(false);
    public static final AtomicBoolean mAppBackgroundHook_config_Lazy_lock = new AtomicBoolean(false);

    public interface ActivityLifeCycleHook {
        void onActivityPaused(Activity activity);

        void onActivityResumed(Activity activity);
    }

    public interface ActivityResultHook {
        boolean onActivityResult(Activity activity, int i, int i2, Intent intent);
    }

    /* loaded from: classes10.dex */
    public interface AppBackgroundHook {
        void onAppBackgoundSwitch(boolean z);
    }

    /* loaded from: classes3.dex */
    public interface InitHook {
        void tryInit(Context context);
    }

    public static void set_com_bytedance_ies_uikit_base_AppHooks_mActivityHook_Lazy(ActivityLifeCycleHook activityLifeCycleHook) {
        mActivityHook = activityLifeCycleHook;
        mActivityHook_config_Lazy_lock.set(true);
    }

    public static void set_com_bytedance_ies_uikit_base_AppHooks_mAppBackgroundHook_Lazy(AppBackgroundHook appBackgroundHook) {
        mAppBackgroundHook = appBackgroundHook;
        mAppBackgroundHook_config_Lazy_lock.set(true);
    }

    public static ActivityResultHook getActivityResultHook() {
        return mActivityResultHook;
    }

    public static InitHook getInitHook() {
        return mInitHook;
    }

    public static ActivityLifeCycleHook getActivityHook() {
        return get_com_bytedance_ies_uikit_base_AppHooks_mActivityHook_Lazy();
    }

    public static AppBackgroundHook getAppBackgroundHook() {
        return get_com_bytedance_ies_uikit_base_AppHooks_mAppBackgroundHook_Lazy();
    }

    public static ActivityLifeCycleHook get_com_bytedance_ies_uikit_base_AppHooks_mActivityHook_Lazy() {
        AtomicBoolean atomicBoolean = mActivityHook_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    mActivityHook = AbstractC1270880j4F.LIZ();
                }
            }
        }
        return mActivityHook;
    }

    public static AppBackgroundHook get_com_bytedance_ies_uikit_base_AppHooks_mAppBackgroundHook_Lazy() {
        AtomicBoolean atomicBoolean = mAppBackgroundHook_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    mAppBackgroundHook = AbstractC1270880j4F.LIZ();
                }
            }
        }
        return mAppBackgroundHook;
    }

    public static void setActivityHook(ActivityLifeCycleHook activityLifeCycleHook) {
        set_com_bytedance_ies_uikit_base_AppHooks_mActivityHook_Lazy(activityLifeCycleHook);
    }

    public static void setActivityResultHook(ActivityResultHook activityResultHook) {
        mActivityResultHook = activityResultHook;
    }

    public static void setAppBackgroundHook(AppBackgroundHook appBackgroundHook) {
        set_com_bytedance_ies_uikit_base_AppHooks_mAppBackgroundHook_Lazy(appBackgroundHook);
    }

    public static void setInitHook(InitHook initHook) {
        mInitHook = initHook;
    }
}
