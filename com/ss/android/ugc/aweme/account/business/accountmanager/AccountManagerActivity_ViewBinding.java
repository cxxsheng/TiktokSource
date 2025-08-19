package com.ss.android.ugc.aweme.account.business.accountmanager;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public class AccountManagerActivity_ViewBinding implements Unbinder {
    public AccountManagerActivity LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        AccountManagerActivity accountManagerActivity = this.LIZ;
        if (accountManagerActivity != null) {
            this.LIZ = null;
            accountManagerActivity.a = null;
            accountManagerActivity.b = null;
            accountManagerActivity.c = null;
            accountManagerActivity.d = null;
            accountManagerActivity.e = null;
            accountManagerActivity.f = null;
            accountManagerActivity.g = null;
            accountManagerActivity.h = null;
            accountManagerActivity.i = null;
            accountManagerActivity.j = null;
            accountManagerActivity.k = null;
            accountManagerActivity.f8379m = null;
            accountManagerActivity.l = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public AccountManagerActivity_ViewBinding(final AccountManagerActivity accountManagerActivity, View view) {
        this.LIZ = accountManagerActivity;
        accountManagerActivity.a = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        accountManagerActivity.b = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mf8, "field 'bindWeixinItem'", CommonItemView.class);
        accountManagerActivity.c = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mdp, "field 'bindQQItem'", CommonItemView.class);
        accountManagerActivity.d = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mef, "field 'bindSinaItem'", CommonItemView.class);
        accountManagerActivity.e = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.l_f_res_0x7f0a5317, "field 'bindJinritoutiaoItem'", CommonItemView.class);
        accountManagerActivity.f = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.mer, "field 'syncAvatarToTTItem'", CommonItemView.class);
        accountManagerActivity.g = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.met, "field 'syncContentToTTItem'", CommonItemView.class);
        accountManagerActivity.h = Utils.findRequiredView(view, R.id._08q_res_0x7f0ab0ee, "field 'ttXiguaDivider'");
        accountManagerActivity.i = (DuxTextView) Utils.findRequiredViewAsType(view, R.id._0g4_res_0x7f0aac84, "field 'thirdLoginMethodText'", DuxTextView.class);
        accountManagerActivity.j = Utils.findRequiredView(view, R.id._0g__res_0x7f0aac8b, "field 'thirdSyncPlatformText'");
        accountManagerActivity.k = Utils.findRequiredView(view, R.id._0gz_res_0x7f0aac7f, "field 'thirdGamePlatformText'");
        accountManagerActivity.f8379m = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ptz, "field 'llThirdGamePlatform'", LinearLayout.class);
        accountManagerActivity.l = Utils.findRequiredView(view, R.id.zsb, "field 'syncDivider'");
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "method 'back'");
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0Vgt
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                accountManagerActivity.finish();
            }
        });
    }
}
