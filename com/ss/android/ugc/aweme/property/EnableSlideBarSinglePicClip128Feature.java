package com.ss.android.ugc.aweme.property;

import X.C0TRM;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("enable_slidebar_single_pic_clip128_feature")
/* loaded from: classes32.dex */
public final class EnableSlideBarSinglePicClip128Feature {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(604));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C0TRM.LJIJI()) {
            return true;
        }
        return false;
    }
}
