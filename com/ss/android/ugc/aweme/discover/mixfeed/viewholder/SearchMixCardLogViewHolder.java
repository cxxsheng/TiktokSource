package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C0Y1F;
import X.C1184410gom;
import X.C883510YeY;
import android.view.View;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMixCardLogViewHolder extends AbsSearchViewHolder {
    public static final /* synthetic */ int j = 0;
    public SearchMixFeed h;
    public final Lazy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMixCardLogViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 412));
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        if (SearchItemParamsWeakMapRemoveOpt.LIZ()) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1184410gom.LIZJ(itemView);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        boolean zLIZIZ;
        SearchCardUiInfo cardUiInfo;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        Intrinsics.checkNotNullParameter(v, "v");
        MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) this.i.getValue();
        if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null && value.LIZ == 2) {
            zLIZIZ = true;
        } else {
            zLIZIZ = false;
        }
        if (SearchMultiColumnOptV1.LIZ()) {
            SearchMixFeed searchMixFeed = this.h;
            if (searchMixFeed != null) {
                cardUiInfo = searchMixFeed.getCardUiInfo();
            } else {
                cardUiInfo = null;
            }
            zLIZIZ = C0Y1F.LIZIZ(cardUiInfo);
        }
        if (zLIZIZ) {
            return;
        }
        super.onViewAttachedToWindow(v);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1184410gom.LIZIZ(itemView, LJJJIL());
    }
}
