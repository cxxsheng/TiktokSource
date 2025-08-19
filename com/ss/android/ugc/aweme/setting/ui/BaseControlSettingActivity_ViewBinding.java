package com.ss.android.ugc.aweme.setting.ui;

import X.C0LM4;
import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes5.dex */
public class BaseControlSettingActivity_ViewBinding implements Unbinder {
    public C0LM4 LIZ;
    public View LIZIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C0LM4 c0lm4 = this.LIZ;
        if (c0lm4 != null) {
            this.LIZ = null;
            c0lm4.a = null;
            c0lm4.b = null;
            c0lm4.c = null;
            c0lm4.d = null;
            c0lm4.e = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public BaseControlSettingActivity_ViewBinding(final C0LM4 c0lm4, View view) {
        this.LIZ = c0lm4;
        c0lm4.a = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mTitle'", TextView.class);
        c0lm4.b = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.hzm, "field 'mEveryoneItem'", CommonItemView.class);
        c0lm4.c = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.jl__res_0x7f0a41ba, "field 'mFriendsItem'", CommonItemView.class);
        c0lm4.d = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.sgs, "field 'mOffItem'", CommonItemView.class);
        c0lm4.e = (DmtTextView) Utils.findRequiredViewAsType(view, R.id._0l5_res_0x7f0aad4d, "field 'mTipsView'", DmtTextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "method 'back'");
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0LM5
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                c0lm4.onBackPressed();
            }
        });
    }
}
