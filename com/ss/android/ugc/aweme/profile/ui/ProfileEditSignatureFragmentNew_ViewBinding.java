package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.view.ViewStub;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes48.dex */
public class ProfileEditSignatureFragmentNew_ViewBinding extends ProfileEditSignatureFragment_ViewBinding {
    public ProfileEditSignatureFragmentNew LIZIZ;

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew = this.LIZIZ;
        if (profileEditSignatureFragmentNew != null) {
            this.LIZIZ = null;
            profileEditSignatureFragmentNew.mMentionViewStub = null;
            profileEditSignatureFragmentNew.mExpandViewStub = null;
            profileEditSignatureFragmentNew.mRelationTagsViewStub = null;
            profileEditSignatureFragmentNew.mShareSignatureViewStub = null;
            profileEditSignatureFragmentNew.mChallengeViewStub = null;
            profileEditSignatureFragmentNew.mLayoutContainer = null;
            profileEditSignatureFragmentNew.mScrollView = null;
            profileEditSignatureFragmentNew.svSpareArea = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileEditSignatureFragmentNew_ViewBinding(ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew, View view) {
        super(profileEditSignatureFragmentNew, view);
        this.LIZIZ = profileEditSignatureFragmentNew;
        profileEditSignatureFragmentNew.mMentionViewStub = (ViewStub) Utils.findOptionalViewAsType(view, R.id.qqv, "field 'mMentionViewStub'", ViewStub.class);
        profileEditSignatureFragmentNew.mExpandViewStub = (ViewStub) Utils.findOptionalViewAsType(view, R.id.h2z, "field 'mExpandViewStub'", ViewStub.class);
        profileEditSignatureFragmentNew.mRelationTagsViewStub = (ViewStub) Utils.findOptionalViewAsType(view, R.id.vxk, "field 'mRelationTagsViewStub'", ViewStub.class);
        profileEditSignatureFragmentNew.mShareSignatureViewStub = (ViewStub) Utils.findOptionalViewAsType(view, R.id.x54, "field 'mShareSignatureViewStub'", ViewStub.class);
        profileEditSignatureFragmentNew.mChallengeViewStub = (ViewStub) Utils.findOptionalViewAsType(view, R.id.dam, "field 'mChallengeViewStub'", ViewStub.class);
        profileEditSignatureFragmentNew.mLayoutContainer = (ConstraintLayout) Utils.findOptionalViewAsType(view, R.id.e14, "field 'mLayoutContainer'", ConstraintLayout.class);
        profileEditSignatureFragmentNew.mScrollView = (ScrollView) Utils.findOptionalViewAsType(view, R.id.zk8, "field 'mScrollView'", ScrollView.class);
        profileEditSignatureFragmentNew.svSpareArea = (View) Utils.findOptionalViewAsType(view, R.id.zk__res_0x7f0aa6df, "field 'svSpareArea'", View.class);
    }
}
