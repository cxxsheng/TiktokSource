package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.ViewOnClickListenerC873870Y9u;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.playbox.SearchVideoPlayBox;

/* loaded from: classes15.dex */
public class SearchVideoCardViewHolder_ViewBinding implements Unbinder {
    public ViewOnClickListenerC873870Y9u LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u = this.LIZ;
        if (viewOnClickListenerC873870Y9u != null) {
            this.LIZ = null;
            viewOnClickListenerC873870Y9u.i = null;
            viewOnClickListenerC873870Y9u.j = null;
            viewOnClickListenerC873870Y9u.k = null;
            viewOnClickListenerC873870Y9u.l = null;
            viewOnClickListenerC873870Y9u.f2551m = null;
            viewOnClickListenerC873870Y9u.n = null;
            viewOnClickListenerC873870Y9u.o = null;
            viewOnClickListenerC873870Y9u.p = null;
            viewOnClickListenerC873870Y9u.q = null;
            viewOnClickListenerC873870Y9u.s = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, null);
            this.LJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SearchVideoCardViewHolder_ViewBinding(final ViewOnClickListenerC873870Y9u viewOnClickListenerC873870Y9u, View view) {
        this.LIZ = viewOnClickListenerC873870Y9u;
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.desc, "field 'mTvDesc' and method 'onClick'");
        viewOnClickListenerC873870Y9u.i = (TextView) Utils.castView(viewFindRequiredView, R.id.desc, "field 'mTvDesc'", TextView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0Y9x
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                viewOnClickListenerC873870Y9u.onClick(view2);
            }
        });
        viewOnClickListenerC873870Y9u.j = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.ix5, "field 'flDescWrapper'", FrameLayout.class);
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.oa__res_0x7f0a5ff4, "field 'mTvLikeCount' and method 'onClick'");
        viewOnClickListenerC873870Y9u.k = (TextView) Utils.castView(viewFindRequiredView2, R.id.oa__res_0x7f0a5ff4, "field 'mTvLikeCount'", TextView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0Y9y
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                viewOnClickListenerC873870Y9u.onClick(view2);
            }
        });
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.a8z, "field 'mAuthorAvatarView' and method 'onClick'");
        viewOnClickListenerC873870Y9u.l = (SmartCircleImageView) Utils.castView(viewFindRequiredView3, R.id.a8z, "field 'mAuthorAvatarView'", SmartCircleImageView.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.0Y9z
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                viewOnClickListenerC873870Y9u.onClick(view2);
            }
        });
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id._w_res_0x7f0a0691, "field 'mTvAuthorName' and method 'onClick'");
        viewOnClickListenerC873870Y9u.f2551m = (TextView) Utils.castView(viewFindRequiredView4, R.id._w_res_0x7f0a0691, "field 'mTvAuthorName'", TextView.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.0YA0
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                viewOnClickListenerC873870Y9u.onClick(view2);
            }
        });
        viewOnClickListenerC873870Y9u.n = (TagLayout) Utils.findRequiredViewAsType(view, R.id.u7x, "field 'mTagLayout'", TagLayout.class);
        viewOnClickListenerC873870Y9u.o = (ImageView) Utils.findOptionalViewAsType(view, R.id.p0o, "field 'mMixIcon'", ImageView.class);
        viewOnClickListenerC873870Y9u.p = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.pd0, "field 'mBottomDesc'", LinearLayout.class);
        viewOnClickListenerC873870Y9u.q = (TextView) Utils.findRequiredViewAsType(view, R.id._4jm_res_0x7f0ac62d, "field 'mVideoTagView'", TextView.class);
        viewOnClickListenerC873870Y9u.s = (SearchVideoPlayBox) Utils.findRequiredViewAsType(view, R.id.xia, "field 'searchVideoPlayBox'", SearchVideoPlayBox.class);
    }
}
