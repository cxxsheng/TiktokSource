package com.ss.android.ugc.route_monitor.impl.route_out;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AppLifeMonitor$cleanResumeActivityList$1 extends Lambda implements Function1<WeakReference<Activity>, Boolean> {
    public final /* synthetic */ Activity $activity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLifeMonitor$cleanResumeActivityList$1(Activity activity) {
        super(1);
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<Activity> weakReference) {
        boolean z;
        Activity activity = weakReference.get();
        if (activity != null && activity != this.$activity) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
