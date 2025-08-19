package com.ss.android.ugc.aweme.homepage.experiment;

import X.C854500XXh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("homepage_remote_ab_config")
/* loaded from: classes14.dex */
public final class HomePageControllerExpr {

    @Group(isDefault = true, value = "线上对照组")
    public static final C854500XXh LIZ = new C854500XXh(false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(447));

    public static C854500XXh LIZIZ() {
        return (C854500XXh) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (!LIZIZ().LIZ() && !LIZIZ().LIZIZ() && !LIZIZ().LIZJ()) {
            return false;
        }
        return true;
    }
}
