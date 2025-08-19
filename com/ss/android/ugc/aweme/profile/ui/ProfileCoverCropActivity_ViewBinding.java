package com.ss.android.ugc.aweme.profile.ui;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView;
import com.ss.android.ugc.aweme.profile.ui.widget.SwitchModeFrameLayout;

/* loaded from: classes5.dex */
public class ProfileCoverCropActivity_ViewBinding implements Unbinder {
    public ProfileCoverCropActivity LIZ;
    public View LIZIZ;
    public View LIZJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ProfileCoverCropActivity profileCoverCropActivity = this.LIZ;
        if (profileCoverCropActivity != null) {
            this.LIZ = null;
            profileCoverCropActivity.a = null;
            profileCoverCropActivity.b = null;
            profileCoverCropActivity.c = null;
            profileCoverCropActivity.d = null;
            profileCoverCropActivity.e = null;
            profileCoverCropActivity.f = null;
            profileCoverCropActivity.g = null;
            profileCoverCropActivity.h = null;
            profileCoverCropActivity.i = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProfileCoverCropActivity_ViewBinding(final ProfileCoverCropActivity profileCoverCropActivity, View view) {
        this.LIZ = profileCoverCropActivity;
        profileCoverCropActivity.a = Utils.findRequiredView(view, R.id.title_bar, "field 'mTitleBar'");
        profileCoverCropActivity.b = (SwitchModeFrameLayout) Utils.findRequiredViewAsType(view, R.id.ffm, "field 'mCropContainer'", SwitchModeFrameLayout.class);
        profileCoverCropActivity.c = (PinchImageView) Utils.findRequiredViewAsType(view, R.id.b3, "field 'mCoverImage'", PinchImageView.class);
        profileCoverCropActivity.d = (PreviewBoxView) Utils.findRequiredViewAsType(view, R.id.mtw, "field 'mCoverWindow'", PreviewBoxView.class);
        profileCoverCropActivity.e = (ImageView) Utils.findRequiredViewAsType(view, R.id.my2, "field 'mFakeShelter'", ImageView.class);
        profileCoverCropActivity.f = Utils.findRequiredView(view, R.id.my3, "field 'mFakeShelterTop'");
        profileCoverCropActivity.g = (SmartImageView) Utils.findRequiredViewAsType(view, R.id.bpq, "field 'resetBtn'", SmartImageView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.tv_cancel, "field 'mCancel' and method 'onViewClicked'");
        Utils.castView(viewFindRequiredView, R.id.tv_cancel, "field 'mCancel'", DmtTextView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0Kzk
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileCoverCropActivity.onViewClicked(view2);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.tv_confirm, "field 'mConfirm' and method 'onViewClicked'");
        profileCoverCropActivity.h = (DmtTextView) Utils.castView(viewFindRequiredView2, R.id.tv_confirm, "field 'mConfirm'", DmtTextView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0Kzl
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                profileCoverCropActivity.onViewClicked(view2);
            }
        });
        profileCoverCropActivity.i = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
    }
}
