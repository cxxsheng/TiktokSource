package com.ss.android.ugc.aweme.property;

import X.C0TRM;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("enable_multi_photo_clip128_feature")
/* loaded from: classes32.dex */
public final class EnableMultiPhotoClip128Feature {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(595));

    @JvmStatic
    public static final boolean LIZ() {
        if (C0TRM.LJIJI() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
