package com.ss.android.ugc.aweme.shortvideo.performance.mgr;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorSwitch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("av_performance_monitor_detail_switch")
/* loaded from: classes17.dex */
public final class AVPerformanceMonitorDetailSwitch {

    @Group(isDefault = true, value = "默认配置")
    public static final AVPerfMonitorSwitch LIZ = new AVPerfMonitorSwitch(true, true, true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(847));
}
