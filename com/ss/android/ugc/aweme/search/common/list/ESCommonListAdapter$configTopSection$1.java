package com.ss.android.ugc.aweme.search.common.list;

import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public final /* synthetic */ class ESCommonListAdapter$configTopSection$1 extends FunctionReferenceImpl implements Function1<SearchAggregateCommodity, Integer> {
    public ESCommonListAdapter$configTopSection$1(Object obj) {
        super(1, obj, ESCommonListAdapter.class, "getCommodityItemViewType", "getCommodityItemViewType(Lcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(SearchAggregateCommodity searchAggregateCommodity) {
        return Integer.valueOf(((ESCommonListAdapter) this.receiver).LLLZI(searchAggregateCommodity));
    }
}
