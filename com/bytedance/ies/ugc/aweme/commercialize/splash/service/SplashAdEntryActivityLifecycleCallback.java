package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.C1279030jHO;
import X.C709802j7;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ab.InitSplashAdTaskOpt;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SplashAdEntryActivityLifecycleCallback implements LifecycleAutoRegisterCallback {
    public final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((SplashAdEntryActivityLifecycleCallback$enable$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdEntryActivityLifecycleCallback$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (C709802j7.LIZIZ() && ((Boolean) InitSplashAdTaskOpt.LIZ.getValue()).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 26));

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        return getEnable();
    }

    private final C1279030jHO getInstance() {
        return (C1279030jHO) this.instance$delegate.getValue();
    }

    public final boolean getEnable() {
        return ((Boolean) this.enable$delegate.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public void onAppEnterBackGround(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public void onAppEnterForeground(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LifecycleAutoRegisterCallback.CC.$default$onActivityDestroyed(this, activity);
        getInstance();
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LifecycleAutoRegisterCallback.CC.$default$onActivityPaused(this, activity);
        C1279030jHO splashAdEntryActivityLifecycleCallback = getInstance();
        if (splashAdEntryActivityLifecycleCallback != null) {
            splashAdEntryActivityLifecycleCallback.LJIIJJI.LIZ(activity, "pause");
            if (activity instanceof AppMonitor.IHomeActivity) {
                splashAdEntryActivityLifecycleCallback.LJ = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LifecycleAutoRegisterCallback.CC.$default$onActivityResumed(this, activity);
        C1279030jHO splashAdEntryActivityLifecycleCallback = getInstance();
        if (splashAdEntryActivityLifecycleCallback != null) {
            splashAdEntryActivityLifecycleCallback.LIZJ(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LifecycleAutoRegisterCallback.CC.$default$onActivityStarted(this, activity);
        C1279030jHO splashAdEntryActivityLifecycleCallback = getInstance();
        if (splashAdEntryActivityLifecycleCallback != null) {
            splashAdEntryActivityLifecycleCallback.LIZLLL(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LifecycleAutoRegisterCallback.CC.$default$onActivityStopped(this, activity);
        C1279030jHO splashAdEntryActivityLifecycleCallback = getInstance();
        if (splashAdEntryActivityLifecycleCallback != null) {
            splashAdEntryActivityLifecycleCallback.LJ(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LifecycleAutoRegisterCallback.CC.$default$onActivityCreated(this, activity, bundle);
        C1279030jHO splashAdEntryActivityLifecycleCallback = getInstance();
        if (splashAdEntryActivityLifecycleCallback != null) {
            splashAdEntryActivityLifecycleCallback.LJIIJJI.LIZ(activity, "create");
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        LifecycleAutoRegisterCallback.CC.$default$onActivitySaveInstanceState(this, activity, outState);
        getInstance();
    }
}
