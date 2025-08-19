package com.ss.android.ugc.aweme.profile.ui;

import X.C19340810ep;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes33.dex */
public class MultilineInputFragment_ViewBinding implements Unbinder {
    public C19340810ep LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C19340810ep c19340810ep = this.LIZ;
        if (c19340810ep != null) {
            this.LIZ = null;
            c19340810ep.c = null;
            c19340810ep.d = null;
            c19340810ep.e = null;
            c19340810ep.f = null;
            c19340810ep.g = null;
            c19340810ep.h = null;
            c19340810ep.j = null;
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

    public MultilineInputFragment_ViewBinding(final C19340810ep c19340810ep, View view) {
        this.LIZ = c19340810ep;
        c19340810ep.c = (ButtonTitleBar) Utils.findRequiredViewAsType(view, R.id.title_bar, "field 'mTitleBar'", ButtonTitleBar.class);
        c19340810ep.d = (EditText) Utils.findRequiredViewAsType(view, R.id.jcf, "field 'mInput'", EditText.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.mqw, "field 'mClearAllBtn' and method 'onClick'");
        c19340810ep.e = (ImageView) Utils.castView(viewFindRequiredView, R.id.mqw, "field 'mClearAllBtn'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.10es
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c19340810ep.onClick(view2);
            }
        });
        c19340810ep.f = (TextView) Utils.findRequiredViewAsType(view, R.id._2ko_res_0x7f0ab9ba, "field 'mLengthHint'", TextView.class);
        c19340810ep.g = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.uay, "field 'mPopRemarkname'", RelativeLayout.class);
        c19340810ep.h = (DmtTextView) Utils.findRequiredViewAsType(view, R.id._10y_res_0x7f0ab5fd, "field 'mTvContactname'", DmtTextView.class);
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id._2_z_res_0x7f0abddf, "field 'mTvSetting' and method 'onClick'");
        c19340810ep.j = (DmtTextView) Utils.castView(viewFindRequiredView2, R.id._2_z_res_0x7f0abddf, "field 'mTvSetting'", DmtTextView.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.10et
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c19340810ep.onClick(view2);
            }
        });
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.back_btn, "method 'onClick'");
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.10eu
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c19340810ep.onClick(view2);
            }
        });
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id.right_btn, "method 'onClick'");
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.10ev
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c19340810ep.onClick(view2);
            }
        });
    }
}
