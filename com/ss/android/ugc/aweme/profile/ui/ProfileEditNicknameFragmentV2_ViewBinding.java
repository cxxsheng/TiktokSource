package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes48.dex */
public class ProfileEditNicknameFragmentV2_ViewBinding implements Unbinder {
    public ProfileEditNicknameFragmentV2 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ProfileEditNicknameFragmentV2 profileEditNicknameFragmentV2 = this.LIZ;
        if (profileEditNicknameFragmentV2 != null) {
            this.LIZ = null;
            profileEditNicknameFragmentV2.topToastBackground = null;
            profileEditNicknameFragmentV2.profileNotice = null;
            profileEditNicknameFragmentV2.profileNoticeText = null;
            profileEditNicknameFragmentV2.duxLineInputView = null;
            profileEditNicknameFragmentV2.tvEenterpriseTip = null;
            profileEditNicknameFragmentV2.tvEnterprisePicNumTip = null;
            profileEditNicknameFragmentV2.ivSupplementary = null;
            profileEditNicknameFragmentV2.nicknameListInput = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileEditNicknameFragmentV2_ViewBinding(ProfileEditNicknameFragmentV2 profileEditNicknameFragmentV2, View view) {
        this.LIZ = profileEditNicknameFragmentV2;
        profileEditNicknameFragmentV2.topToastBackground = Utils.findRequiredView(view, R.id._01n_res_0x7f0aafd3, "field 'topToastBackground'");
        profileEditNicknameFragmentV2.profileNotice = (ImageView) Utils.findRequiredViewAsType(view, R.id.uz__res_0x7f0a89a5, "field 'profileNotice'", ImageView.class);
        profileEditNicknameFragmentV2.profileNoticeText = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.uz__res_0x7f0a89a6, "field 'profileNoticeText'", DmtTextView.class);
        profileEditNicknameFragmentV2.duxLineInputView = (DuxLineInputView) Utils.findRequiredViewAsType(view, R.id.gor, "field 'duxLineInputView'", DuxLineInputView.class);
        profileEditNicknameFragmentV2.tvEenterpriseTip = (TextView) Utils.findRequiredViewAsType(view, R.id._19i_res_0x7f0ab755, "field 'tvEenterpriseTip'", TextView.class);
        profileEditNicknameFragmentV2.tvEnterprisePicNumTip = (TextView) Utils.findRequiredViewAsType(view, R.id._2v__res_0x7f0abb8d, "field 'tvEnterprisePicNumTip'", TextView.class);
        profileEditNicknameFragmentV2.ivSupplementary = (NicknameSupplementaryView) Utils.findRequiredViewAsType(view, R.id.nm9, "field 'ivSupplementary'", NicknameSupplementaryView.class);
        profileEditNicknameFragmentV2.nicknameListInput = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.r_8_res_0x7f0a787c, "field 'nicknameListInput'", RecyclerView.class);
    }
}
