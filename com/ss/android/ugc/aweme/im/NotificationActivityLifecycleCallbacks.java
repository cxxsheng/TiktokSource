package com.ss.android.ugc.aweme.im;

import X.C1184760gpL;
import X.C709802j7;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchColdLaunchOptExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NotificationActivityLifecycleCallbacks implements LifecycleAutoRegisterCallback {
    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterForeground(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        return C709802j7.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        NotificationManager.LIZ().onActivityPaused(activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((RouteMonitor.LJJJJLL().LJJIJIIJI(activity) || ISearchService.Companion.LIZ(ISearchService.LIZ).LJLLJ(activity)) && ((C1184760gpL) SearchColdLaunchOptExperiment.LIZIZ.getValue()).LIZ()) {
            return;
        }
        NotificationManager.LIZ().onActivityResumed(activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (RouteMonitor.LJJJJLL().LJJIJIIJI(activity) && DeeplinkHandlerActivityLaunchOptimizeExp.LIZ()) {
            return;
        }
        NotificationManager.LIZ().onActivityCreated(activity, bundle);
    }
}
