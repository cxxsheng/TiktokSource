package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;

/* loaded from: classes36.dex */
public final class j extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ MiniAppLandingPageMoreFragment LIZ;

    public j(MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment) {
        this.LIZ = miniAppLandingPageMoreFragment;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        Integer numValueOf;
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.LIZ.g;
        if (loadMoreAdapter != null && (numValueOf = Integer.valueOf(loadMoreAdapter.getItemViewType(i))) != null && numValueOf.intValue() == 0) {
            return 1;
        }
        return 4;
    }
}
