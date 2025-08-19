package com.ss.android.ugc.aweme.flowfeed.collect;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("open_collect_btn")
/* loaded from: classes15.dex */
public final class OpenCollectExp {
    public static final OpenCollectExp INSTANCE = new OpenCollectExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(366));

    public final boolean isEnable() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
