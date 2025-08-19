package com.ss.android.ugc.aweme.comment.ui;

import X.C1054890dRs;
import android.view.View;
import android.widget.LinearLayout;
import butterknife.internal.Utils;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;

/* loaded from: classes18.dex */
public final class RewardCommentEditManager_ViewBinding extends NormalCommentEditManager_ViewBinding {
    public C1054890dRs LIZIZ;

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        C1054890dRs c1054890dRs = this.LIZIZ;
        if (c1054890dRs != null) {
            this.LIZIZ = null;
            c1054890dRs.LJIILIIL = null;
            c1054890dRs.LJIILJJIL = null;
            c1054890dRs.LJIILL = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public RewardCommentEditManager_ViewBinding(C1054890dRs c1054890dRs, View view) {
        super(c1054890dRs, view);
        this.LIZIZ = c1054890dRs;
        c1054890dRs.LJIILIIL = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.d_4_res_0x7f0a1ff2, "field 'mBtnReward'", LinearLayout.class);
        Utils.findOptionalViewAsType(view, R.id.een, "field 'mTvReward'", DuxTextView.class);
        c1054890dRs.LJIILJJIL = (FadeImageView) Utils.findOptionalViewAsType(view, R.id.d___res_0x7f0a2072, "field 'mIvReward'", FadeImageView.class);
        c1054890dRs.LJIILL = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.d_i, "field 'mCommentControl'", LinearLayout.class);
    }
}
