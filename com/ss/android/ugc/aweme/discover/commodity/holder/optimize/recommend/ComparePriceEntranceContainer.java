package com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ComparePriceEntranceContainer {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final Integer LIZJ;
    public final Lazy LIZLLL;

    public final ComparePriceEntranceContainerLayout LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ComparePriceEntranceContainerLayout) value;
    }

    public final void LIZ(SearchAggregateCommodity searchAggregateCommodity, boolean z) {
        Commodity commodity;
        ProductRecommendInfo recommendInfo;
        ShopInfo comparePriceInfo;
        Commodity commodity2;
        ProductRecommendInfo singleRecommendInfo;
        ShopInfo comparePriceInfo2;
        LIZIZ().setVisibility(8);
        LIZIZ().setUiMode(this.LIZJ);
        if (z) {
            if (searchAggregateCommodity != null && (commodity2 = searchAggregateCommodity.getCommodity()) != null && (singleRecommendInfo = commodity2.getSingleRecommendInfo()) != null && (comparePriceInfo2 = singleRecommendInfo.getComparePriceInfo()) != null) {
                LIZIZ().setVisibility(0);
                LIZIZ().LIZ(comparePriceInfo2, this.LIZIZ);
                return;
            }
            return;
        }
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (recommendInfo = commodity.getRecommendInfo()) == null || (comparePriceInfo = recommendInfo.getComparePriceInfo()) == null) {
            return;
        }
        LIZIZ().setVisibility(0);
        LIZIZ().LIZ(comparePriceInfo, this.LIZIZ);
    }

    public ComparePriceEntranceContainer(ViewGroup container, RecommendListener listener, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = container;
        this.LIZIZ = listener;
        this.LIZJ = num;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 263));
    }
}
