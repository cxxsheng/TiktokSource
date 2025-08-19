package com.bytedance.android.livesdkapi.performance;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager")
/* loaded from: classes27.dex */
public interface IPerformanceStrategyManager extends IService {
    public static final int PERFORMANCE_LEVEL_DEGRADE_3 = 3;
    public static final int PERFORMANCE_LEVEL_DEGRADE_4 = 4;
    public static final int PERFORMANCE_LEVEL_DEGRADE_5 = 5;
    public static final int PERFORMANCE_LEVEL_ENHANCE_10 = 10;
    public static final int PERFORMANCE_LEVEL_ENHANCE_7 = 7;
    public static final int PERFORMANCE_LEVEL_ENHANCE_8 = 8;
    public static final int PERFORMANCE_LEVEL_ENHANCE_9 = 9;

    boolean canLoad(int i);

    boolean canShowAnimation(int i);

    boolean enableRevOpt();

    int getCurrentPerformanceLevel();

    void registerPerformanceStrategyTask(int i, BasePerformanceStrategyTask basePerformanceStrategyTask);

    void unregisterPerformanceStrategyTask(int i);
}
