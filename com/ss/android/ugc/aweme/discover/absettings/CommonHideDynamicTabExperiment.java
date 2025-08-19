package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("enable_common_hide_dynamic_tab_android")
/* loaded from: classes13.dex */
public final class CommonHideDynamicTabExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(444));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            if (((Number) LIZ.getValue()).intValue() != 1) {
                return false;
            }
        } else if (ABManager.getInstance().getIntValue(true, "enable_common_hide_dynamic_tab_android", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
