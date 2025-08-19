package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.panel;

import X.AbstractC1017770cU0;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes17.dex */
public class AbsCellFeedFragmentPanel_ViewBinding implements Unbinder {
    public AbstractC1017770cU0 LIZ;

    @Override // butterknife.Unbinder
    public void unbind() {
        AbstractC1017770cU0 abstractC1017770cU0 = this.LIZ;
        if (abstractC1017770cU0 != null) {
            this.LIZ = null;
            abstractC1017770cU0.d = null;
            abstractC1017770cU0.e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public AbsCellFeedFragmentPanel_ViewBinding(AbstractC1017770cU0 abstractC1017770cU0, View view) {
        this.LIZ = abstractC1017770cU0;
        abstractC1017770cU0.d = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
        abstractC1017770cU0.e = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.cj, "field 'mListView'", RecyclerView.class);
    }
}
