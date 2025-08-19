package com.ss.android.ugc.aweme.playlet.exp;

import X.C808040Vg7;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("playlet_cinema_first_appear_opt_exp")
/* loaded from: classes13.dex */
public final class PlayletCinemaFirstAppearOptExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C808040Vg7 LIZ = new C808040Vg7(false, 259200, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(814));

    public static C808040Vg7 LIZ() {
        return (C808040Vg7) LIZIZ.getValue();
    }
}
