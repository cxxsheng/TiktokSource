package com.ss.android.ugc.aweme.exp;

import X.C1697660uAb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_feed_insert_ad")
/* loaded from: classes28.dex */
public final class PlayletFeedInsertAdExp {

    @Group(isDefault = true, value = "对照组")
    public static final C1697660uAb LIZ = new C1697660uAb();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(161));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(BalanceExecutionNormalLow.ID));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C1697660uAb LIZIZ() {
        return (C1697660uAb) LIZIZ.getValue();
    }
}
