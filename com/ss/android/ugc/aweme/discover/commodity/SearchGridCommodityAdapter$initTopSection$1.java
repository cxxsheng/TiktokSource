package com.ss.android.ugc.aweme.discover.commodity;

import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class SearchGridCommodityAdapter$initTopSection$1 extends FunctionReferenceImpl implements Function1<SearchAggregateCommodity, Integer> {
    public SearchGridCommodityAdapter$initTopSection$1(Object obj) {
        super(1, obj, SearchGridCommodityAdapter.class, "getCommodityItemViewType", "getCommodityItemViewType(Lcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(SearchAggregateCommodity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Integer.valueOf(((SearchGridCommodityAdapter) this.receiver).LLLZLL(p0));
    }
}
