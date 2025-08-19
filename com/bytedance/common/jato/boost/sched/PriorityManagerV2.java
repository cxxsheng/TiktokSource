package com.bytedance.common.jato.boost.sched;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes43.dex */
public class PriorityManagerV2 {
    public static volatile Application.ActivityLifecycleCallbacks gActivityCallback;
    public static volatile int renderThreadTid;

    public static native void fetchRenderThreadTid();

    public static native int getRenderThreadTid();

    public static native int nativeInit(boolean z);

    public static native int nativeResetPriority(int i);

    public static native int nativeSetPriority(int i, int i2);

    public static void resetPriority() {
        resetPriority(Process.myTid());
    }

    static {
        JatoNativeLoader.loadLibrary();
        renderThreadTid = -1;
        gActivityCallback = null;
    }

    public static int getRThreadTid() {
        if (renderThreadTid < 0) {
            renderThreadTid = getRenderThreadTid();
        }
        return renderThreadTid;
    }

    public static synchronized void resetRenderThread() {
        if (renderThreadTid > 0) {
            resetPriority(renderThreadTid);
        }
    }

    public static void resetPriority(int i) {
        nativeResetPriority(i);
    }

    public static void setPriority(int i) {
        setPriority(Process.myTid(), i);
    }

    public static void setPriority(int i, int i2) {
        nativeSetPriority(i, i2);
    }

    public static void init(boolean z, boolean z2) {
        nativeInit(z);
        fetchRenderThreadTid();
        if (z2) {
            ThreadPrioProtector.nativeInit();
        }
    }

    public static synchronized void promoteRenderThread(final Application application, final int i) {
        if (renderThreadTid < 0) {
            renderThreadTid = getRenderThreadTid();
        }
        if (renderThreadTid > 0) {
            setPriority(renderThreadTid, i);
        } else if (gActivityCallback == null) {
            gActivityCallback = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.common.jato.boost.sched.PriorityManagerV2.1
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
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    PriorityManagerV2.renderThreadTid = PriorityManagerV2.getRenderThreadTid();
                    if (PriorityManagerV2.renderThreadTid > 0) {
                        PriorityManagerV2.setPriority(PriorityManagerV2.renderThreadTid, i);
                        application.unregisterActivityLifecycleCallbacks(this);
                    }
                }
            };
            application.registerActivityLifecycleCallbacks(gActivityCallback);
        }
    }
}
