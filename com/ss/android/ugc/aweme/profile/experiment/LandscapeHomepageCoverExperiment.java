package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("landscape_homepage_cover_style")
/* loaded from: classes40.dex */
public final class LandscapeHomepageCoverExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(798));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(799));

    public static boolean LIZJ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ() {
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (((Number) LIZIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
