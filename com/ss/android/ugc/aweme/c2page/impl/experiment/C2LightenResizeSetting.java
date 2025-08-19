package com.ss.android.ugc.aweme.c2page.impl.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("c2_resize_")
/* loaded from: classes36.dex */
public final class C2LightenResizeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(169));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 0) {
            return true;
        }
        return false;
    }
}
