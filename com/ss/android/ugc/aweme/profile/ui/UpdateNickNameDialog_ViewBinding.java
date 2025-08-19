package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.widget.TextView;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public class UpdateNickNameDialog_ViewBinding extends UpdateUserInfoDialog_ViewBinding {
    public UpdateNickNameDialog LIZIZ;

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        UpdateNickNameDialog updateNickNameDialog = this.LIZIZ;
        if (updateNickNameDialog != null) {
            this.LIZIZ = null;
            updateNickNameDialog.mPolicyDes = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public UpdateNickNameDialog_ViewBinding(UpdateNickNameDialog updateNickNameDialog, View view) {
        super(updateNickNameDialog, view);
        this.LIZIZ = updateNickNameDialog;
        updateNickNameDialog.mPolicyDes = (TextView) Utils.findRequiredViewAsType(view, R.id.uar, "field 'mPolicyDes'", TextView.class);
    }
}
