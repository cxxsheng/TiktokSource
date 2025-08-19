package com.bytedance.locallife.aweme.groupon.experiment;

import X.C975640bO3;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_homepage_refresh_refactor")
/* loaded from: classes17.dex */
public final class GrouponRefreshRefactorExp {

    @Group(isDefault = true, value = "默认")
    public static final C975640bO3 LIZ = new C975640bO3(false, false, false, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(103));

    public static boolean LIZ() {
        return LIZJ().LIZIZ();
    }

    public static boolean LIZIZ() {
        return LIZJ().LIZLLL();
    }

    public static C975640bO3 LIZJ() {
        return (C975640bO3) LIZIZ.getValue();
    }
}
