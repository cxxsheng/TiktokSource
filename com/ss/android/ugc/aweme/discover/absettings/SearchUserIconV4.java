package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("enable_personal_search_btn")
/* loaded from: classes15.dex */
public final class SearchUserIconV4 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(161));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            if (((Number) LIZ.getValue()).intValue() != 1) {
                return false;
            }
        } else if (ABManager.getInstance().getIntValue(true, "enable_personal_search_btn", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
