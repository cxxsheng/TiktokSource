package com.ss.android.ugc.aweme.main.experiment;

import X.C387201Vr;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("home_reject_default_dot_component_ab")
/* loaded from: classes44.dex */
public final class HomeRejectDefaultDotComponentAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS346S0000000_48.get$arr$(384));

    public static boolean LIZ(String tabId) {
        String[] strArrLIZIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        Lazy lazy = HomeRejectDefaultComponentWhiteList.LIZ;
        C387201Vr c387201Vr = (C387201Vr) HomeRejectDefaultComponentWhiteList.LIZ.getValue();
        if (c387201Vr != null && (strArrLIZIZ = c387201Vr.LIZIZ()) != null && ArraysKt___ArraysKt.contains(strArrLIZIZ, tabId)) {
            return false;
        }
        return true;
    }
}
