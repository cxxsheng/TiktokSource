package com.ss.android.ugc.aweme.legoImp.dex2oat.ab;

import X.C777100UTp;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("dex2oat_adaptive_downgrade")
/* loaded from: classes13.dex */
public final class AdaptiveDowngradeAB {

    @Group(isDefault = true, value = "不进行自适应降级")
    public static final C777100UTp LIZ = new C777100UTp(Boolean.FALSE, 1L, 16L, "");
    public static final Lazy LIZIZ;

    static {
        new C777100UTp(Boolean.TRUE, 1L, 4L, "");
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(744));
    }
}
