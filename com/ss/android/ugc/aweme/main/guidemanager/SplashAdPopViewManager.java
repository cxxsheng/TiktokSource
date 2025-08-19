package com.ss.android.ugc.aweme.main.guidemanager;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes16.dex */
public final class SplashAdPopViewManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(958));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SplashAdPopViewManager$logSplashAdTask$1(msg, null), 2, null);
    }

    public static void LIZIZ(long j, long j2, String eventType, String triggerScene) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam("trigger_scene", triggerScene);
        eventMapBuilderNewBuilder.appendParam("current_uid", (String) LIZ.getValue());
        eventMapBuilderNewBuilder.appendParam("time", j);
        eventMapBuilderNewBuilder.appendParam("duration", j2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("splash_ad_pop_view_async_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.guidemanager.SplashAdPopViewManager", "com.ss.android.ugc.aweme.main.guidemanager.SplashAdPopViewManager", "mobSplashAdTask", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "0");
    }
}
