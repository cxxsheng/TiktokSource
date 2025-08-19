package com.ss.android.ugc.aweme.shortvideo.performance.mgr;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("av_performance_monitor_config")
/* loaded from: classes17.dex */
public final class AVPerformanceMonitorSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final AVPerfMonitorConfig LIZ = new AVPerfMonitorConfig(100, 600, 600, PageSessionHandleDelay.DEFAULT, 5000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(848));
}
