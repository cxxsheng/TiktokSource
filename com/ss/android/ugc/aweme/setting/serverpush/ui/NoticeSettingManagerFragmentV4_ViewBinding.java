package com.ss.android.ugc.aweme.setting.serverpush.ui;

import X.C20633615hr;
import Y.ACListenerS79S0100000_42;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes38.dex */
public class NoticeSettingManagerFragmentV4_ViewBinding implements Unbinder {
    public C20633615hr LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        if (this.LIZ != null) {
            this.LIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public NoticeSettingManagerFragmentV4_ViewBinding(C20633615hr c20633615hr, View view) {
        this.LIZ = c20633615hr;
        c20633615hr.G = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.u9g, "field 'mPushItemParent'", LinearLayout.class);
        c20633615hr.H = (ScrollView) Utils.findRequiredViewAsType(view, R.id.sr_, "field 'mScrollView'", ScrollView.class);
        c20633615hr.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar);
        c20633615hr.F = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "field 'backBtn' and method 'onClick'");
        Utils.castView(viewFindRequiredView, R.id.back_btn, "field 'backBtn'", ImageView.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new ACListenerS79S0100000_42(c20633615hr, 58));
        c20633615hr.g = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l3__res_0x7f0a5191, "field 'itemInteractionSection'", LinearLayout.class);
        Utils.findOptionalViewAsType(view, R.id.vad, "field 'itemQuickSettingSection'", LinearLayout.class);
        c20633615hr.h = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.lbm, "field 'itemImSection'", LinearLayout.class);
        c20633615hr.j = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.thc, "field 'itemPlatformSection'", LinearLayout.class);
        c20633615hr.k = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.vnj, "field 'itemRecommendSection'", LinearLayout.class);
        Utils.findOptionalViewAsType(view, R.id.sji, "field 'itemOnlineSection'", LinearLayout.class);
        c20633615hr.l = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.mdi, "field 'itemPushTopSubtitle'", DuxTextView.class);
        c20633615hr.f4203m = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.mde, "field 'itemPushStatus'", DuxTextView.class);
        c20633615hr.n = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mb9, "field 'itemPushClose'", CommonItemView.class);
        c20633615hr.c = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l98, "field 'itemBtnGroupAllRefactor'", LinearLayout.class);
        c20633615hr.d = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l9_, "field 'itemBtnGroupFolloweeRefactor'", LinearLayout.class);
        c20633615hr.e = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l_a_res_0x7f0a5288, "field 'itemBtnGroupFriendRefactor'", LinearLayout.class);
        c20633615hr.f = (LinearLayout) Utils.findOptionalViewAsType(view, R.id.l_d_res_0x7f0a528b, "field 'itemBtnGroupNoneRefactor'", LinearLayout.class);
        c20633615hr.o = (DuxTextView) Utils.findOptionalViewAsType(view, R.id.zfz, "field 'itemInteractionSubtitle'", DuxTextView.class);
        c20633615hr.p = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mcb, "field 'itemPushDig'", CommonItemView.class);
        c20633615hr.q = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mb__res_0x7f0a5388, "field 'itemPushCollect'", CommonItemView.class);
        c20633615hr.r = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mca, "field 'itemPushComment'", CommonItemView.class);
        c20633615hr.s = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mct, "field 'itemPushMention'", CommonItemView.class);
        c20633615hr.f4204t = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mce, "field 'itemPushFollow'", CommonItemView.class);
        c20633615hr.u = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mc5, "field 'itemPushRecommend'", CommonItemView.class);
        c20633615hr.v = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mdl, "field 'itemPushVisitor'", CommonItemView.class);
        c20633615hr.w = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mdk, "field 'itemPushUpdate'", CommonItemView.class);
        c20633615hr.x = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mcp, "field 'itemPushLive'", CommonItemView.class);
        c20633615hr.y = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mb_, "field 'itemPushChat'", CommonItemView.class);
        c20633615hr.z = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mdd, "field 'itemPushShopping'", CommonItemView.class);
        c20633615hr.A = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mdf, "field 'itemPushSubscribe'", CommonItemView.class);
        c20633615hr.B = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mcx, "field 'itemPushOther'", CommonItemView.class);
        c20633615hr.C = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mc6, "field 'itemPushRecommendedContent'", CommonItemView.class);
        c20633615hr.D = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mb6, "field 'itemPushBanner'", CommonItemView.class);
        c20633615hr.E = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.mc__res_0x7f0a53af, "field 'itemPushRedpoint'", CommonItemView.class);
    }
}
