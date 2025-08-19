package com.ss.android.ugc.aweme.degrade.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("biz_degrade_component_exp")
/* loaded from: classes13.dex */
public final class BizDegradeComponentExp {

    @Group(isDefault = true)
    public static final BizDegradeComponentConfig LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        new BizDegradeComponentExp();
        LIZ = new BizDegradeComponentConfig();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(442));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(443));
    }
}
