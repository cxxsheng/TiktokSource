package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment;

import X.C2266421Dgb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("jx_player_moveup_config")
/* loaded from: classes44.dex */
public final class LandscapeRelativePositionCalcExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2266421Dgb LIZ = new C2266421Dgb(0, 0.6f, 0.55f, 0.65f, 148, 8, 10, 6, 335, 5, 5, 8, 3.6f, 10);
    public static final Lazy LIZIZ;

    public static C2266421Dgb LIZ() {
        return (C2266421Dgb) LIZIZ.getValue();
    }

    static {
        new C2266421Dgb(1, 0.6f, 0.55f, 0.65f, 148, 8, 10, 6, 335, 5, 5, 8, 3.6f, 10);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(167));
    }
}
