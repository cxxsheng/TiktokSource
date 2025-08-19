package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.C1B63;
import X.C1B8J;
import X.C1BCQ;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RefreshUseCacheComponent extends C1B8J {
    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJII(new C1BCQ() { // from class: X.1B6D
                @Override // X.C1BCQ
                public final void LIZ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void LIZIZ(C2ItemViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void LIZJ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    this.LIZ.LJIILIIL().vl0().TC(Math.max(vh.getAdapterPosition() + 1, C0G0D.LJI(Integer.valueOf(this.LIZ.LJIILIIL().vl0().r20()))));
                }
            });
        }
    }
}
