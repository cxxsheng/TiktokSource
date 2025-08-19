package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.C0ZHL;
import X.C874120YAt;
import X.C899380Z9x;
import X.C899390Z9y;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchCommentFilterViewHolder;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchCommentFilterCard extends SearchCommonCard<SearchMixFeed> {
    public final CachalotContext A;
    public C899390Z9y B;
    public final Lazy C;
    public final ViewGroup z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = ((RecyclerView.ViewHolder) this.C.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommentFilterCard(ViewGroup parent, CachalotContext cachalotContext) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.z = parent;
        this.A = cachalotContext;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 592));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        String str;
        Fragment fragment;
        SearchCommonMobParam searchCommonMobParam = (SearchCommonMobParam) this.A.LIZLLL(SearchCommonMobParam.class);
        if (searchCommonMobParam != null && (str = searchCommonMobParam.LIZ) != null) {
            if (this.B == null) {
                C0ZHL c0zhl = (C0ZHL) this.A.LIZLLL(C0ZHL.class);
                C899390Z9y c899390Z9y = null;
                if (c0zhl != null && (fragment = c0zhl.LIZIZ) != null) {
                    c899390Z9y = (C899390Z9y) ViewModelProviders.of(fragment).get(C899390Z9y.class);
                }
                this.B = c899390Z9y;
            }
            C899390Z9y c899390Z9y2 = this.B;
            if (c899390Z9y2 != null) {
                if (!Intrinsics.areEqual(c899390Z9y2.a, str)) {
                    c899390Z9y2.a = str;
                    c899390Z9y2.b = new C899380Z9x();
                }
                SearchCommentFilterViewHolder searchCommentFilterViewHolder = (SearchCommentFilterViewHolder) this.C.getValue();
                C899380Z9x c899380Z9x = c899390Z9y2.b;
                C874120YAt c874120YAtLJJLL = LJJLL();
                searchCommentFilterViewHolder.j = c899380Z9x;
                searchCommentFilterViewHolder.k = c874120YAtLJJLL;
                searchCommentFilterViewHolder.s2();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, Object obj) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindFinish(cachalotEvent, model, obj);
        LJJLIIJ().setBackgroundColor(0);
    }
}
