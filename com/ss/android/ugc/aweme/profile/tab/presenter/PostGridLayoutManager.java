package com.ss.android.ugc.aweme.profile.tab.presenter;

import X.C195000iH;
import X.C214900lU;
import X.C2184371AUe;
import X.InterfaceC2262711Dac;
import X.InterfaceC2263231DbS;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostGridLayoutManager extends WrapGridLayoutManager {
    public final RecyclerViewPresenter c;

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        RecyclerViewPresenter recyclerViewPresenter = this.c;
        if (recyclerViewPresenter.LIZ) {
            InterfaceC2263231DbS interfaceC2263231DbS = recyclerViewPresenter.LJFF;
            if (interfaceC2263231DbS != null) {
                interfaceC2263231DbS.LLJILJILJ();
                return;
            }
            return;
        }
        InterfaceC2262711Dac interfaceC2262711Dac = recyclerViewPresenter.LJ;
        if (interfaceC2262711Dac == null) {
            return;
        }
        interfaceC2262711Dac.LLJILJILJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostGridLayoutManager(RecyclerViewPresenter presenter, Context context) {
        super(context, 3, 0);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.c = presenter;
        if (C195000iH.LIZ) {
            setItemPrefetchEnabled(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        PostAwemeAdapter awemeAdapter;
        if (C214900lU.LIZ) {
            if (state == null) {
                return;
            }
            RecyclerViewPresenter recyclerViewPresenter = this.c;
            if (recyclerViewPresenter.LIZ) {
                InterfaceC2263231DbS interfaceC2263231DbS = recyclerViewPresenter.LJFF;
                if (interfaceC2263231DbS == null || (awemeAdapter = interfaceC2263231DbS.getAwemeAdapter()) == null) {
                    return;
                }
            } else {
                InterfaceC2262711Dac interfaceC2262711Dac = recyclerViewPresenter.LJ;
                if (interfaceC2262711Dac == null || (awemeAdapter = interfaceC2262711Dac.getAwemeAdapter()) == null) {
                    return;
                }
            }
            if (awemeAdapter.getItemCount() != state.getItemCount()) {
                RuntimeException runtimeExceptionLIZ = C2184371AUe.LIZ(awemeAdapter, state);
                awemeAdapter.notifyDataSetChanged();
                EnsureManager.ensureNotReachHere(runtimeExceptionLIZ, "PostGridLayoutManager");
                return;
            }
            super.collectAdjacentPrefetchPositions(i, i2, state, layoutPrefetchRegistry);
            return;
        }
        super.collectAdjacentPrefetchPositions(i, i2, state, layoutPrefetchRegistry);
    }
}
