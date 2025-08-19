package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_enable_preserve_data")
/* loaded from: classes15.dex */
public final class SearchEnablePreserveData {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(120));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
        return ABManager.getInstance().getBooleanValue(true, "search_enable_preserve_data", 31744, true);
    }
}
