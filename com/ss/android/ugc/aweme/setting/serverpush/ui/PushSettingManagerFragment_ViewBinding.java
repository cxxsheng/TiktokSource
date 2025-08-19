package com.ss.android.ugc.aweme.setting.serverpush.ui;

import X.C20635115i6;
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
public class PushSettingManagerFragment_ViewBinding implements Unbinder {
    public C20635115i6 LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C20635115i6 c20635115i6 = this.LIZ;
        if (c20635115i6 != null) {
            this.LIZ = null;
            c20635115i6.c = null;
            c20635115i6.d = null;
            c20635115i6.e = null;
            c20635115i6.f = null;
            c20635115i6.g = null;
            c20635115i6.h = null;
            c20635115i6.j = null;
            c20635115i6.k = null;
            c20635115i6.l = null;
            c20635115i6.f4213m = null;
            c20635115i6.n = null;
            c20635115i6.o = null;
            c20635115i6.p = null;
            c20635115i6.q = null;
            c20635115i6.r = null;
            c20635115i6.s = null;
            c20635115i6.f4214t = null;
            c20635115i6.u = null;
            c20635115i6.v = null;
            c20635115i6.w = null;
            c20635115i6.x = null;
            c20635115i6.y = null;
            c20635115i6.z = null;
            c20635115i6.A = null;
            c20635115i6.B = null;
            c20635115i6.C = null;
            c20635115i6.D = null;
            c20635115i6.E = null;
            c20635115i6.F = null;
            c20635115i6.G = null;
            c20635115i6.H = null;
            c20635115i6.I = null;
            c20635115i6.f4211J = null;
            c20635115i6.K = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public PushSettingManagerFragment_ViewBinding(final C20635115i6 c20635115i6, View view) {
        this.LIZ = c20635115i6;
        c20635115i6.c = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "field 'backBtn' and method 'onClick'");
        Utils.castView(viewFindRequiredView, R.id.back_btn, "field 'backBtn'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.15iD
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                C20635115i6 c20635115i62 = c20635115i6;
                c20635115i62.getClass();
                if (view2.getId() == R.id.back_btn && c20635115i62.getActivity() != null) {
                    c20635115i62.getActivity().onBackPressed();
                }
            }
        });
        c20635115i6.d = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcq, "field 'itemPushMain'", CommonItemView.class);
        c20635115i6.e = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mb7, "field 'itemPushBrowse'", CommonItemView.class);
        c20635115i6.f = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcb, "field 'itemPushDig'", CommonItemView.class);
        c20635115i6.g = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mca, "field 'itemPushComment'", CommonItemView.class);
        c20635115i6.h = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mce, "field 'itemPushFollow'", CommonItemView.class);
        c20635115i6.j = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mct, "field 'itemPushMention'", CommonItemView.class);
        c20635115i6.k = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc3, "field 'itemPushProfileVisitor'", CommonItemView.class);
        c20635115i6.l = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcm, "field 'itemPushInApp'", CommonItemView.class);
        c20635115i6.f4213m = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcf, "field 'itemPushFollowNewVideo'", CommonItemView.class);
        c20635115i6.n = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc_, "field 'itemPushRecommendVideo'", CommonItemView.class);
        c20635115i6.o = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_a_res_0x7f0a5312, "field 'itemInnerPushFollowOrForwardNewVideo'", CommonItemView.class);
        c20635115i6.p = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcp, "field 'itemPushLive'", CommonItemView.class);
        c20635115i6.q = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mau, "field 'itemOuterPushIm'", CommonItemView.class);
        c20635115i6.r = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_b_res_0x7f0a5313, "field 'itemInnerPushIm'", CommonItemView.class);
        c20635115i6.s = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mam, "field 'itemOther'", CommonItemView.class);
        c20635115i6.f4214t = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_s_res_0x7f0a5324, "field 'itemLiveNotificationSet'", CommonItemView.class);
        c20635115i6.u = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.yoe, "field 'itemOnlyFriendsPush'", CommonItemView.class);
        Utils.findRequiredViewAsType(view, R.id.l31, "field 'interactionDuxDividerLine'", DuxDividerLine.class);
        Utils.findRequiredViewAsType(view, R.id.l32, "field 'interactionDuxDividerLineWithoutLine'", DuxDividerLine.class);
        c20635115i6.v = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.qsw, "field 'messageDuxDividerLine'", DuxDividerLine.class);
        c20635115i6.w = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.u8r, "field 'pushDuxDividerLine'", DuxDividerLine.class);
        c20635115i6.x = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.o4z, "field 'liveDuxDividerLine'", DuxDividerLine.class);
        c20635115i6.y = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id.srp, "field 'otherDuxDividerLine'", DuxDividerLine.class);
        c20635115i6.z = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_c_res_0x7f0a5314, "field 'itemInnerPushLive'", CommonItemView.class);
        c20635115i6.A = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.u9g, "field 'mPushItemParent'", LinearLayout.class);
        Utils.findRequiredViewAsType(view, R.id.x7_, "field 'shopCSMessageDuxDividerLine'", DuxDividerLine.class);
        c20635115i6.B = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mdc, "field 'itemPushShopCSMessage'", CommonItemView.class);
        c20635115i6.C = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_d_res_0x7f0a5315, "field 'itemInnerPushShopCSMessage'", CommonItemView.class);
        c20635115i6.D = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mch, "field 'itemPushFriendOnline'", CommonItemView.class);
        c20635115i6.E = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mb__res_0x7f0a5385, "field 'itemPushCall'", CommonItemView.class);
        c20635115i6.F = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc__res_0x7f0a53ad, "field 'itemRecommendUser'", CommonItemView.class);
        c20635115i6.G = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc9, "field 'itemPushRecommendMsg'", CommonItemView.class);
        c20635115i6.H = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_4, "field 'itemFollowPage'", CommonItemView.class);
        c20635115i6.I = (DuxDividerLine) Utils.findRequiredViewAsType(view, R.id._3ue_res_0x7f0ac196, "field 'unreadDotNotice'", DuxDividerLine.class);
        c20635115i6.f4211J = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_y, "field 'itemFamiliarUnreadDotNotice'", CommonItemView.class);
        c20635115i6.K = (ScrollView) Utils.findRequiredViewAsType(view, R.id.sr_, "field 'mScrollView'", ScrollView.class);
    }
}
