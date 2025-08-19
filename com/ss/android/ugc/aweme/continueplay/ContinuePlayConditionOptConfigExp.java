package com.ss.android.ugc.aweme.continueplay;

import X.C1693380u3h;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("continue_play_condition_opt_config")
/* loaded from: classes28.dex */
public final class ContinuePlayConditionOptConfigExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1693380u3h LIZ = new C1693380u3h();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(116));

    public static C1693380u3h LIZ() {
        return (C1693380u3h) LIZIZ.getValue();
    }
}
