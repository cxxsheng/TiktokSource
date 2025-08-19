package com.ss.android.ugc.aweme.shortvideo.experiment;

import X.C760120Tl1;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("recommend_cover_after_pre_publish")
/* loaded from: classes11.dex */
public final class RecommendCoverAfterPrePublishExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C760120Tl1 LIZ = new C760120Tl1(false, 1000, 60000, 8000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(434));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(436));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(435));

    public static C760120Tl1 LIZ() {
        return (C760120Tl1) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
