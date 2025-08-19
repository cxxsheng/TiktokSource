package com.ss.android.ugc.aweme.search.dynamic.ab;

import X.C1181130gjU;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_lynx_recycled_log_enable")
/* loaded from: classes15.dex */
public final class SearchLynxRecycledLogEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(507));

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            C1181130gjU.LIZJ("SearchLynxRecycledLogEnable", msg);
        }
    }
}
