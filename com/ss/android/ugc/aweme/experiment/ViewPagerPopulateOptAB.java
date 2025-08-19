package com.ss.android.ugc.aweme.experiment;

import X.C14SR;
import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("vp_opt_ab")
/* loaded from: classes37.dex */
public final class ViewPagerPopulateOptAB {

    @Group(isDefault = true, value = "关")
    public static final C14SR LIZ = new C14SR();
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(259));
        LIZIZ = lazy;
        LIZJ = ((C14SR) lazy.getValue()).LIZIZ();
        lazy.getValue().getClass();
    }

    public static boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String strLIZ = ((C14SR) LIZIZ.getValue()).LIZ();
        if (TextUtils.isEmpty(scene) || strLIZ == null || !StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) scene, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
