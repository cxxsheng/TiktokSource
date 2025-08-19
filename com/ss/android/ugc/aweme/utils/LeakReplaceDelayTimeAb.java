package com.ss.android.ugc.aweme.utils;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("leak_replace_delay_time_ab")
/* loaded from: classes.dex */
public final class LeakReplaceDelayTimeAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LeakReplaceDelayTimeAb$time$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.utils.LeakReplaceDelayTimeAb$time$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "leak_replace_delay_time_ab", 31744, 120000L));
        }
    });
}
