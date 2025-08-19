package com.ss.android.ugc.aweme.setting.serverpush.ui;

import X.C20635215i7;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.dux.divider.DuxDividerLine;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes38.dex */
public class PushSettingManagerFragmentSecondVersion_ViewBinding implements Unbinder {
    public C20635215i7 LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C20635215i7 c20635215i7 = this.LIZ;
        if (c20635215i7 != null) {
            this.LIZ = null;
            c20635215i7.c = null;
            c20635215i7.d = null;
            c20635215i7.e = null;
            c20635215i7.f = null;
            c20635215i7.g = null;
            c20635215i7.h = null;
            c20635215i7.j = null;
            c20635215i7.k = null;
            c20635215i7.l = null;
            c20635215i7.f4216m = null;
            c20635215i7.n = null;
            c20635215i7.o = null;
            c20635215i7.p = null;
            c20635215i7.q = null;
            c20635215i7.r = null;
            c20635215i7.s = null;
            c20635215i7.f4217t = null;
            c20635215i7.u = null;
            c20635215i7.v = null;
            c20635215i7.w = null;
            c20635215i7.x = null;
            c20635215i7.y = null;
            c20635215i7.z = null;
            c20635215i7.A = null;
            c20635215i7.B = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public PushSettingManagerFragmentSecondVersion_ViewBinding(final C20635215i7 c20635215i7, View view) {
        this.LIZ = c20635215i7;
        c20635215i7.c = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "field 'backBtn' and method 'onClick'");
        Utils.castView(viewFindRequiredView, R.id.back_btn, "field 'backBtn'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.15iC
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                C20635215i7 c20635215i72 = c20635215i7;
                c20635215i72.getClass();
                if (view2.getId() == R.id.back_btn && c20635215i72.getActivity() != null) {
                    c20635215i72.getActivity().onBackPressed();
                }
            }
        });
        c20635215i7.d = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcq, "field 'itemPushMain'", CommonItemView.class);
        c20635215i7.e = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcb, "field 'itemPushDig'", CommonItemView.class);
        c20635215i7.f = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mca, "field 'itemPushComment'", CommonItemView.class);
        c20635215i7.g = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mce, "field 'itemPushFollow'", CommonItemView.class);
        c20635215i7.h = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mct, "field 'itemPushMention'", CommonItemView.class);
        c20635215i7.j = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcm, "field 'itemPushInApp'", CommonItemView.class);
        c20635215i7.k = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcf, "field 'itemPushFollowNewVideo'", CommonItemView.class);
        c20635215i7.l = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc_, "field 'itemPushRecommendVideo'", CommonItemView.class);
        c20635215i7.f4216m = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_a_res_0x7f0a5312, "field 'itemInnerPushFollowOrForwardNewVideo'", CommonItemView.class);
        c20635215i7.n = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcp, "field 'itemPushLive'", CommonItemView.class);
        c20635215i7.o = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mau, "field 'itemOuterPushIm'", CommonItemView.class);
        c20635215i7.p = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_b_res_0x7f0a5313, "field 'itemInnerPushIm'", CommonItemView.class);
        c20635215i7.q = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mam, "field 'itemOther'", CommonItemView.class);
        c20635215i7.r = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_s_res_0x7f0a5324, "field 'itemLiveNotificationSet'", CommonItemView.class);
        Utils.findRequiredViewAsType(view, R.id.l31, "field 'interactionDuxDividerLine'", DuxDividerLine.class);
        Utils.findRequiredViewAsType(view, R.id.l32, "field 'interactionDuxDividerLineWithoutLine'", DuxDividerLine.class);
        c20635215i7.s = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.qsw, "field 'messageDuxDividerLine'", DuxDividerLine.class);
        c20635215i7.f4217t = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.u8r, "field 'pushDuxDividerLine'", DuxDividerLine.class);
        c20635215i7.u = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.o4z, "field 'liveDuxDividerLine'", DuxDividerLine.class);
        c20635215i7.v = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.srp, "field 'otherDuxDividerLine'", DuxDividerLine.class);
        c20635215i7.w = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_c_res_0x7f0a5314, "field 'itemInnerPushLive'", CommonItemView.class);
        c20635215i7.x = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.u9g, "field 'mPushItemParent'", LinearLayout.class);
        c20635215i7.y = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_4, "field 'itemFollowPage'", CommonItemView.class);
        c20635215i7.z = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id._3ue_res_0x7f0ac196, "field 'unreadDotNotice'", DuxDividerLine.class);
        c20635215i7.A = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_y, "field 'itemFamiliarUnreadDotNotice'", CommonItemView.class);
        c20635215i7.B = (ScrollView) Utils.findRequiredViewAsType(view, R.id.sr_, "field 'mScrollView'", ScrollView.class);
    }
}
