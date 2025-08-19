package com.ss.android.download.api.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import kotlin.TypeCastException;

/* loaded from: classes35.dex */
public final class DefaultAppStatusChecker {
    public static int foregroundActivityCount;
    public static volatile boolean sInit;
    public static final DefaultAppStatusChecker INSTANCE = new DefaultAppStatusChecker();
    public static volatile boolean mIsAppBackground = true;

    public final boolean isAppBackground() {
        if (GlobalInfo.getContext() instanceof Application) {
            Context context = GlobalInfo.getContext();
            if (context != null) {
                init((Application) context);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
            }
        }
        return mIsAppBackground;
    }

    public static final /* synthetic */ int access$getForegroundActivityCount$p(DefaultAppStatusChecker defaultAppStatusChecker) {
        return foregroundActivityCount;
    }

    public final synchronized boolean init(Application application) {
        if (!sInit && application != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.download.api.common.DefaultAppStatusChecker.init.1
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
                    DefaultAppStatusChecker defaultAppStatusChecker = DefaultAppStatusChecker.INSTANCE;
                    DefaultAppStatusChecker.foregroundActivityCount = DefaultAppStatusChecker.access$getForegroundActivityCount$p(defaultAppStatusChecker) + 1;
                    if (DefaultAppStatusChecker.access$getForegroundActivityCount$p(defaultAppStatusChecker) != 1) {
                        return;
                    }
                    DefaultAppStatusChecker.mIsAppBackground = false;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    DefaultAppStatusChecker defaultAppStatusChecker = DefaultAppStatusChecker.INSTANCE;
                    DefaultAppStatusChecker.foregroundActivityCount = DefaultAppStatusChecker.access$getForegroundActivityCount$p(defaultAppStatusChecker) - 1;
                    if (DefaultAppStatusChecker.access$getForegroundActivityCount$p(defaultAppStatusChecker) != 0) {
                        return;
                    }
                    DefaultAppStatusChecker.mIsAppBackground = true;
                }
            });
            sInit = true;
        }
        return sInit;
    }
}
