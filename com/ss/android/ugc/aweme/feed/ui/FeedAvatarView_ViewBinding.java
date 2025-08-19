package com.ss.android.ugc.aweme.feed.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class FeedAvatarView_ViewBinding implements Unbinder {
    public FeedAvatarView LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;

    @Override // butterknife.Unbinder
    public final void unbind() {
        FeedAvatarView feedAvatarView = this.LIZ;
        if (feedAvatarView != null) {
            this.LIZ = null;
            feedAvatarView.r = null;
            feedAvatarView.s = null;
            feedAvatarView.f10093t = null;
            feedAvatarView.u = null;
            feedAvatarView.v = null;
            feedAvatarView.w = null;
            feedAvatarView.x = null;
            feedAvatarView.z = null;
            feedAvatarView.A = null;
            feedAvatarView.B = null;
            feedAvatarView.C = null;
            feedAvatarView.D = null;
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
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FeedAvatarView_ViewBinding(final FeedAvatarView feedAvatarView, View view) {
        this.LIZ = feedAvatarView;
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.user_avatar, "field 'mAvatarView' and method 'onClick'");
        feedAvatarView.r = (SmartAvatarBorderView) Utils.castView(viewFindRequiredView, R.id.user_avatar, "field 'mAvatarView'", SmartAvatarBorderView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.19bh
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                feedAvatarView.onClick(view2);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id._3z6_res_0x7f0ac27b, "field 'mAvatarLiveView' and method 'onClick'");
        feedAvatarView.s = (AvatarImageWithLive) Utils.castView(viewFindRequiredView2, R.id._3z6_res_0x7f0ac27b, "field 'mAvatarLiveView'", AvatarImageWithLive.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.19bi
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                feedAvatarView.onClick(view2);
            }
        });
        feedAvatarView.f10093t = (LiveCircleView) Utils.findRequiredViewAsType(view, R.id._3zx_res_0x7f0ac272, "field 'mAvatarBorderView'", LiveCircleView.class);
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.jbw, "field 'mFollowContainerView' and method 'onClick'");
        feedAvatarView.u = (RelativeLayout) Utils.castView(viewFindRequiredView3, R.id.jbw, "field 'mFollowContainerView'", RelativeLayout.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.19bj
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                feedAvatarView.onClick(view2);
            }
        });
        feedAvatarView.v = (ImageView) Utils.findRequiredViewAsType(view, R.id.miz, "field 'mAdAvatarLinkTagStyle1'", ImageView.class);
        feedAvatarView.w = (ImageView) Utils.findRequiredViewAsType(view, R.id.mi0, "field 'mAdAvatarLinkTagStyle2'", ImageView.class);
        feedAvatarView.x = (AnimationImageView) Utils.findRequiredViewAsType(view, R.id.jbj, "field 'mFollowView'", AnimationImageView.class);
        feedAvatarView.z = (ImageView) Utils.findRequiredViewAsType(view, R.id.mzs, "field 'mAvatarDecoration'", ImageView.class);
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id.v2h, "field 'mSendMessage' and method 'onClick'");
        feedAvatarView.A = (LinearLayout) Utils.castView(viewFindRequiredView4, R.id.v2h, "field 'mSendMessage'", LinearLayout.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.19bk
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                feedAvatarView.onClick(view2);
            }
        });
        feedAvatarView.B = (FeedShareIconView) Utils.findRequiredViewAsType(view, R.id.ij_, "field 'mShareIcon'", FeedShareIconView.class);
        View viewFindRequiredView5 = Utils.findRequiredView(view, R.id._06h_res_0x7f0ab095, "field 'mTreasureBox' and method 'onClick'");
        feedAvatarView.C = (TreasureBoxView) Utils.castView(viewFindRequiredView5, R.id._06h_res_0x7f0ab095, "field 'mTreasureBox'", TreasureBoxView.class);
        this.LJFF = viewFindRequiredView5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView5, new DebouncingOnClickListener() { // from class: X.19bl
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                feedAvatarView.onClick(view2);
            }
        });
        feedAvatarView.D = (SmartImageView) Utils.findRequiredViewAsType(view, R.id.dwm, "field 'mCloneXAnimAvatar'", SmartImageView.class);
        feedAvatarView.y = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0702fd);
    }
}
