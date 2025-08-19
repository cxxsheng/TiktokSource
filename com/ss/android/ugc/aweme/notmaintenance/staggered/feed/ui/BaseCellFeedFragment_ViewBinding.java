package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui;

import X.AbstractC1012880cM7;
import android.view.View;
import android.view.ViewGroup;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;

/* loaded from: classes17.dex */
public class BaseCellFeedFragment_ViewBinding implements Unbinder {
    public AbstractC1012880cM7 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        AbstractC1012880cM7 abstractC1012880cM7 = this.LIZ;
        if (abstractC1012880cM7 != null) {
            this.LIZ = null;
            abstractC1012880cM7.f2799m = null;
            abstractC1012880cM7.n = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public BaseCellFeedFragment_ViewBinding(AbstractC1012880cM7 abstractC1012880cM7, View view) {
        this.LIZ = abstractC1012880cM7;
        abstractC1012880cM7.l = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.i53, "field 'mFlRootContanier'", ViewGroup.class);
        abstractC1012880cM7.f2799m = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
        abstractC1012880cM7.n = (DoubleBallSwipeRefreshLayout) Utils.findRequiredViewAsType(view, R.id.s73, "field 'mRefreshLayout'", DoubleBallSwipeRefreshLayout.class);
    }
}
