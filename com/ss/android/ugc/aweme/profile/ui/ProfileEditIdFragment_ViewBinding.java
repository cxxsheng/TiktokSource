package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes48.dex */
public class ProfileEditIdFragment_ViewBinding implements Unbinder {
    public ProfileEditIdFragment LIZ;
    public View LIZIZ;
    public View LIZJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ProfileEditIdFragment profileEditIdFragment = this.LIZ;
        if (profileEditIdFragment != null) {
            this.LIZ = null;
            profileEditIdFragment.mIdInput = null;
            profileEditIdFragment.mClearAllBtn = null;
            profileEditIdFragment.mCopyButton = null;
            profileEditIdFragment.mIdEditHintText = null;
            profileEditIdFragment.mIdEditLengthText = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileEditIdFragment_ViewBinding(final ProfileEditIdFragment profileEditIdFragment, View view) {
        this.LIZ = profileEditIdFragment;
        profileEditIdFragment.mIdInput = (EditText) Utils.findRequiredViewAsType(view, R.id.hxe, "field 'mIdInput'", EditText.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.mqw, "field 'mClearAllBtn' and method 'onClearInput'");
        profileEditIdFragment.mClearAllBtn = (ImageView) Utils.castView(viewFindRequiredView, R.id.mqw, "field 'mClearAllBtn'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.1HFk
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileEditIdFragment.onClearInput();
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.ezj, "field 'mCopyButton' and method 'copyId'");
        profileEditIdFragment.mCopyButton = (TextView) Utils.castView(viewFindRequiredView2, R.id.ezj, "field 'mCopyButton'", TextView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.1HFl
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileEditIdFragment.copyId();
            }
        });
        profileEditIdFragment.mIdEditHintText = (TextView) Utils.findRequiredViewAsType(view, R.id._2f__res_0x7f0ab904, "field 'mIdEditHintText'", TextView.class);
        profileEditIdFragment.mIdEditLengthText = (TextView) Utils.findRequiredViewAsType(view, R.id._2f__res_0x7f0ab905, "field 'mIdEditLengthText'", TextView.class);
        profileEditIdFragment.idTitle = (TextView) Utils.findOptionalViewAsType(view, R.id.f_w_res_0x7f0a2cfb, "field 'idTitle'", TextView.class);
    }
}
