package com.ss.android.ugc.aweme.legacy.discover.adapter;

import X.C1320860kMr;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes22.dex */
public class HotSearchImageViewHolder_ViewBinding implements Unbinder {
    public C1320860kMr LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1320860kMr c1320860kMr = this.LIZ;
        if (c1320860kMr != null) {
            this.LIZ = null;
            c1320860kMr.a = null;
            c1320860kMr.b = null;
            c1320860kMr.c = null;
            c1320860kMr.d = null;
            c1320860kMr.e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public HotSearchImageViewHolder_ViewBinding(C1320860kMr c1320860kMr, View view) {
        this.LIZ = c1320860kMr;
        c1320860kMr.a = Utils.findRequiredView(view, R.id.pu8, "field 'mHotSearchBoardView'");
        c1320860kMr.b = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.wn_, "field 'mHotSearchCardView'", RecyclerView.class);
        c1320860kMr.c = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.tv_title, "field 'mTitle'", DmtTextView.class);
        c1320860kMr.d = (DmtTextView) Utils.findRequiredViewAsType(view, R.id._2fu_res_0x7f0ab8f3, "field 'mViewMoreTextView'", DmtTextView.class);
        c1320860kMr.e = (ImageView) Utils.findRequiredViewAsType(view, R.id.mf9, "field 'ivMore'", ImageView.class);
    }
}
