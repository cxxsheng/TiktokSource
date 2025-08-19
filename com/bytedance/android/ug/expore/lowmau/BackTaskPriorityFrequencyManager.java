package com.bytedance.android.ug.expore.lowmau;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class BackTaskPriorityFrequencyManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(27));

    public static boolean LIZ() {
        return !DateUtils.LJI(((Keva) LIZ.getValue()).getLong("low_task_one_day_key", 0L), System.currentTimeMillis());
    }
}
