package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("im_sdk_ws_performance_monitor_white_list")
/* loaded from: classes19.dex */
public final class SdkOptionsWsPerformanceMonitorWhiteListExperiment {
    public static final SdkOptionsWsPerformanceMonitorWhiteListExperiment INSTANCE = new SdkOptionsWsPerformanceMonitorWhiteListExperiment();

    @Group(isDefault = true)
    public static final int[] DEFAULT = new int[0];
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(96));

    public final int[] getDEFAULT() {
        return DEFAULT;
    }

    public final int[] getValue() {
        return (int[]) value$delegate.getValue();
    }
}
