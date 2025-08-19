package com.ss.android.ugc.aweme.commercialize.utils;

import X.ActivityC714350RtO;
import android.app.Activity;
import com.bytedance.ies.uikit.base.AppHooks;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public /* synthetic */ class RocketActivityProxy$onActivityResumed$1 extends FunctionReferenceImpl implements Function1<Activity, Unit> {
    public RocketActivityProxy$onActivityResumed$1(Object obj) {
        super(1, obj, ActivityC714350RtO.class, "proxyResume", "proxyResume(Landroid/app/Activity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
        invoke2(activity);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ActivityC714350RtO activityC714350RtO = ActivityC714350RtO.a;
        AppHooks.ActivityLifeCycleHook activityHook = AppHooks.getActivityHook();
        if (activityHook != null) {
            activityHook.onActivityResumed(p0);
        }
    }
}
