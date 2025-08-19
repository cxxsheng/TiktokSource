package com.ss.android.videoshop.api;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class VideoShop {
    public static boolean debug;
    public static boolean headsetButtonEnable;
    public static boolean onlyHDRUseSurfaceView;
    public static Context sAppContext;
    public static final AtomicBoolean sAppContext_config_Lazy_lock = new AtomicBoolean(false);
    public static boolean useRefControllerEnable;

    public static void set_com_ss_android_videoshop_api_VideoShop_sAppContext_Lazy(Context context) {
        sAppContext = context;
        sAppContext_config_Lazy_lock.set(true);
    }

    public static boolean isDebug() {
        return debug;
    }

    public static boolean isHeadsetButtonEnable() {
        return headsetButtonEnable;
    }

    public static boolean isUseRefControllerEnable() {
        return useRefControllerEnable;
    }

    public static Context getAppContext() {
        return get_com_ss_android_videoshop_api_VideoShop_sAppContext_Lazy();
    }

    public static Context get_com_ss_android_videoshop_api_VideoShop_sAppContext_Lazy() {
        AtomicBoolean atomicBoolean = sAppContext_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Application application = ApplicationHolder.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    sAppContext = application;
                }
            }
        }
        return sAppContext;
    }

    public static void setAppContext(Context context) {
        set_com_ss_android_videoshop_api_VideoShop_sAppContext_Lazy(context);
    }

    public static void setDebug(boolean z) {
        debug = z;
    }

    public static void setHeadsetButtonEnable(boolean z) {
        headsetButtonEnable = z;
    }

    public static void setUseRefControllerEnable(boolean z) {
        useRefControllerEnable = z;
    }
}
