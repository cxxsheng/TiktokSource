package com.ss.android.ugc.aweme.ad.comment.view;

import X.C1069200dox;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.views.MentionTextView;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class AdCommentView_ViewBinding implements Unbinder {
    public C1069200dox LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public View LJII;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C1069200dox c1069200dox = this.LIZ;
        if (c1069200dox != null) {
            this.LIZ = null;
            c1069200dox.a = null;
            c1069200dox.b = null;
            c1069200dox.c = null;
            c1069200dox.d = null;
            c1069200dox.e = null;
            c1069200dox.f = null;
            c1069200dox.g = null;
            c1069200dox.h = null;
            c1069200dox.j = null;
            c1069200dox.k = null;
            c1069200dox.l = null;
            c1069200dox.f2892m = null;
            c1069200dox.n = null;
            c1069200dox.o = null;
            c1069200dox.p = null;
            c1069200dox.q = null;
            c1069200dox.r = null;
            c1069200dox.s = null;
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

    public AdCommentView_ViewBinding(final C1069200dox c1069200dox, View view) {
        this.LIZ = c1069200dox;
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.avatar, "field 'mAvatarView' and method 'onClick'");
        c1069200dox.a = (CircleImageView) Utils.castView(viewFindRequiredView, R.id.avatar, "field 'mAvatarView'", CircleImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0dp8
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        c1069200dox.b = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.n_v_res_0x7f0a5f93, "field 'mLayoutAvatar'", FrameLayout.class);
        c1069200dox.c = (DmtTextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitleView'", DmtTextView.class);
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.content, "field 'mContentView' and method 'onClick'");
        c1069200dox.d = (MentionTextView) Utils.castView(viewFindRequiredView2, R.id.content, "field 'mContentView'", MentionTextView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0dp9
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.comment_container, "field 'mCommentContainer' and method 'onClick'");
        c1069200dox.e = viewFindRequiredView3;
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.0dpA
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        c1069200dox.f = Utils.findRequiredView(view, R.id.v1q, "field 'mReplyContainer'");
        Utils.findRequiredViewAsType(view, R.id.v2o, "field 'mReplyTitleView'", TextView.class);
        c1069200dox.g = (MentionTextView) Utils.findRequiredViewAsType(view, R.id.v1r, "field 'mReplyContentView'", MentionTextView.class);
        c1069200dox.h = (ImageView) Utils.findOptionalViewAsType(view, R.id.h2_, "field 'mMenuItem'", ImageView.class);
        c1069200dox.i = Utils.findRequiredView(view, R.id.v1y, "field 'mReplyDivider'");
        c1069200dox.j = (TextView) Utils.findRequiredViewAsType(view, R.id.cyf, "field 'mCommentTimeView'", TextView.class);
        c1069200dox.k = (TextView) Utils.findRequiredViewAsType(view, R.id._0iy_res_0x7f0aacce, "field 'mTimeAfterTitleView'", TextView.class);
        c1069200dox.l = (ImageView) Utils.findRequiredViewAsType(view, R.id.mvk, "field 'mDiggView'", ImageView.class);
        c1069200dox.f2892m = (DmtTextView) Utils.findRequiredViewAsType(view, R.id._15j_res_0x7f0ab6b6, "field 'mCountView'", DmtTextView.class);
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id.eda, "field 'mCommentStyleView' and method 'onClick'");
        c1069200dox.n = (TextView) Utils.castView(viewFindRequiredView4, R.id.eda, "field 'mCommentStyleView'", TextView.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.0dpB
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        View viewFindRequiredView5 = Utils.findRequiredView(view, R.id.oa8, "field 'mDiggLayout' and method 'onClick'");
        c1069200dox.o = (RelativeLayout) Utils.castView(viewFindRequiredView5, R.id.oa8, "field 'mDiggLayout'", RelativeLayout.class);
        this.LJFF = viewFindRequiredView5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView5, new DebouncingOnClickListener() { // from class: X.0dpC
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        Utils.findRequiredViewAsType(view, R.id.v1p, "field 'mReplyCommentStyleView'", TextView.class);
        c1069200dox.p = Utils.findRequiredView(view, R.id.divider, "field 'mDivider'");
        c1069200dox.q = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.f5__res_0x7f0a2bc6, "field 'mDiggBuryContainer'", ViewGroup.class);
        View viewFindRequiredView6 = Utils.findRequiredView(view, R.id.e42, "field 'contentll' and method 'onClick'");
        c1069200dox.r = (LinearLayout) Utils.castView(viewFindRequiredView6, R.id.e42, "field 'contentll'", LinearLayout.class);
        this.LJI = viewFindRequiredView6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView6, new DebouncingOnClickListener() { // from class: X.0dpD
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        View viewFindRequiredView7 = Utils.findRequiredView(view, R.id.ean, "field 'commentll' and method 'onClick'");
        Utils.castView(viewFindRequiredView7, R.id.ean, "field 'commentll'", LinearLayout.class);
        this.LJII = viewFindRequiredView7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView7, new DebouncingOnClickListener() { // from class: X.0dpE
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c1069200dox.LJIILLIIL(view2);
            }
        });
        c1069200dox.s = (ConstraintLayout) Utils.findRequiredViewAsType(view, R.id.ej, "field 'actionContainer'", ConstraintLayout.class);
        c1069200dox.f2893t = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0700de);
    }
}
