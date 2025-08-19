package com.ss.android.ugc.aweme.profile.ui;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeAvatarModifyActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class HeaderDetailActivity_ViewBinding implements Unbinder {
    public HeaderDetailActivity LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public View LJII;

    @Override // butterknife.Unbinder
    public final void unbind() {
        HeaderDetailActivity headerDetailActivity = this.LIZ;
        if (headerDetailActivity != null) {
            this.LIZ = null;
            headerDetailActivity.b = null;
            headerDetailActivity.c = null;
            headerDetailActivity.d = null;
            headerDetailActivity.f = null;
            headerDetailActivity.g = null;
            headerDetailActivity.h = null;
            headerDetailActivity.i = null;
            headerDetailActivity.j = null;
            headerDetailActivity.k = null;
            headerDetailActivity.l = null;
            headerDetailActivity.f11895m = null;
            headerDetailActivity.n = null;
            headerDetailActivity.o = null;
            headerDetailActivity.p = null;
            headerDetailActivity.q = null;
            headerDetailActivity.r = null;
            headerDetailActivity.s = null;
            headerDetailActivity.f11896t = null;
            headerDetailActivity.u = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, null);
            this.LJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJFF, null);
            this.LJFF = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJI, null);
            this.LJI = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, null);
            this.LJII = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public HeaderDetailActivity_ViewBinding(final HeaderDetailActivity headerDetailActivity, View view) {
        this.LIZ = headerDetailActivity;
        headerDetailActivity.b = Utils.findRequiredView(view, R.id.title_bar, "field 'mTitleBar'");
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.mf9, "field 'mMore' and method 'onMoreClick'");
        headerDetailActivity.c = viewFindRequiredView;
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0L1m
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                HeaderDetailActivity headerDetailActivity2 = headerDetailActivity;
                headerDetailActivity2.getClass();
                Challenge challenge = headerDetailActivity2.z;
                Intrinsics.checkNotNullParameter(challenge, "challenge");
                Intent intent = new Intent(headerDetailActivity2, (Class<?>) ChallengeAvatarModifyActivity.class);
                intent.putExtra("challenge_info", (Serializable) challenge);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(headerDetailActivity2, intent);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.iv_back, "field 'mBack' and method 'onBackClick'");
        Utils.castView(viewFindRequiredView2, R.id.iv_back, "field 'mBack'", AutoRTLImageView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.1D84
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                headerDetailActivity.onBackPressed();
            }
        });
        headerDetailActivity.d = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id._3z3_res_0x7f0ac278, "field 'userAvatar'", RemoteImageView.class);
        headerDetailActivity.f = (FixedRatioFrameLayout) Utils.findRequiredViewAsType(view, R.id.jj3, "field 'fixedRatioFrame'", FixedRatioFrameLayout.class);
        headerDetailActivity.g = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.root_view, "field 'rootView'", ViewGroup.class);
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.nnd, "field 'mDownloadView' and method 'saveBitmap'");
        headerDetailActivity.h = (ImageView) Utils.castView(viewFindRequiredView3, R.id.nnd, "field 'mDownloadView'", ImageView.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.1D85
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                headerDetailActivity.n4();
            }
        });
        headerDetailActivity.i = (ImageView) Utils.findRequiredViewAsType(view, R.id.ndt, "field 'progressBar'", ImageView.class);
        headerDetailActivity.j = Utils.findRequiredView(view, R.id.ndu, "field 'progressBarBg'");
        headerDetailActivity.k = Utils.findRequiredView(view, R.id.bwz, "field 'bgView'");
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id._18d_res_0x7f0ab728, "field 'editText' and method 'editProfile'");
        headerDetailActivity.l = (TextView) Utils.castView(viewFindRequiredView4, R.id._18d_res_0x7f0ab728, "field 'editText'", TextView.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.1D86
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                headerDetailActivity.d4();
            }
        });
        headerDetailActivity.f11895m = Utils.findRequiredView(view, R.id.bds, "field 'avatarDecoPanel'");
        View viewFindRequiredView5 = Utils.findRequiredView(view, R.id.bdt, "field 'mDecoTextView' and method 'onSetSameClicked'");
        headerDetailActivity.n = (StateDmtTextView) Utils.castView(viewFindRequiredView5, R.id.bdt, "field 'mDecoTextView'", StateDmtTextView.class);
        this.LJFF = viewFindRequiredView5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView5, new DebouncingOnClickListener() { // from class: X.1D87
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                headerDetailActivity.l4();
            }
        });
        headerDetailActivity.o = (TextView) Utils.findRequiredViewAsType(view, R.id.bdu, "field 'mDecoHintView'", TextView.class);
        headerDetailActivity.p = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.bdr, "field 'mDecoActivityText'", DmtTextView.class);
        headerDetailActivity.q = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.bdp, "field 'mDecoActivityContainer'", RelativeLayout.class);
        headerDetailActivity.r = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.bdq, "field 'avatorImage'", RemoteImageView.class);
        View viewFindRequiredView6 = Utils.findRequiredView(view, R.id._2_r_res_0x7f0abdd7, "field 'mTvSetFirstAvatarDeco' and method 'onSetUserDecoClicked'");
        headerDetailActivity.s = (TextView) Utils.castView(viewFindRequiredView6, R.id._2_r_res_0x7f0abdd7, "field 'mTvSetFirstAvatarDeco'", TextView.class);
        this.LJI = viewFindRequiredView6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView6, new DebouncingOnClickListener() { // from class: X.1089
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                User userLIZJ;
                HeaderDetailActivity headerDetailActivity2 = headerDetailActivity;
                if (C10W6.LJIL(headerDetailActivity2.w) && (userLIZJ = C10W6.LIZJ()) != null && AnonymousClass1086.LIZLLL(userLIZJ) && userLIZJ.getAvatarDecoration() != null) {
                    C108T.LIZ(headerDetailActivity2, userLIZJ, userLIZJ.getAvatarDecoration().getWebUrl(), "personal_homepage");
                }
            }
        });
        View viewFindRequiredView7 = Utils.findRequiredView(view, R.id.pri, "field 'mSetSameAvatarDecoContainer' and method 'onSetFirstAvatarDecoClicked'");
        headerDetailActivity.f11896t = (ViewGroup) Utils.castView(viewFindRequiredView7, R.id.pri, "field 'mSetSameAvatarDecoContainer'", ViewGroup.class);
        this.LJII = viewFindRequiredView7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView7, new DebouncingOnClickListener() { // from class: X.1088
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                User userLIZJ;
                HeaderDetailActivity headerDetailActivity2 = headerDetailActivity;
                if (!C10W6.LJIL(headerDetailActivity2.w) && (userLIZJ = C10W6.LIZJ()) != null) {
                    if (!AnonymousClass1086.LIZLLL(userLIZJ)) {
                        DmtToast.makeNegativeToast(headerDetailActivity2, R.string.__res_0x7f110f90).show();
                    } else {
                        C108T.LIZ(headerDetailActivity2, headerDetailActivity2.w, headerDetailActivity2.w.getAvatarDecoration().getWebUrl(), "others_homepage");
                    }
                }
            }
        });
        headerDetailActivity.u = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.mz6, "field 'mIvFirstAvatarDeco'", RemoteImageView.class);
    }
}
