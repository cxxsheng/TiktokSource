package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C20732915xs;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;

/* loaded from: classes38.dex */
public class FansCardViewHolder_ViewBinding implements Unbinder {
    public C20732915xs LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C20732915xs c20732915xs = this.LIZ;
        if (c20732915xs != null) {
            this.LIZ = null;
            c20732915xs.a = null;
            c20732915xs.b = null;
            c20732915xs.c = null;
            c20732915xs.d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FansCardViewHolder_ViewBinding(C20732915xs c20732915xs, View view) {
        this.LIZ = c20732915xs;
        c20732915xs.a = (TextView) Utils.findRequiredViewAsType(view, R.id.h___res_0x7f0a396d, "field 'txtFansCount'", TextView.class);
        c20732915xs.b = (CircleImageView) Utils.findRequiredViewAsType(view, R.id.h_1_res_0x7f0a3989, "field 'ivFansPlatform'", CircleImageView.class);
        c20732915xs.c = (TextView) Utils.findRequiredViewAsType(view, R.id.thi, "field 'txtPlatform'", TextView.class);
        c20732915xs.d = (ImageView) Utils.findRequiredViewAsType(view, R.id.fyi, "field 'ivDetailFans'", ImageView.class);
    }
}
