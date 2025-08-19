package com.ss.android.ugc.aweme.discover.adapter;

import X.C1166080gLD;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes20.dex */
public class SearchHistoryLastItemHolder_ViewBinding implements Unbinder {
    public C1166080gLD LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1166080gLD c1166080gLD = this.LIZ;
        if (c1166080gLD != null) {
            this.LIZ = null;
            c1166080gLD.c = null;
            c1166080gLD.d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SearchHistoryLastItemHolder_ViewBinding(C1166080gLD c1166080gLD, View view) {
        this.LIZ = c1166080gLD;
        c1166080gLD.c = (DmtTextView) Utils.findRequiredViewAsType(view, R.id._28y_res_0x7f0abd8e, "field 'mTipView'", DmtTextView.class);
        c1166080gLD.d = Utils.findRequiredView(view, R.id._4nf_res_0x7f0ac6c6, "field 'mLineView'");
    }
}
