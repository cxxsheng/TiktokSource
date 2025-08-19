package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes48.dex */
public class ProfileEditNicknameFragment_ViewBinding implements Unbinder {
    public ProfileEditNicknameFragment LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ProfileEditNicknameFragment profileEditNicknameFragment = this.LIZ;
        if (profileEditNicknameFragment != null) {
            this.LIZ = null;
            profileEditNicknameFragment.topToastBackground = null;
            profileEditNicknameFragment.profileNotice = null;
            profileEditNicknameFragment.profileNoticeText = null;
            profileEditNicknameFragment.mNicknameInput = null;
            profileEditNicknameFragment.mClearAllBtn = null;
            profileEditNicknameFragment.lineView = null;
            profileEditNicknameFragment.mNicknameLengthHint = null;
            profileEditNicknameFragment.tvEenterpriseTip = null;
            profileEditNicknameFragment.tvEnterprisePicNumTip = null;
            profileEditNicknameFragment.ivSupplementary = null;
            profileEditNicknameFragment.mSignatureLimitHint = null;
            profileEditNicknameFragment.nicknameListInput = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileEditNicknameFragment_ViewBinding(final ProfileEditNicknameFragment profileEditNicknameFragment, View view) {
        this.LIZ = profileEditNicknameFragment;
        profileEditNicknameFragment.topToastBackground = Utils.findRequiredView(view, R.id._01n_res_0x7f0aafd3, "field 'topToastBackground'");
        profileEditNicknameFragment.profileNotice = (ImageView) Utils.findRequiredViewAsType(view, R.id.uz__res_0x7f0a89a5, "field 'profileNotice'", ImageView.class);
        profileEditNicknameFragment.profileNoticeText = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.uz__res_0x7f0a89a6, "field 'profileNoticeText'", DmtTextView.class);
        profileEditNicknameFragment.mNicknameInput = (EditText) Utils.findRequiredViewAsType(view, R.id.hxv, "field 'mNicknameInput'", EditText.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.mqw, "field 'mClearAllBtn' and method 'onClearInput'");
        profileEditNicknameFragment.mClearAllBtn = (ImageView) Utils.castView(viewFindRequiredView, R.id.mqw, "field 'mClearAllBtn'", ImageView.class);
        profileEditNicknameFragment.nickNameProtectSection = Utils.findRequiredView(view, R.id.r_2_res_0x7f0a7876, "field nickNameProtectSection");
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.1HFm
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileEditNicknameFragment.onClearInput();
            }
        });
        profileEditNicknameFragment.lineView = Utils.findRequiredView(view, R.id.zl4, "field 'lineView'");
        profileEditNicknameFragment.mNicknameLengthHint = (TextView) Utils.findRequiredViewAsType(view, R.id._2___res_0x7f0abe13, "field 'mNicknameLengthHint'", TextView.class);
        profileEditNicknameFragment.tvEenterpriseTip = (TextView) Utils.findRequiredViewAsType(view, R.id._19i_res_0x7f0ab755, "field 'tvEenterpriseTip'", TextView.class);
        profileEditNicknameFragment.tvEnterprisePicNumTip = (TextView) Utils.findRequiredViewAsType(view, R.id._2v__res_0x7f0abb8d, "field 'tvEnterprisePicNumTip'", TextView.class);
        profileEditNicknameFragment.ivSupplementary = (NicknameSupplementaryView) Utils.findRequiredViewAsType(view, R.id.nm9, "field 'ivSupplementary'", NicknameSupplementaryView.class);
        profileEditNicknameFragment.mSignatureLimitHint = (TextView) Utils.findRequiredViewAsType(view, R.id._2___res_0x7f0abe14, "field 'mSignatureLimitHint'", TextView.class);
        profileEditNicknameFragment.nicknameListInput = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.r_8_res_0x7f0a787c, "field 'nicknameListInput'", RecyclerView.class);
        profileEditNicknameFragment.nicknameTitle = (TextView) Utils.findOptionalViewAsType(view, R.id.f_w_res_0x7f0a2cfb, "field 'nicknameTitle'", TextView.class);
    }
}
