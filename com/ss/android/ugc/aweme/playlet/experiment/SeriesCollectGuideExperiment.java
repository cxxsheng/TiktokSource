package com.ss.android.ugc.aweme.playlet.experiment;

import X.C1698320uBf;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("series_collection_strategy")
/* loaded from: classes28.dex */
public final class SeriesCollectGuideExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C1698320uBf LIZ = new C1698320uBf(0, 5, 0, 20, 30, 2, 3, 7);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(731));

    public static C1698320uBf LIZ() {
        return (C1698320uBf) LIZIZ.getValue();
    }
}
