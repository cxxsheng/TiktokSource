package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C882270YcY;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("double_column_rs_opt")
/* loaded from: classes15.dex */
public final class DoubleColumnRSOptExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C882270YcY LIZ = new C882270YcY(null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(404));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(403));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(402));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static C882270YcY LIZIZ() {
        return (C882270YcY) LIZIZ.getValue();
    }
}
