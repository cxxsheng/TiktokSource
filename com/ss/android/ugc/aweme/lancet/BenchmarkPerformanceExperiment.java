package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("enable_benchmark_performance")
/* loaded from: classes.dex */
public interface BenchmarkPerformanceExperiment {

    @Group(isDefault = true, value = "不使用 benchmark 评分")
    public static final boolean DISABLE = false;

    @Group("使用 benchmark 评分")
    public static final boolean ENABLE = true;
}
