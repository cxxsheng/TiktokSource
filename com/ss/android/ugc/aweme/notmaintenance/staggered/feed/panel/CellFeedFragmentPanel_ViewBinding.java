package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.panel;

import X.AbstractC1017750cTy;
import android.view.View;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;

/* loaded from: classes17.dex */
public class CellFeedFragmentPanel_ViewBinding extends AbsCellFeedFragmentPanel_ViewBinding {
    public AbstractC1017750cTy LIZIZ;

    @Override // com.ss.android.ugc.aweme.notmaintenance.staggered.feed.panel.AbsCellFeedFragmentPanel_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        AbstractC1017750cTy abstractC1017750cTy = this.LIZIZ;
        if (abstractC1017750cTy != null) {
            this.LIZIZ = null;
            abstractC1017750cTy.j = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public CellFeedFragmentPanel_ViewBinding(AbstractC1017750cTy abstractC1017750cTy, View view) {
        super(abstractC1017750cTy, view);
        this.LIZIZ = abstractC1017750cTy;
        abstractC1017750cTy.j = (FeedSwipeRefreshLayout) Utils.findRequiredViewAsType(view, R.id.s73, "field 'mRefreshLayout'", FeedSwipeRefreshLayout.class);
    }
}
