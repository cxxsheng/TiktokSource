package com.ss.android.ugc.aweme.discover.adapter;

import X.C1165750gKg;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes20.dex */
public class SearchHistoryItemViewHolder_ViewBinding implements Unbinder {
    public C1165750gKg LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1165750gKg c1165750gKg = this.LIZ;
        if (c1165750gKg != null) {
            this.LIZ = null;
            c1165750gKg.a = null;
            c1165750gKg.b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SearchHistoryItemViewHolder_ViewBinding(C1165750gKg c1165750gKg, View view) {
        this.LIZ = c1165750gKg;
        c1165750gKg.a = Utils.findRequiredView(view, R.id.j8__res_0x7f0a4559, "field 'mDeleteView'");
        c1165750gKg.b = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_content, "field 'mContentView'", TextView.class);
    }
}
