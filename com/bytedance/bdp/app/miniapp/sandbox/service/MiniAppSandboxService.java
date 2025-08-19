package com.bytedance.bdp.app.miniapp.sandbox.service;

import X.C0DST;
import X.C0JHZ;
import X.C493550JHa;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppSandboxService extends ContextService<BdpAppContext> {
    public static final C493550JHa Companion = new Object() { // from class: X.0JHa
    };
    public C0JHZ a;
    public Application b;
    public C0DST sandboxBalloon;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        Application application;
        super.onDestroy();
        this.sandboxBalloon = null;
        C0JHZ c0jhz = this.a;
        if (c0jhz != null && (application = this.b) != null) {
            application.unregisterActivityLifecycleCallbacks(c0jhz);
        }
        BdpLogger.i("MiniAppSandboxService", "onDestroy");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0JHZ] */
    public final void onMiniAppLaunch() {
        BdpLogger.i("MiniAppSandboxService", "onMiniAppLaunch");
        this.sandboxBalloon = new C0DST();
        final WeakReference weakReference = new WeakReference(getAppContext());
        final C0DST c0dst = this.sandboxBalloon;
        Intrinsics.checkNotNull(c0dst);
        this.a = new Application.ActivityLifecycleCallbacks(weakReference, c0dst) { // from class: X.0JHZ
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "appContextWr");
                Intrinsics.checkNotNullParameter(c0dst, "sandboxBalloon");
            }
        };
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        this.b = hostApplication;
        if (hostApplication != null) {
            hostApplication.registerActivityLifecycleCallbacks(this.a);
        }
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null) {
            BdpPool.postMain(100L, new Runnable() { // from class: X.0JHY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    BdpLogger.i("MiniAppSandboxService", "init, show balloon...");
                    C0DST c0dst2 = this.a.sandboxBalloon;
                    if (c0dst2 != null) {
                        c0dst2.LIZ(currentActivity);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSandboxService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        super.stateChanged(source, event);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(event.name());
        BdpLogger.d("MiniAppSandboxService", StringBuilderCache.release(sb));
    }
}
