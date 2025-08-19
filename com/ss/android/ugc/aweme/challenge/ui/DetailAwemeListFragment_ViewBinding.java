package com.ss.android.ugc.aweme.challenge.ui;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes22.dex */
public class DetailAwemeListFragment_ViewBinding implements Unbinder {
    public DetailAwemeListFragment LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        DetailAwemeListFragment detailAwemeListFragment = this.LIZ;
        if (detailAwemeListFragment != null) {
            this.LIZ = null;
            detailAwemeListFragment.o = null;
            detailAwemeListFragment.p = null;
            detailAwemeListFragment.q = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public DetailAwemeListFragment_ViewBinding(DetailAwemeListFragment detailAwemeListFragment, View view) {
        this.LIZ = detailAwemeListFragment;
        detailAwemeListFragment.o = (RecyclerView) Utils.findOptionalViewAsType(view, R.id.ihw, "field 'mListView'", RecyclerView.class);
        detailAwemeListFragment.p = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
        detailAwemeListFragment.q = (FrameLayout) Utils.findOptionalViewAsType(view, R.id.y1o, "field 'mStatusViewContainer'", FrameLayout.class);
    }
}
