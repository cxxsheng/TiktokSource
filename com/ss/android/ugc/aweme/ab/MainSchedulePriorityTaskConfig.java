package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("schedule_priority_task_config")
/* loaded from: classes21.dex */
public final class MainSchedulePriorityTaskConfig extends BaseSchedulePriorityTaskConfig {
    public static final MainSchedulePriorityTaskConfig LJIIIZ = new MainSchedulePriorityTaskConfig();
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(393));

    @Override // com.ss.android.ugc.aweme.ab.BaseSchedulePriorityTaskConfig
    public final int LIZ() {
        return ((Number) LJIIJ.getValue()).intValue();
    }
}
