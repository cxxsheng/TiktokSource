package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("record_max_duration_setting")
/* loaded from: classes9.dex */
public final class RecordMaxDurationSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(339));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (LIZ() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZ() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (LIZ() == 4) {
            z4 = true;
        }
        LJ = z4;
    }
}
