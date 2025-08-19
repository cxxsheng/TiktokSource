package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tools_publish_layout_improve")
/* loaded from: classes11.dex */
public final class PublishLayoutImprove {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(260));
        LIZ = lazy;
        boolean z2 = false;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z2 = true;
        }
        LIZJ = z2;
        ((Number) lazy.getValue()).intValue();
    }
}
