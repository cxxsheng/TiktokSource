package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_self_virtual_avatar_sort")
/* loaded from: classes31.dex */
public final class ABImTopWindowHidehostAvatarExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(429));
        LIZ = lazy;
        boolean z2 = true;
        if ((((Number) lazy.getValue()).intValue() & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if ((((Number) lazy.getValue()).intValue() & 2) <= 0) {
            z2 = false;
        }
        LIZJ = z2;
        ((Number) lazy.getValue()).intValue();
    }
}
