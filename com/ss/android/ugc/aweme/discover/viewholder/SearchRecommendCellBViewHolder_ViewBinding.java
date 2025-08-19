package com.ss.android.ugc.aweme.discover.viewholder;

import X.C0YBY;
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
import com.ss.android.ugc.aweme.search.view.SearchRecommendWordsCover;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class SearchRecommendCellBViewHolder_ViewBinding implements Unbinder {
    public C0YBY LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C0YBY c0yby = this.LIZ;
        if (c0yby != null) {
            this.LIZ = null;
            c0yby.i = null;
            c0yby.j = null;
            c0yby.k = null;
            c0yby.l = null;
            c0yby.f2558m = null;
            c0yby.n = null;
            c0yby.o = null;
            c0yby.p = null;
            c0yby.q = null;
            c0yby.r = null;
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

    public SearchRecommendCellBViewHolder_ViewBinding(final C0YBY c0yby, View view) {
        this.LIZ = c0yby;
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.desc, "field 'txtDesc' and method 'onClick'");
        c0yby.i = (TextView) Utils.castView(viewFindRequiredView, R.id.desc, "field 'txtDesc'", TextView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0YBh
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c0yby.onClick(view2);
            }
        });
        c0yby.j = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.ix5, "field 'flDescWrapper'", FrameLayout.class);
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.oa__res_0x7f0a5ff4, "field 'txtLikeCount' and method 'onClick'");
        c0yby.k = (TextView) Utils.castView(viewFindRequiredView2, R.id.oa__res_0x7f0a5ff4, "field 'txtLikeCount'", TextView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0YBi
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c0yby.onClick(view2);
            }
        });
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.a8z, "field 'authorAvatar' and method 'onClick'");
        c0yby.l = (SmartCircleImageView) Utils.castView(viewFindRequiredView3, R.id.a8z, "field 'authorAvatar'", SmartCircleImageView.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.0YBj
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c0yby.onClick(view2);
            }
        });
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id._w_res_0x7f0a0691, "field 'txtAuthorName' and method 'onClick'");
        c0yby.f2558m = (TextView) Utils.castView(viewFindRequiredView4, R.id._w_res_0x7f0a0691, "field 'txtAuthorName'", TextView.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.0YBk
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                c0yby.onClick(view2);
            }
        });
        c0yby.n = (TagLayout) Utils.findRequiredViewAsType(view, R.id.u7x, "field 'tagLayout'", TagLayout.class);
        c0yby.o = (ImageView) Utils.findOptionalViewAsType(view, R.id.p0o, "field 'mMixIcon'", ImageView.class);
        c0yby.p = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.pd0, "field 'mBottomDesc'", LinearLayout.class);
        c0yby.q = (TextView) Utils.findRequiredViewAsType(view, R.id._4jm_res_0x7f0ac62d, "field 'mVideoTagView'", TextView.class);
        c0yby.r = (SearchRecommendWordsCover) Utils.findRequiredViewAsType(view, R.id.vnh, "field 'wordsCover'", SearchRecommendWordsCover.class);
    }
}
