package com.ss.android.ugc.aweme.commercialize.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("color_button_dynamic_flash")
/* loaded from: classes40.dex */
public final class NativeButtonChangeColorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(312));

    public static boolean LIZ() {
        ChangeColorConfig changeColorConfig = (ChangeColorConfig) LIZ.getValue();
        if (changeColorConfig != null) {
            return Intrinsics.areEqual(changeColorConfig.isDark(), Boolean.TRUE);
        }
        return false;
    }
}
