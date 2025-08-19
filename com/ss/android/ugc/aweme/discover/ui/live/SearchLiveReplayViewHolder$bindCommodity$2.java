package com.ss.android.ugc.aweme.discover.ui.live;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class SearchLiveReplayViewHolder$bindCommodity$2 extends FunctionReferenceImpl implements Function3<Integer, SearchCommodityAwemeExtra, View, Unit> {
    public SearchLiveReplayViewHolder$bindCommodity$2(Object obj) {
        super(3, obj, SearchLiveReplayViewHolder.class, "bindBST", "bindBST(ILcom/ss/android/ugc/aweme/discover/model/SearchCommodityAwemeExtra;Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, SearchCommodityAwemeExtra searchCommodityAwemeExtra, View view) {
        invoke(num.intValue(), searchCommodityAwemeExtra, view);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, SearchCommodityAwemeExtra searchCommodityAwemeExtra, View p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((SearchLiveReplayViewHolder) this.receiver).z2(searchCommodityAwemeExtra, p2);
    }
}
