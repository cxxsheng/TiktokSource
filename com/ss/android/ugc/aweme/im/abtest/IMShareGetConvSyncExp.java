package com.ss.android.ugc.aweme.im.abtest;

import X.C1364400lV5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("im_share_get_conv_sync_exp")
/* loaded from: classes24.dex */
public final class IMShareGetConvSyncExp {

    @Group(isDefault = true, value = "默认关")
    public static final C1364400lV5 LIZ = new C1364400lV5(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(313));

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (!((C1364400lV5) lazy.getValue()).LIZ() && !((C1364400lV5) lazy.getValue()).LIZIZ()) {
            return false;
        }
        return true;
    }
}
