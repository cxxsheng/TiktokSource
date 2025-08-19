package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.C056C;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GroupTipsDialog extends AppCompatDialog {
    public final C056C builder;
    public final DmtButton mCancelBtn;
    public final DmtButton mConfirmBtn;
    public final DmtTextView mContentTv;
    public final View mRootView;

    public final C056C getBuilder() {
        return this.builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTipsDialog(C056C builder) {
        super(builder.LIZ);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1ab3, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        this.mContentTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.mCancelBtn = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b);
        this.mConfirmBtn = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d5y);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(this.mRootView);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        String str = this.builder.LIZIZ;
        if (str != null) {
            this.mContentTv.setText(str);
        }
        String str2 = this.builder.LIZJ;
        if (str2 != null) {
            this.mConfirmBtn.setText(str2);
        }
        this.builder.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelBtn, new ACListenerS40S0100000_2(this, 2794));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmBtn, new ACListenerS40S0100000_2(this, 2795));
    }
}
