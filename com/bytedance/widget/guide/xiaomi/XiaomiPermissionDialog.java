package com.bytedance.widget.guide.xiaomi;

import X.C1116940f3x;
import X.C1117160f4J;
import X.InterfaceC1117170f4K;
import Y.ACListenerS62S0100000_25;
import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XiaomiPermissionDialog extends DialogFragment {
    public static final C1116940f3x Companion = new Object() { // from class: X.0f3x
    };
    public boolean autoDismissed;
    public C1117160f4J config;
    public InterfaceC1117170f4K listener;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.listener = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.transparent);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int dp = getDp(12);
                marginLayoutParams.setMargins(dp, 0, dp, dp);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    public final int getDp(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), com.ss.android.ugc.aweme.R.style.__res_0x7f1205d3);
        dialog.setCanceledOnTouchOutside(true);
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1117170f4K interfaceC1117170f4K;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.autoDismissed && (interfaceC1117170f4K = this.listener) != null) {
            interfaceC1117170f4K.onCancel();
        }
        super.onDismiss(dialog);
    }

    /* renamed from: onViewCreated$lambda-2, reason: not valid java name */
    public static final void m674onViewCreated$lambda2(XiaomiPermissionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.autoDismissed = true;
        InterfaceC1117170f4K interfaceC1117170f4K = this$0.listener;
        if (interfaceC1117170f4K != null) {
            interfaceC1117170f4K.LIZIZ();
        }
        this$0.dismiss();
    }

    /* renamed from: onViewCreated$lambda-3, reason: not valid java name */
    public static final void m675onViewCreated$lambda3(XiaomiPermissionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.autoDismissed = true;
        InterfaceC1117170f4K interfaceC1117170f4K = this$0.listener;
        if (interfaceC1117170f4K != null) {
            interfaceC1117170f4K.LIZJ();
        }
        this$0.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._2qm_res_0x7f0abaaa);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._1i0_res_0x7f0ab328);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.b96);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.b98);
        C1117160f4J c1117160f4J = this.config;
        String str5 = "权限提示";
        if (c1117160f4J != null && (str4 = c1117160f4J.LIZ) != null) {
            str5 = str4;
        }
        textView.setText(str5);
        C1117160f4J c1117160f4J2 = this.config;
        String str6 = "请允许权限以正常使用功能";
        if (c1117160f4J2 != null && (str3 = c1117160f4J2.LIZIZ) != null) {
            str6 = str3;
        }
        textView2.setText(str6);
        C1117160f4J c1117160f4J3 = this.config;
        String str7 = "拒绝";
        if (c1117160f4J3 != null && (str2 = c1117160f4J3.LIZLLL) != null) {
            str7 = str2;
        }
        textView3.setText(str7);
        C1117160f4J c1117160f4J4 = this.config;
        String str8 = "去设置";
        if (c1117160f4J4 != null && (str = c1117160f4J4.LIZJ) != null) {
            str8 = str;
        }
        textView4.setText(str8);
        InterfaceC1117170f4K interfaceC1117170f4K = this.listener;
        if (interfaceC1117170f4K != null) {
            interfaceC1117170f4K.LIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS62S0100000_25(this, 9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS62S0100000_25(this, 10));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d43ee, viewGroup, false);
    }
}
