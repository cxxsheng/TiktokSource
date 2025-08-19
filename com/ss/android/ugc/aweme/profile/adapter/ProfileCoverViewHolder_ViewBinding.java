package com.ss.android.ugc.aweme.profile.adapter;

import X.C1032720cs7;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;

/* loaded from: classes18.dex */
public class ProfileCoverViewHolder_ViewBinding implements Unbinder {
    public C1032720cs7 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1032720cs7 c1032720cs7 = this.LIZ;
        if (c1032720cs7 != null) {
            this.LIZ = null;
            c1032720cs7.a = null;
            c1032720cs7.b = null;
            c1032720cs7.c = null;
            c1032720cs7.d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileCoverViewHolder_ViewBinding(C1032720cs7 c1032720cs7, View view) {
        this.LIZ = c1032720cs7;
        c1032720cs7.a = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.b3, "field 'mCoverImage'", RemoteImageView.class);
        c1032720cs7.b = Utils.findRequiredView(view, R.id.i6r, "field 'mSelectBtn'");
        c1032720cs7.c = (TextView) Utils.findRequiredViewAsType(view, R.id._3h2_res_0x7f0abf9a, "field 'mUnselectedText'", TextView.class);
        c1032720cs7.d = (ImageView) Utils.findRequiredViewAsType(view, R.id.kbx, "field 'mSelectedImage'", ImageView.class);
    }
}
