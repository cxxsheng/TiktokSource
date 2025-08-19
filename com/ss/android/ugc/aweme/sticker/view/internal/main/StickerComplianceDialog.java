package com.ss.android.ugc.aweme.sticker.view.internal.main;

import X.AnonymousClass0594;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes23.dex */
public final class StickerComplianceDialog extends AppCompatDialog {
    public TextView confirmView;
    public AnonymousClass0594 onConfirmedListener;

    public StickerComplianceDialog(Context context) {
        super(context);
    }

    public final void setOnConfirmedListener(AnonymousClass0594 anonymousClass0594) {
        this.onConfirmedListener = anonymousClass0594;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        setContentView(R.layout.__res_0x7f0d1ef6);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(getContext().getResources().getDrawable(R.color.__res_0x7f061c39));
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window2.setAttributes(attributes);
        }
        TextView textView = (TextView) findViewById(R.id.evd);
        this.confirmView = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4068));
        }
    }
}
