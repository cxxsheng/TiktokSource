package com.ss.android.ugc.aweme.comment.ui;

import X.C1054910dRu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.internal.Utils;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes18.dex */
public class StyleOptCommentEditManagerViewBinding extends NormalCommentEditManager_ViewBinding {
    public C1054910dRu LIZIZ;

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        C1054910dRu c1054910dRu = this.LIZIZ;
        if (c1054910dRu != null) {
            this.LIZIZ = null;
            c1054910dRu.LJIILIIL = null;
            c1054910dRu.LJIILJJIL = null;
            c1054910dRu.LJIILL = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public StyleOptCommentEditManagerViewBinding(C1054910dRu c1054910dRu, View view) {
        super(c1054910dRu, view);
        this.LIZIZ = c1054910dRu;
        c1054910dRu.LJIILIIL = (ViewGroup) Utils.findOptionalViewAsType(view, R.id.d_s, "field 'commentContentContainer'", ConstraintLayout.class);
        c1054910dRu.LJIILJJIL = (ViewGroup) Utils.findOptionalViewAsType(view, R.id.d_i, "field 'commentActionContainer'", LinearLayout.class);
        Utils.findOptionalViewAsType(view, R.id.user_avatar, "field 'userAvatar'", SmartCircleImageView.class);
        c1054910dRu.LJIILL = (ViewGroup) Utils.findOptionalViewAsType(view, R.id.eby, "field 'publishContainer'", LinearLayout.class);
    }
}
