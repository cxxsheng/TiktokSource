package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("render_schedule_priority_config")
/* loaded from: classes21.dex */
public final class RenderSchedulePriorityTaskConfig extends BaseSchedulePriorityTaskConfig {
    public static final RenderSchedulePriorityTaskConfig LJIIIZ = new RenderSchedulePriorityTaskConfig();
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(394));

    @Override // com.ss.android.ugc.aweme.ab.BaseSchedulePriorityTaskConfig
    public final int LIZ() {
        return ((Number) LJIIJ.getValue()).intValue();
    }
}
