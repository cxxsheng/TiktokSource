package com.ss.android.ugc.aweme.sticker.slideslip.config;

import X.AnonymousClass1046;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@ABKey("effect_sliding_category")
/* loaded from: classes33.dex */
public final class EffectSlidingCategory {

    @Group(isDefault = true, value = "default")
    public static final AnonymousClass1046 LIZ = new AnonymousClass1046(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(718));

    @JvmStatic
    public static final String LIZ() {
        Lazy lazy = LIZIZ;
        String strLIZ = ((AnonymousClass1046) lazy.getValue()).LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            String strLIZ2 = ((AnonymousClass1046) lazy.getValue()).LIZ();
            Intrinsics.checkNotNull(strLIZ2);
            return strLIZ2;
        }
        return "hot";
    }

    @JvmStatic
    public static final String LIZIZ() {
        Lazy lazy = LIZIZ;
        String strLIZIZ = ((AnonymousClass1046) lazy.getValue()).LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            String strLIZIZ2 = ((AnonymousClass1046) lazy.getValue()).LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ2);
            return strLIZIZ2;
        }
        return "热门";
    }
}
