package com.ss.android.ugc.aweme.nunki;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("legoinflate_fix_degrade")
/* loaded from: classes21.dex */
public final class LegoInflateFixDegradeAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1317));

    @JvmStatic
    public static final void LIZ() {
        NunkiDegradeV5ExpKt.LIZ().storeBoolean("legoinflate_fix_degrade", ABManager.getInstance().getBooleanValue(true, "legoinflate_fix_degrade", 31744, false));
    }
}
