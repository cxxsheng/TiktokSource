package com.ss.android.ugc.aweme.teen.common.settings;

import X.C966060b8b;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey(preciseExperiment = true, value = "teen_c2_recommend_exp")
/* loaded from: classes50.dex */
public final class TeenC2RecommendExp {
    public static final TeenC2RecommendExp INSTANCE = new TeenC2RecommendExp();

    @Group(isDefault = true, value = "线上对照")
    public static final C966060b8b LIZ = new C966060b8b(0, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(361));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(362));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(366));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(365));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(363));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(364));

    public final boolean getEnable() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public final int getGroup() {
        return ((Number) LJFF.getValue()).intValue();
    }

    public final int getGuideMaxDay() {
        return ((Number) LJI.getValue()).intValue();
    }

    public final boolean getLandingC2() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public final boolean getLandingFeed() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}
