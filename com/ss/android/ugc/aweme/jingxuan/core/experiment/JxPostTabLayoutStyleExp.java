package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("jx_post_show_style")
/* loaded from: classes40.dex */
public final class JxPostTabLayoutStyleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(696));

    public static boolean LIZ() {
        if (LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        if (LIZIZ() == 2 || LIZIZ() == 1) {
            return true;
        }
        return false;
    }
}
