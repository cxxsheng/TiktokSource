package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1225960htn;
import X.C1B63;
import X.C1B8J;
import X.C1BCQ;
import X.C2205261BCn;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SugUploadComponent extends C1B8J {
    public final C2205261BCn b = new C1BCQ() { // from class: X.1BCn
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
            C2ItemViewHolder c2ItemViewHolder;
            C1B9D c1b9d;
            Aweme aweme;
            String aid;
            Intrinsics.checkNotNullParameter(vh, "vh");
            if ((vh instanceof C2ItemViewHolder) && (c2ItemViewHolder = (C2ItemViewHolder) vh) != null) {
                C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null && aweme.getAwemeType() != 101 && (aid = aweme.getAid()) != null) {
                    ((C1225960htn) C2GlobalVariable.LJFF.getValue()).LIZ(new AfterFeedExtra.SugSource(aid, Long.valueOf(System.currentTimeMillis())));
                }
            }
        }
    };

    @Override // X.C1B8J
    public final void onDestroy() {
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LIZIZ(this.b);
        }
        ((C1225960htn) C2GlobalVariable.LJFF.getValue()).LIZ.evictAll();
        C2GlobalVariable.LJI = null;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJII(this.b);
        }
    }
}
