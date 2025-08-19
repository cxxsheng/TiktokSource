package com.ss.android.ugc.aweme.gc;

import X.C1267780izF;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("gc_statistic")
/* loaded from: classes21.dex */
public final class GcStatisticAB {

    @Group(isDefault = true, value = "default")
    public static final C1267780izF LIZ = new C1267780izF();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(925));

    public static final C1267780izF LIZ() {
        return (C1267780izF) LIZIZ.getValue();
    }
}
