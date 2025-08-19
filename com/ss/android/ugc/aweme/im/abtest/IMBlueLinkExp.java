package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("im_blue_link_enable")
/* loaded from: classes38.dex */
public final class IMBlueLinkExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(126));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
