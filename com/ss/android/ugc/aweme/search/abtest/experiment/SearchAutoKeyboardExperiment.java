package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1168140gOX;
import android.content.Context;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("middle_page_keyboard_show_strategy")
/* loaded from: classes20.dex */
public final class SearchAutoKeyboardExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(493));

    public static boolean LIZ(Context context) {
        if (context != null && !ComplianceServiceProvider.businessService().isGuestMode() && ((Number) LIZ.getValue()).intValue() == 2 && !C1168140gOX.LIZJ(context)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        if (context != null && !ComplianceServiceProvider.businessService().isGuestMode() && ((Number) LIZ.getValue()).intValue() == 2 && !C1168140gOX.LIZJ(context)) {
            return true;
        }
        return false;
    }
}
