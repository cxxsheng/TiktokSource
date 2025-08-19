package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("feed_bar_refresh_strategy")
/* loaded from: classes40.dex */
public final class MultiAimBarRefreshTimingOptExp {
    public static final int LIZ;
    public static final boolean LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "feed_bar_refresh_strategy", 31744, 0);
        LIZ = intValue;
        if (intValue == 0) {
            z = false;
        }
        LIZIZ = z;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(856));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(855));
    }
}
