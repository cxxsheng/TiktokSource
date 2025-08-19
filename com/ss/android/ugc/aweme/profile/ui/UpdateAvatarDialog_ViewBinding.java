package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;

/* loaded from: classes13.dex */
public class UpdateAvatarDialog_ViewBinding extends UpdateUserInfoDialog_ViewBinding {
    public UpdateAvatarDialog LIZIZ;

    @Override // com.ss.android.ugc.aweme.profile.ui.UpdateUserInfoDialog_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        UpdateAvatarDialog updateAvatarDialog = this.LIZIZ;
        if (updateAvatarDialog != null) {
            this.LIZIZ = null;
            updateAvatarDialog.mPolicyDes = null;
            updateAvatarDialog.mAvatarImageView = null;
            updateAvatarDialog.txtDisclaimer = null;
            updateAvatarDialog.ivDisclaimer = null;
            updateAvatarDialog.mVpExpandContainer = null;
            updateAvatarDialog.mAvatarContainer = null;
            updateAvatarDialog.mAvatarDecoration = null;
            updateAvatarDialog.mDecorationRecyclerView = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public UpdateAvatarDialog_ViewBinding(UpdateAvatarDialog updateAvatarDialog, View view) {
        super(updateAvatarDialog, view);
        this.LIZIZ = updateAvatarDialog;
        updateAvatarDialog.mPolicyDes = (TextView) Utils.findRequiredViewAsType(view, R.id.uar, "field 'mPolicyDes'", TextView.class);
        updateAvatarDialog.mAvatarImageView = (AvatarImageView) Utils.findRequiredViewAsType(view, R.id.uvh, "field 'mAvatarImageView'", AvatarImageView.class);
        updateAvatarDialog.txtDisclaimer = (TextView) Utils.findRequiredViewAsType(view, R.id.h2r, "field 'txtDisclaimer'", TextView.class);
        updateAvatarDialog.ivDisclaimer = (ImageView) Utils.findRequiredViewAsType(view, R.id.h2q, "field 'ivDisclaimer'", ImageView.class);
        updateAvatarDialog.mVpExpandContainer = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.h2p, "field 'mVpExpandContainer'", ViewGroup.class);
        updateAvatarDialog.mAvatarContainer = Utils.findRequiredView(view, R.id.avatar_container, "field 'mAvatarContainer'");
        updateAvatarDialog.mAvatarDecoration = (ImageView) Utils.findRequiredViewAsType(view, R.id.uvi, "field 'mAvatarDecoration'", ImageView.class);
        updateAvatarDialog.mDecorationRecyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.bdv, "field 'mDecorationRecyclerView'", RecyclerView.class);
    }
}
