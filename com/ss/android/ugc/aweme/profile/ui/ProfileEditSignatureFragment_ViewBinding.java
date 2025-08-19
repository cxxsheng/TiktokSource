package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes48.dex */
public class ProfileEditSignatureFragment_ViewBinding implements Unbinder {
    public ProfileEditSignatureFragment LIZ;

    @Override // butterknife.Unbinder
    public void unbind() {
        ProfileEditSignatureFragment profileEditSignatureFragment = this.LIZ;
        if (profileEditSignatureFragment != null) {
            this.LIZ = null;
            profileEditSignatureFragment.mSignatureInput = null;
            profileEditSignatureFragment.mSeparator = null;
            profileEditSignatureFragment.mLayoutContainer = null;
            profileEditSignatureFragment.mEnterpriseSupplementaryViewContainer = null;
            profileEditSignatureFragment.mEnterpriseSupplementarySwitchContainer = null;
            profileEditSignatureFragment.mEnterpriseSupplementarySwitch = null;
            profileEditSignatureFragment.mEnterpriseSupplementaryTip = null;
            profileEditSignatureFragment.mEnterpriseSupplementaryImagesView = null;
            profileEditSignatureFragment.mSignatureLengthHint = null;
            profileEditSignatureFragment.mSignatureLengthHintV2 = null;
            profileEditSignatureFragment.mDmtStatusView = null;
            profileEditSignatureFragment.mSignatureTitle = null;
            profileEditSignatureFragment.btnSaveSignatureV2 = null;
            profileEditSignatureFragment.mShareSignatureViewStub = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileEditSignatureFragment_ViewBinding(ProfileEditSignatureFragment profileEditSignatureFragment, View view) {
        this.LIZ = profileEditSignatureFragment;
        profileEditSignatureFragment.mSignatureInput = (DmtEditText) Utils.findOptionalViewAsType(view, R.id.hyc, "field 'mSignatureInput'", DmtEditText.class);
        profileEditSignatureFragment.mSeparator = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xtz);
        profileEditSignatureFragment.mLayoutContainer = (ConstraintLayout) Utils.findOptionalViewAsType(view, R.id.e14, "field 'mLayoutContainer'", ConstraintLayout.class);
        profileEditSignatureFragment.mEnterpriseSupplementaryViewContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hst);
        profileEditSignatureFragment.mEnterpriseSupplementarySwitchContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._19e_res_0x7f0ab751);
        profileEditSignatureFragment.mEnterpriseSupplementaryTitle = (TextView) Utils.findOptionalViewAsType(view, R.id._19g_res_0x7f0ab753, "field 'mEnterpriseSupplementaryTitle'", TextView.class);
        profileEditSignatureFragment.mEnterpriseSupplementarySwitch = (DmtSettingSwitch) Utils.findOptionalViewAsType(view, R.id._19d_res_0x7f0ab750, "field 'mEnterpriseSupplementarySwitch'", DmtSettingSwitch.class);
        profileEditSignatureFragment.mEnterpriseSupplementaryTip = (DmtTextView) Utils.findOptionalViewAsType(view, R.id._19f_res_0x7f0ab752, "field 'mEnterpriseSupplementaryTip'", DmtTextView.class);
        profileEditSignatureFragment.mEnterpriseSupplementaryImagesView = (NicknameSupplementaryView) Utils.findOptionalViewAsType(view, R.id.mx4, "field 'mEnterpriseSupplementaryImagesView'", NicknameSupplementaryView.class);
        profileEditSignatureFragment.mSignatureLengthHint = (TextView) Utils.findOptionalViewAsType(view, R.id._2___res_0x7f0abe13, "field 'mSignatureLengthHint'", TextView.class);
        profileEditSignatureFragment.mSignatureLengthHintV2 = (TextView) Utils.findOptionalViewAsType(view, R.id.zk9, "field 'mSignatureLengthHintV2'", TextView.class);
        profileEditSignatureFragment.mDmtStatusView = (DmtStatusView) Utils.findOptionalViewAsType(view, R.id.uje, "field 'mDmtStatusView'", DmtStatusView.class);
        profileEditSignatureFragment.mSignatureTitle = (TextView) Utils.findOptionalViewAsType(view, R.id.f_w_res_0x7f0a2cfb, "field 'mSignatureTitle'", TextView.class);
        profileEditSignatureFragment.btnSaveSignatureV2 = (TextView) Utils.findOptionalViewAsType(view, R.id.cng, "field 'btnSaveSignatureV2'", TextView.class);
        profileEditSignatureFragment.mShareSignatureViewStub = (ViewStub) Utils.findOptionalViewAsType(view, R.id.x54, "field 'mShareSignatureViewStub'", ViewStub.class);
    }
}
