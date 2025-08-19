package com.ss.android.ugc.aweme.exp;

import X.C793702we;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("playlet_continue_insert_ad_strategy_exp")
/* loaded from: classes12.dex */
public final class PlayletContinueInsertAdStrategyExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C793702we LIZ = new C793702we();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(211));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(212));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
