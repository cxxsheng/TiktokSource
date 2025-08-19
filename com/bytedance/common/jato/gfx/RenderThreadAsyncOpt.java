package com.bytedance.common.jato.gfx;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes47.dex */
public class RenderThreadAsyncOpt {
    public static final DrawOnceStateChangeListener drawOnceStateChangeListener;
    public static Method getThreadedRenderer = null;
    public static volatile int inited = -1;
    public static Field mNativeProxy = null;
    public static int pauseDrawInited = -1;
    public static final ResumeStateChangeListener resumeStateChangeListener;

    public static native boolean nativeAsyncDraw(boolean z);

    public static native void nativeDrawOnceWhenPaused(long j);

    public static native boolean nativeInit(int i);

    public static native boolean nativePauseDraw(long j, boolean z);

    public static native boolean nativeSkipDraw(float f, float f2, float f3);

    public static native boolean nativeSkipDrawInit(int i);

    public static native boolean nativeSkipDrawWhenBusy(int i, int i2, int i3);

    public static class DrawOnceStateChangeListener implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        public DrawOnceStateChangeListener() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            RenderThreadAsyncOpt.drawOnceWhenPaused(view);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public static class ResumeStateChangeListener implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        public ResumeStateChangeListener() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            RenderThreadAsyncOpt.pauseDraw(view, false);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    static {
        resumeStateChangeListener = new ResumeStateChangeListener();
        drawOnceStateChangeListener = new DrawOnceStateChangeListener();
    }

    public static boolean checkPauseDrawInit() {
        if (pauseDrawInited == -1) {
            try {
                initPauseDraw();
                if (nativeSkipDrawInit(2)) {
                    pauseDrawInited = 1;
                } else {
                    pauseDrawInited = 0;
                }
            } catch (NoSuchFieldException | NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.RenderThreadAsyncOpt", "checkPauseDrawInit", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                pauseDrawInited = 0;
            }
        }
        if (pauseDrawInited != 1) {
            return false;
        }
        return true;
    }

    public static void initPauseDraw() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Field declaredField;
        Method declaredMethod = View.class.getDeclaredMethod("getThreadedRenderer", new Class[0]);
        declaredMethod.setAccessible(true);
        Class<?> returnType = declaredMethod.getReturnType();
        if (Build.VERSION.SDK_INT >= 29) {
            declaredField = returnType.getSuperclass().getDeclaredField("mNativeProxy");
        } else {
            declaredField = returnType.getDeclaredField("mNativeProxy");
        }
        declaredField.setAccessible(true);
        mNativeProxy = declaredField;
        getThreadedRenderer = declaredMethod;
    }

    public static boolean drawOnceWhenPaused(Activity activity) {
        View decorView;
        if (activity == null || (decorView = getDecorView(activity)) == null) {
            return false;
        }
        return drawOnceWhenPaused(decorView);
    }

    public static View getDecorView(Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.peekDecorView();
    }

    public static boolean asyncDraw(boolean z) {
        if (!Process.is64Bit() || inited != 1) {
            return false;
        }
        return nativeAsyncDraw(z);
    }

    public static boolean init(int i) {
        if (!Process.is64Bit()) {
            return false;
        }
        if (inited == -1) {
            if (nativeInit(i)) {
                inited = 1;
            } else {
                inited = 0;
            }
        }
        if (inited != 1) {
            return false;
        }
        return true;
    }

    public static boolean drawOnceWhenPaused(View view) {
        if (view != null && checkPauseDrawInit()) {
            Method method = getThreadedRenderer;
            Field field = mNativeProxy;
            if (method != null && field != null) {
                if (!view.isAttachedToWindow()) {
                    view.addOnAttachStateChangeListener(drawOnceStateChangeListener);
                    return false;
                }
                try {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[0]);
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                        return false;
                    }
                    nativeDrawOnceWhenPaused(((Long) field.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)).longValue());
                    return true;
                } catch (IllegalAccessException | InvocationTargetException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.RenderThreadAsyncOpt", "drawOnceWhenPaused", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean pauseActivity(Activity activity, boolean z) {
        return pauseDraw(getDecorView(activity), z);
    }

    public static boolean pauseAllActivity(Application application, final boolean z) {
        if (!checkPauseDrawInit()) {
            return false;
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.common.jato.gfx.RenderThreadAsyncOpt.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                RenderThreadAsyncOpt.pauseActivity(activity, false);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (z) {
                    RenderThreadAsyncOpt.pauseActivity(activity, true);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (z) {
                    RenderThreadAsyncOpt.pauseActivity(activity, false);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (!z) {
                    RenderThreadAsyncOpt.pauseActivity(activity, false);
                } else {
                    RenderThreadAsyncOpt.drawOnceWhenPaused(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (!z) {
                    RenderThreadAsyncOpt.pauseActivity(activity, true);
                }
            }
        });
        return true;
    }

    public static boolean pauseDraw(View view, boolean z) {
        if (view != null && checkPauseDrawInit()) {
            Method method = getThreadedRenderer;
            Field field = mNativeProxy;
            if (method != null && field != null) {
                if (!view.isAttachedToWindow()) {
                    if (!z) {
                        view.addOnAttachStateChangeListener(resumeStateChangeListener);
                        return true;
                    }
                    view.removeOnAttachStateChangeListener(resumeStateChangeListener);
                    return true;
                }
                try {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[0]);
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                        return false;
                    }
                    return nativePauseDraw(((Long) field.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)).longValue(), z);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.jat5.gfx.RenderThreadAsyncOpt", "pauseDraw", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                }
            }
        }
        return false;
    }

    public static boolean skipDelayDraw(float f, float f2, float f3) {
        if (!Process.is64Bit()) {
            return false;
        }
        return nativeSkipDraw(f, f2, f3);
    }

    public static boolean skipDrawWhenBusy(int i, int i2, int i3) {
        if (!Process.is64Bit()) {
            return false;
        }
        return nativeSkipDrawWhenBusy(i, i2, i3);
    }
}
