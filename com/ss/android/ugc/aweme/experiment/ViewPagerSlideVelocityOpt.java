package com.ss.android.ugc.aweme.experiment;

import X.C2021507pC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("view_pager_slide_velocity_opt")
/* loaded from: classes45.dex */
public final class ViewPagerSlideVelocityOpt {

    @Group(isDefault = true, value = "线上")
    public static final C2021507pC LIZ = new C2021507pC(false, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(328));

    public static final C2021507pC LIZ() {
        return (C2021507pC) LIZIZ.getValue();
    }
}
