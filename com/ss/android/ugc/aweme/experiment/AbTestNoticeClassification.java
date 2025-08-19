package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("notice_pin_highlight")
/* loaded from: classes37.dex */
public final class AbTestNoticeClassification {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(229));
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        ((Number) lazy.getValue()).intValue();
        if (((Number) lazy.getValue()).intValue() != 2) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
