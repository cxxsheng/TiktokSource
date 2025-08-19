package com.bytedance.common.jato.gfx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes36.dex */
public class HighRefreshRateOpt {
    public static String TAG = "HighRefreshRateOpt";
    public static int changeFrameRateStrategy = 1;
    public static Class<?> clazz = null;
    public static int frameCompatibility = 0;
    public static volatile int inited = -1;
    public static WeakReference<Display> lastDisplay;
    public static Field mSurface;
    public static float refreshRate;
    public static float requestFrameRate;

    public static native int nFixMatrixCrash();

    public static int fixMatrixCrash() {
        if (!JatoNativeLoader.isLoaded()) {
            return 0;
        }
        return nFixMatrixCrash();
    }

    public static boolean checkInit() {
        if (inited == -1) {
            synchronized (HighRefreshRateOpt.class) {
                if (inited == -1) {
                    init();
                }
            }
        }
        if (inited == 1) {
            return true;
        }
        return false;
    }

    public static boolean init() throws NoSuchFieldException, SecurityException {
        try {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl");
            clazz = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mSurface");
            mSurface = declaredField;
            declaredField.setAccessible(true);
            inited = 1;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.HighRefreshRateOpt", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            inited = 0;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.gfx.HighRefreshRateOpt", "in", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            inited = 0;
        }
        if (inited != 1) {
            return false;
        }
        return true;
    }

    public static void setChangeFrameRateStrategy(int i) {
        changeFrameRateStrategy = i;
    }

    public static void setFrameCompatibility(int i) {
        frameCompatibility = i;
    }

    public static View peekDecorView(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null) {
            return window.peekDecorView();
        }
        return null;
    }

    public static ViewParent getViewRootImpl(View view) {
        if (view == null || !checkInit() || clazz == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (!clazz.isInstance(parent)) {
            return null;
        }
        return parent;
    }

    public static boolean ensureCloseRate(Context context) {
        Display display;
        Display display2 = context.getDisplay();
        if (display2 == null) {
            return false;
        }
        WeakReference<Display> weakReference = lastDisplay;
        if (weakReference == null) {
            display = null;
        } else {
            display = weakReference.get();
        }
        if (display == display2) {
            return true;
        }
        lastDisplay = new WeakReference<>(display2);
        refreshRate = findCloseFrameRate(display2, requestFrameRate);
        return true;
    }

    public static void autoDisableHighRefreshRate(Application application, int i) {
        if (Build.VERSION.SDK_INT > 29 && application != null && checkInit()) {
            requestFrameRate = i;
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.common.jato.gfx.HighRefreshRateOpt.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPostCreated(Activity activity, Bundle bundle) {
                    if (HighRefreshRateOpt.ensureCloseRate(activity)) {
                        HighRefreshRateOpt.setFrameRate(activity, HighRefreshRateOpt.refreshRate);
                    }
                }
            });
        }
    }

    public static float findCloseFrameRate(Display display, float f) {
        Display.Mode[] supportedModes = display.getSupportedModes();
        float refreshRate2 = 0.0f;
        if (supportedModes == null) {
            return 0.0f;
        }
        for (Display.Mode mode : supportedModes) {
            if (Math.abs(mode.getRefreshRate() - f) < Math.abs(refreshRate2 - f)) {
                refreshRate2 = mode.getRefreshRate();
            }
        }
        return refreshRate2;
    }

    public static void setFrameRate(Surface surface, float f) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 29 || surface == null || !surface.isValid() || f <= 0.0f) {
            return;
        }
        try {
            if (i == 30) {
                surface.setFrameRate(f, frameCompatibility);
            } else {
                surface.setFrameRate(f, frameCompatibility, changeFrameRateStrategy);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.gfx.HighRefreshRateOpt", "setFrameRate", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setFrameRate(Activity activity, float f) {
        ViewParent viewRootImpl;
        if (Build.VERSION.SDK_INT > 29 && f > 0.0f && activity != null && (viewRootImpl = getViewRootImpl(peekDecorView(activity))) != null) {
            try {
                setFrameRate((Surface) mSurface.get(viewRootImpl), f);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.HighRefreshRateOpt", "setFrameRate", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
    }
}
