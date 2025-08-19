package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("profile_post_holder_pre_create")
/* loaded from: classes36.dex */
public final class ProfilePostHolderPreCreateExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(320));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
