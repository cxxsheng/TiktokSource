package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_ui_quality_native_card")
/* loaded from: classes15.dex */
public final class SearchUiQualityNativeCardExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(BalanceExecutionNormalLow.ID));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
