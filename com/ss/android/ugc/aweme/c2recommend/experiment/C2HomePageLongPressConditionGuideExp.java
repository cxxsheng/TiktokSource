package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1BIE;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("homepage_long_press_condition_guide")
/* loaded from: classes42.dex */
public final class C2HomePageLongPressConditionGuideExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1BIE LIZ = new C1BIE(0, 0, 0, 0, 0, "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(159));

    public static C1BIE LIZ() {
        return (C1BIE) LIZIZ.getValue();
    }
}
