package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public class UpdateUserInfoDialog_ViewBinding implements Unbinder {
    public UpdateUserInfoDialog LIZ;

    @Override // butterknife.Unbinder
    public void unbind() {
        UpdateUserInfoDialog updateUserInfoDialog = this.LIZ;
        if (updateUserInfoDialog != null) {
            this.LIZ = null;
            updateUserInfoDialog.mNickNameEditText = null;
            updateUserInfoDialog.mConfirmUpdate = null;
            updateUserInfoDialog.mClose = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public UpdateUserInfoDialog_ViewBinding(UpdateUserInfoDialog updateUserInfoDialog, View view) {
        this.LIZ = updateUserInfoDialog;
        updateUserInfoDialog.mNickNameEditText = (EditText) Utils.findRequiredViewAsType(view, R.id.r_6_res_0x7f0a787a, "field 'mNickNameEditText'", EditText.class);
        updateUserInfoDialog.mConfirmUpdate = (TextView) Utils.findRequiredViewAsType(view, R.id.ewr, "field 'mConfirmUpdate'", TextView.class);
        updateUserInfoDialog.mClose = (ImageView) Utils.findRequiredViewAsType(view, R.id.dym, "field 'mClose'", ImageView.class);
    }
}
