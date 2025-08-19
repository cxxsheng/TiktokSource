package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity;

import X.C19923512qc;
import X.C19923712qe;
import X.C19924012qh;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class q extends RecyclerView.ItemDecoration {
    public final /* synthetic */ MiniAppLandingPageActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public q(MiniAppLandingPageActivity miniAppLandingPageActivity, int i, int i2) {
        this.a = miniAppLandingPageActivity;
        this.b = i;
        this.c = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        C19923712qe c19923712qeLIZIZ;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        C19923512qc c19923512qc = this.a.s;
        if (c19923512qc != null) {
            c19923712qeLIZIZ = c19923512qc.LIZIZ(childAdapterPosition);
        } else {
            c19923712qeLIZIZ = null;
        }
        if (c19923712qeLIZIZ instanceof C19924012qh) {
            int i = ((C19924012qh) c19923712qeLIZIZ).LIZIZ;
            if (i % 2 == 0) {
                outRect.left = this.b;
            } else {
                outRect.left = this.c;
                outRect.right = this.b;
            }
            if (i > 1) {
                outRect.top = this.c;
            }
        }
    }
}
