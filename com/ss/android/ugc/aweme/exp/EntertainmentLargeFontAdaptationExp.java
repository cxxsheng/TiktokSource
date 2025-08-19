package com.ss.android.ugc.aweme.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.playlet.PlayletInjectService;
import com.ss.android.ugc.aweme.playlet.inject.FontMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("entertainment_large_font_adaptation_exp")
/* loaded from: classes40.dex */
public final class EntertainmentLargeFontAdaptationExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(371));

    public static FontMode LIZ() {
        if (PlayletInjectService.LIZJ().LIZ() && ((Boolean) LIZ.getValue()).booleanValue()) {
            return PlayletInjectService.LIZJ().LIZIZ();
        }
        return FontMode.SCALE_100;
    }
}
