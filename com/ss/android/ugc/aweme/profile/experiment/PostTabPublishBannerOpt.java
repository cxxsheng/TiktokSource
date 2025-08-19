package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("AWEPostTabPublishBannerOpt")
/* loaded from: classes33.dex */
public final class PostTabPublishBannerOpt {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(531));
        LIZ = lazy;
        boolean z3 = false;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z3 = true;
        }
        LIZLLL = z3;
    }
}
