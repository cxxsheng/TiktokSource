package com.ss.android.ugc.aweme.lvideo.ab;

import X.C2387909He;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("theater_more_card_config")
/* loaded from: classes45.dex */
public final class TheaterRecommendLayoutStyleExperiment {
    public static final TheaterRecommendLayoutStyleExperiment LIZ = new TheaterRecommendLayoutStyleExperiment();

    @Group(isDefault = true, value = "对照组-单列可播大卡")
    public static final C2387909He LIZIZ = new C2387909He(false, true, 8, 16, 2, false, 20);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(721));

    public static C2387909He LIZ() {
        return (C2387909He) LIZJ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) TheaterRecommendLayoutJXDefaultExperiment.LIZ.getValue()).booleanValue();
    }
}
