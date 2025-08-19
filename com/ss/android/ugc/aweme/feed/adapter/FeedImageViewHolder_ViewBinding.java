package com.ss.android.ugc.aweme.feed.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;

/* loaded from: classes28.dex */
public class FeedImageViewHolder_ViewBinding implements Unbinder {
    public FeedImageViewHolder LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    @Override // butterknife.Unbinder
    public final void unbind() {
        FeedImageViewHolder feedImageViewHolder = this.LIZ;
        if (feedImageViewHolder != null) {
            this.LIZ = null;
            feedImageViewHolder.h = null;
            feedImageViewHolder.i = null;
            feedImageViewHolder.j = null;
            feedImageViewHolder.k = null;
            feedImageViewHolder.l = null;
            feedImageViewHolder.f9774m = null;
            feedImageViewHolder.n = null;
            feedImageViewHolder.o = null;
            feedImageViewHolder.p = null;
            feedImageViewHolder.q = null;
            feedImageViewHolder.r = null;
            feedImageViewHolder.s = null;
            feedImageViewHolder.f9775t = null;
            feedImageViewHolder.u = null;
            feedImageViewHolder.v = null;
            feedImageViewHolder.w = null;
            feedImageViewHolder.y = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public FeedImageViewHolder_ViewBinding(final FeedImageViewHolder feedImageViewHolder, View view) {
        this.LIZ = feedImageViewHolder;
        feedImageViewHolder.h = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.jm, "field 'mWidgetContainer'", RelativeLayout.class);
        feedImageViewHolder.i = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.t9d, "field 'mPoiRatingContainer'", ViewGroup.class);
        feedImageViewHolder.j = (RatingBar) Utils.findRequiredViewAsType(view, R.id.yxo, "field 'mRatingBar'", RatingBar.class);
        feedImageViewHolder.k = (TextView) Utils.findRequiredViewAsType(view, R.id.vew, "field 'mRateText'", TextView.class);
        feedImageViewHolder.l = (FrameLayout) Utils.findRequiredViewAsType(view, R.id._4ql_res_0x7f0ac745, "field 'mRootView'", FrameLayout.class);
        feedImageViewHolder.f9774m = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.cover, "field 'mCoverView'", RemoteImageView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.title, "field 'mTitleView' and method 'onClick'");
        feedImageViewHolder.n = (TextView) Utils.castView(viewFindRequiredView, R.id.title, "field 'mTitleView'", TextView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0tMQ
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                feedImageViewHolder.LJJ(view2);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.b3i, "field 'mBottomView' and method 'onClick'");
        feedImageViewHolder.o = (FrameLayout) Utils.castView(viewFindRequiredView2, R.id.b3i, "field 'mBottomView'", FrameLayout.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0tMR
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                feedImageViewHolder.LJJ(view2);
            }
        });
        feedImageViewHolder.p = Utils.findRequiredView(view, R.id.j8a, "field 'mGradualBottomView'");
        feedImageViewHolder.q = (TextView) Utils.findRequiredViewAsType(view, R.id._1_5_res_0x7f0ab795, "field 'mTxtExtra'", TextView.class);
        feedImageViewHolder.r = (TagLayout) Utils.findRequiredViewAsType(view, R.id._4jo_res_0x7f0ac62f, "field 'tagLayout'", TagLayout.class);
        feedImageViewHolder.s = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.v_3, "field 'llRightMenu'", LinearLayout.class);
        feedImageViewHolder.f9775t = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.bh4, "field 'llAwemeIntro'", LinearLayout.class);
        feedImageViewHolder.u = (LongPressLayout) Utils.findRequiredViewAsType(view, R.id.p23, "field 'mLongPressLayout'", LongPressLayout.class);
        feedImageViewHolder.v = (LineProgressBar) Utils.findRequiredViewAsType(view, R.id.tij, "field 'mLineProgressBar'", LineProgressBar.class);
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.bh1, "field 'mAwemeInCheckLayout' and method 'onClick'");
        feedImageViewHolder.w = (ViewGroup) Utils.castView(viewFindRequiredView3, R.id.bh1, "field 'mAwemeInCheckLayout'", ViewGroup.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.0tMS
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                feedImageViewHolder.LJJ(view2);
            }
        });
        feedImageViewHolder.x = Utils.findRequiredView(view, R.id.be5, "field 'mAvatarLayout'");
        feedImageViewHolder.y = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.b37, "field 'mBottomActionGroupContainer'", ViewGroup.class);
    }
}
