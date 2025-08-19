package com.bytedance.ies.ugc.kita.animator;

import X.C657302ae;
import X.InterfaceC657702ai;
import android.animation.AnimationHandler;
import android.view.Choreographer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class ProviderBridge implements AnimationHandler.AnimationFrameCallbackProvider {
    public boolean first = true;
    public final C657302ae mGuard;
    public final Method mMethod;
    public final AnimationHandler.AnimationFrameCallbackProvider mOrigin;

    public long getFrameDelay() {
        return this.mOrigin.getFrameDelay();
    }

    public long getFrameTime() {
        return this.mOrigin.getFrameTime();
    }

    public void postCommitCallback(Runnable runnable) {
        this.mOrigin.postCommitCallback(runnable);
    }

    public void setFrameDelay(long j) {
        this.mOrigin.setFrameDelay(j);
    }

    private void firstHint(String str) {
        if (!this.first) {
            return;
        }
        this.first = false;
    }

    public void postFrameCallback(Choreographer.FrameCallback frameCallback) {
        this.mGuard.getClass();
        InterfaceC657702ai interfaceC657702ai = C657302ae.f;
        if (interfaceC657702ai != null && interfaceC657702ai.intercept()) {
            firstHint("intercept");
            C657302ae c657302ae = this.mGuard;
            Method method = this.mMethod;
            c657302ae.getClass();
            try {
                InterfaceC657702ai interfaceC657702ai2 = C657302ae.f;
                Object obj = C657302ae.c;
                if (C657302ae.b) {
                    frameCallback = c657302ae.a;
                }
                interfaceC657702ai2.LIZIZ(obj, method, frameCallback);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.kit.ani.KitaAnimator", "postFrameCallback", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        firstHint("origin");
        AnimationHandler.AnimationFrameCallbackProvider animationFrameCallbackProvider = this.mOrigin;
        if (C657302ae.b) {
            frameCallback = this.mGuard.a;
        }
        animationFrameCallbackProvider.postFrameCallback(frameCallback);
    }

    public ProviderBridge(Object obj, C657302ae c657302ae, Method method) {
        this.mGuard = c657302ae;
        this.mOrigin = (AnimationHandler.AnimationFrameCallbackProvider) obj;
        this.mMethod = method;
    }
}
