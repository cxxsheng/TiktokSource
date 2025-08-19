package com.ss.android.ugc.aweme.routemonitorapi;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("refactor_old_launch_log_type")
/* loaded from: classes21.dex */
public final class LaunchLogRefactorType {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1350));

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final void LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("gd_label", "refactor_with_empty_params");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, O.C("{\"type\":\"", type, "\"}"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("launch_log", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.routemonitorapi.LaunchLogRefactorType", "com.ss.android.ugc.aweme.routemonitorapi.LaunchLogRefactorType", "uploadLaunchLogWithEmptyParams", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, O.C("{\"type\":\"", type, "\"}"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("test_event_for_launch_log", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.routemonitorapi.LaunchLogRefactorType", "com.ss.android.ugc.aweme.routemonitorapi.LaunchLogRefactorType", "uploadTestEventLaunchLog", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
