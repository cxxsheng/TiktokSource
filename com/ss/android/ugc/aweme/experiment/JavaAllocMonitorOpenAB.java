package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("java_alloc_monitor_open")
/* loaded from: classes21.dex */
public final class JavaAllocMonitorOpenAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(709));

    @JvmStatic
    public static final boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 1) == 1) {
            return true;
        }
        return false;
    }
}
