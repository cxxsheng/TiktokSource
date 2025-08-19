package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait;

import X.C1IJX;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

/* loaded from: classes49.dex */
public final class DiamondUserPortraitStrategy {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"life_order", "collection"});
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"delivery", "food", "entertainment", "scenic", "beauty", "kids", "hotel", "sports", "shopping"});
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(320));

    public final C1IJX LIZ() {
        return (C1IJX) this.LIZ.getValue();
    }
}
