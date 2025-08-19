package com.ss.android.ugc.aweme.discover.panel;

import X.AbstractC1017850cU8;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes17.dex */
public class AbsSearchFragmentPanel_ViewBinding implements Unbinder {
    public AbstractC1017850cU8 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        AbstractC1017850cU8 abstractC1017850cU8 = this.LIZ;
        if (abstractC1017850cU8 != null) {
            this.LIZ = null;
            abstractC1017850cU8.e = null;
            abstractC1017850cU8.f = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public AbsSearchFragmentPanel_ViewBinding(AbstractC1017850cU8 abstractC1017850cU8, View view) {
        this.LIZ = abstractC1017850cU8;
        abstractC1017850cU8.e = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
        abstractC1017850cU8.f = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.cj, "field 'mListView'", RecyclerView.class);
    }
}
