package com.bytedance.sdk.openadsdk.yv;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes3.dex */
public class yv implements Application.ActivityLifecycleCallbacks {
    public static volatile boolean yv;
    public int fo;
    public InterfaceC0129yv z;

    /* renamed from: com.bytedance.sdk.openadsdk.yv.yv$yv, reason: collision with other inner class name */
    public interface InterfaceC0129yv {
        void fo();

        void yv();
    }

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

    public Boolean yv() {
        return Boolean.valueOf(yv);
    }

    public void yv(InterfaceC0129yv interfaceC0129yv) {
        this.z = interfaceC0129yv;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.fo++;
        yv = false;
        InterfaceC0129yv interfaceC0129yv = this.z;
        if (interfaceC0129yv != null) {
            interfaceC0129yv.fo();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.fo - 1;
        this.fo = i;
        if (i == 0) {
            yv = true;
            InterfaceC0129yv interfaceC0129yv = this.z;
            if (interfaceC0129yv != null) {
                interfaceC0129yv.yv();
            }
        }
    }
}
