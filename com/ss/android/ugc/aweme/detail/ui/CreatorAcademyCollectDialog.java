package com.ss.android.ugc.aweme.detail.ui;

import X.C05MC;
import Y.ACListenerS40S0100000_2;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CreatorAcademyCollectDialog extends AlertDialog {
    public static final C05MC Companion = new C05MC();

    @JvmStatic
    public static final boolean tryShow() {
        Companion.getClass();
        return C05MC.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreatorAcademyCollectDialog(Context context) {
        super(context, R.style.__res_0x7f1205e6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b1c);
        View viewFindViewById = findViewById(R.id._12l_res_0x7f0ab640);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1831));
        }
        setCanceledOnTouchOutside(false);
    }
}
