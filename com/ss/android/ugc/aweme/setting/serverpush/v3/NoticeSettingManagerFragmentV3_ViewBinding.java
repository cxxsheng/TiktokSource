package com.ss.android.ugc.aweme.setting.serverpush.v3;

import X.C20634715i2;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes38.dex */
public class NoticeSettingManagerFragmentV3_ViewBinding implements Unbinder {
    public C20634715i2 LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C20634715i2 c20634715i2 = this.LIZ;
        if (c20634715i2 != null) {
            this.LIZ = null;
            c20634715i2.d = null;
            c20634715i2.w = null;
            c20634715i2.y = null;
            c20634715i2.x = null;
            c20634715i2.A = null;
            c20634715i2.B = null;
            c20634715i2.z = null;
            c20634715i2.C = null;
            c20634715i2.N = null;
            c20634715i2.f4206O = null;
            c20634715i2.D = null;
            c20634715i2.V = null;
            c20634715i2.p = null;
            c20634715i2.q = null;
            c20634715i2.r = null;
            c20634715i2.s = null;
            c20634715i2.f4210t = null;
            c20634715i2.u = null;
            c20634715i2.v = null;
            c20634715i2.e = null;
            c20634715i2.g = null;
            c20634715i2.j = null;
            c20634715i2.l = null;
            c20634715i2.P0 = null;
            c20634715i2.H0 = null;
            c20634715i2.U = null;
            c20634715i2.L0 = null;
            c20634715i2.V0 = null;
            c20634715i2.b1 = null;
            c20634715i2.Z = null;
            c20634715i2.g1 = null;
            c20634715i2.p1 = null;
            c20634715i2.u1 = null;
            c20634715i2.v1 = null;
            c20634715i2.f4205J = null;
            c20634715i2.c = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public NoticeSettingManagerFragmentV3_ViewBinding(final C20634715i2 c20634715i2, View view) {
        this.LIZ = c20634715i2;
        c20634715i2.d = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "field 'backBtn' and method 'onClick'");
        Utils.castView(viewFindRequiredView, R.id.back_btn, "field 'backBtn'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0W5y
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                C20634715i2 c20634715i22 = c20634715i2;
                c20634715i22.getClass();
                if (view2.getId() == R.id.back_btn && c20634715i22.getActivity() != null) {
                    c20634715i22.getActivity().onBackPressed();
                }
            }
        });
        c20634715i2.n = (DmtTextView) Utils.findOptionalViewAsType(view, R.id.vae, "field 'itemQuickSettingSectionTitle'", DmtTextView.class);
        c20634715i2.o = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.vad, "field 'itemQuickSettingSection'", LinearLayout.class);
        Utils.findOptionalViewAsType(view, R.id.l3__res_0x7f0a5191, "field 'itemInteractionSection'", LinearLayout.class);
        Utils.findOptionalViewAsType(view, R.id.lbm, "field 'itemImSection'", LinearLayout.class);
        c20634715i2.p = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.ksw, "field 'itemHotTopicSection'", LinearLayout.class);
        c20634715i2.q = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.x___res_0x7f0a9e81, "field 'itemShoppingSection'", LinearLayout.class);
        c20634715i2.r = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.e6d, "field 'itemContentUpateSection'", LinearLayout.class);
        c20634715i2.s = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.e5g, "field 'itemContentRecommendSection'", LinearLayout.class);
        c20634715i2.f4210t = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.u4a, "field 'itemPromotionSection'", LinearLayout.class);
        c20634715i2.u = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.sr1, "field 'itemOtherNoticesSection'", LinearLayout.class);
        c20634715i2.v = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.loz, "field 'itemPromotionSection'", LinearLayout.class);
        c20634715i2.e = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l98, "field 'itemBtnGroupAllRefactor'", LinearLayout.class);
        c20634715i2.g = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l9_, "field 'itemBtnGroupFolloweeRefactor'", LinearLayout.class);
        c20634715i2.j = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l_a_res_0x7f0a5288, "field 'itemBtnGroupFriendRefactor'", LinearLayout.class);
        c20634715i2.l = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l_d_res_0x7f0a528b, "field 'itemBtnGroupNoneRefactor'", LinearLayout.class);
        c20634715i2.w = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcb, "field 'itemPushDig'", CommonItemView.class);
        c20634715i2.x = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mb__res_0x7f0a5388, "field 'itemPushCollect'", CommonItemView.class);
        c20634715i2.y = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mca, "field 'itemPushComment'", CommonItemView.class);
        c20634715i2.z = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mct, "field 'itemPushMention'", CommonItemView.class);
        c20634715i2.A = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mce, "field 'itemPushFollow'", CommonItemView.class);
        c20634715i2.B = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcs, "field 'itemPushMateApply'", CommonItemView.class);
        c20634715i2.C = Utils.findRequiredView(view, R.id.mc3, "field 'itemPushProfileVisitor'");
        c20634715i2.D = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mch, "field 'itemPushFriendOnline'", CommonItemView.class);
        c20634715i2.E = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc0, "field 'itemPushOtherUserRecommend'", CommonItemView.class);
        c20634715i2.F = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc2, "field 'itemPushPrivateMsg'", CommonItemView.class);
        c20634715i2.G = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mci, "field 'itemPushGroupMsg'", CommonItemView.class);
        c20634715i2.H = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mdn, "field 'itemPushWaiter'", CommonItemView.class);
        c20634715i2.I = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mdm, "field 'itemPushVoip'", CommonItemView.class);
        c20634715i2.f4205J = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mb__res_0x7f0a5387, "field 'itemPushChatAndVoip'", CommonItemView.class);
        c20634715i2.K = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc__res_0x7f0a53b0, "field 'itemPushReply'", CommonItemView.class);
        c20634715i2.L = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcj, "field 'itemPushHotTopic'", CommonItemView.class);
        c20634715i2.M = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mdd, "field 'itemPushLogistics'", CommonItemView.class);
        c20634715i2.N = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcu, "field 'itemPushNewVideo'", CommonItemView.class);
        c20634715i2.f4206O = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcp, "field 'itemPushLive'", CommonItemView.class);
        c20634715i2.P = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc6, "field 'itemPushRecommendContent'", CommonItemView.class);
        c20634715i2.Q = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc7, "field 'itemPushRecommendProduct'", CommonItemView.class);
        c20634715i2.R = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc8, "field 'itemPushRecommendBusiness'", CommonItemView.class);
        c20634715i2.S = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc__res_0x7f0a53ad, "field 'itemPushRecommendUser'", CommonItemView.class);
        c20634715i2.T = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mc4, "field 'itemPushPromotion'", CommonItemView.class);
        c20634715i2.U = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mb2, "field 'itemPublishReminder'", CommonItemView.class);
        c20634715i2.V = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.man, "field 'itemOtherAccount'", CommonItemView.class);
        c20634715i2.W = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mcd, "field 'itemPushFinance'", CommonItemView.class);
        c20634715i2.f4207X = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mda, "field 'itemPushSecurity'", CommonItemView.class);
        c20634715i2.f4208Y = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mdf, "field 'itemPushOtherSubscribe'", CommonItemView.class);
        c20634715i2.Z = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mfa, "field 'itemTopBannerNotice'", CommonItemView.class);
        c20634715i2.H0 = Utils.findRequiredView(view, R.id.l_4, "field 'itemFollowPage'");
        c20634715i2.L0 = Utils.findRequiredView(view, R.id.l_y, "field 'itemFamiliarUnreadDotNotice'");
        c20634715i2.P0 = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.u9g, "field 'mPushItemParent'", LinearLayout.class);
        c20634715i2.V0 = (ScrollView) Utils.findRequiredViewAsType(view, R.id.sr_, "field 'mScrollView'", ScrollView.class);
        c20634715i2.b1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
        c20634715i2.g1 = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.zfz, "field 'subtitleInteraction'", DuxTextView.class);
        c20634715i2.p1 = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.zfm, "field 'subtitleContentUpdate'", DuxTextView.class);
        c20634715i2.u1 = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.zf8, "field 'subtitleOthers'", DuxTextView.class);
        c20634715i2.v1 = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.zfy, "field 'subtitleInAppNotices'", DuxTextView.class);
        c20634715i2.c = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.zfx, "field 'subtitleIm'", DuxTextView.class);
    }
}
