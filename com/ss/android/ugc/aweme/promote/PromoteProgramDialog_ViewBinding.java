package com.ss.android.ugc.aweme.promote;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public class PromoteProgramDialog_ViewBinding implements Unbinder {
    public PromoteProgramDialog LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        PromoteProgramDialog promoteProgramDialog = this.LIZ;
        if (promoteProgramDialog != null) {
            this.LIZ = null;
            promoteProgramDialog.mTvTitle = null;
            promoteProgramDialog.mTvMsg = null;
            promoteProgramDialog.mTvProtocol = null;
            promoteProgramDialog.mBtnJoin = null;
            promoteProgramDialog.mBtnNext = null;
            promoteProgramDialog.mRootView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public PromoteProgramDialog_ViewBinding(PromoteProgramDialog promoteProgramDialog, View view) {
        this.LIZ = promoteProgramDialog;
        promoteProgramDialog.mTvTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_title, "field 'mTvTitle'", TextView.class);
        promoteProgramDialog.mTvMsg = (TextView) Utils.findRequiredViewAsType(view, R.id.wx__res_0x7f0a95ee, "field 'mTvMsg'", TextView.class);
        promoteProgramDialog.mTvProtocol = (TextView) Utils.findRequiredViewAsType(view, R.id.yfp, "field 'mTvProtocol'", TextView.class);
        promoteProgramDialog.mBtnJoin = Utils.findRequiredView(view, R.id.cjm, "field 'mBtnJoin'");
        promoteProgramDialog.mBtnNext = Utils.findRequiredView(view, R.id.cla, "field 'mBtnNext'");
        promoteProgramDialog.mRootView = Utils.findRequiredView(view, R.id.root, "field 'mRootView'");
    }
}
