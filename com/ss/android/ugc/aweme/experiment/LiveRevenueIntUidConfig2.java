package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "live_revenue_int_uid_config2")
/* loaded from: classes.dex */
public final class LiveRevenueIntUidConfig2 {

    @Group(isDefault = true, value = "未命中")
    public static final int DEFAULT = 9999;

    @Group("对照组")
    public static final int NORMAL = 0;

    @Group("实验组")
    public static final int V1 = 1;
    public static final LiveRevenueIntUidConfig2 INSTANCE = new LiveRevenueIntUidConfig2();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LiveRevenueIntUidConfig2$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LiveRevenueIntUidConfig2$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(false, "live_revenue_int_uid_config2", 31744, 9999));
        }
    });

    public final int type() {
        return getValue();
    }

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
