package com.ss.android.ugc.aweme.legacy.discover.adapter;

import X.C1320830kMo;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.widget.HotSearchTitleTextView;

/* loaded from: classes22.dex */
public class HotSearchImageItemNewViewHolder_ViewBinding implements Unbinder {
    public C1320830kMo LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1320830kMo c1320830kMo = this.LIZ;
        if (c1320830kMo != null) {
            this.LIZ = null;
            c1320830kMo.a = null;
            c1320830kMo.b = null;
            c1320830kMo.c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public HotSearchImageItemNewViewHolder_ViewBinding(C1320830kMo c1320830kMo, View view) {
        this.LIZ = c1320830kMo;
        c1320830kMo.a = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.b3, "field 'mImageView'", RemoteImageView.class);
        c1320830kMo.b = Utils.findRequiredView(view, R.id.ytn, "field 'mMaskView'");
        c1320830kMo.c = (HotSearchTitleTextView) Utils.findRequiredViewAsType(view, R.id.tv_title, "field 'mTitleView'", HotSearchTitleTextView.class);
    }
}
