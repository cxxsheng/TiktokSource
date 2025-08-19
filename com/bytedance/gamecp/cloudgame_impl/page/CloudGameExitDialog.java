package com.bytedance.gamecp.cloudgame_impl.page;

import X.C1282904tM;
import X.InterfaceC1659206Ux;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CloudGameExitDialog extends DialogFragment {
    public InterfaceC1659206Ux action;
    public boolean clickButtonDismiss;
    public String leftButtonTxt;
    public String message;
    public String rightButtonTxt;

    public final InterfaceC1659206Ux getAction() {
        return this.action;
    }

    public final boolean getClickButtonDismiss() {
        return this.clickButtonDismiss;
    }

    public final String getLeftButtonTxt() {
        return this.leftButtonTxt;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRightButtonTxt() {
        return this.rightButtonTxt;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout((int) C1282904tM.LIZ(getContext(), 280.0f), -2);
        }
    }

    public final void setAction(InterfaceC1659206Ux interfaceC1659206Ux) {
        this.action = interfaceC1659206Ux;
    }

    public final void setClickButtonDismiss(boolean z) {
        this.clickButtonDismiss = z;
    }

    public final void setLeftButtonTxt(String str) {
        this.leftButtonTxt = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setRightButtonTxt(String str) {
        this.rightButtonTxt = str;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1659206Ux interfaceC1659206Ux;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.clickButtonDismiss && (interfaceC1659206Ux = this.action) != null) {
            interfaceC1659206Ux.onCancel();
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) C1282904tM.LIZ(view.getContext(), 280.0f);
                layoutParams.height = -2;
            }
            view.requestLayout();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h1z);
        String str = "";
        if (textView != null) {
            String str2 = this.message;
            if (str2 == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2kg_res_0x7f0ab9b0);
        if (textView2 != null) {
            String str3 = this.leftButtonTxt;
            if (str3 == null) {
                str3 = "退出";
            }
            textView2.setText(str3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2kg_res_0x7f0ab9b0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 266));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._262_res_0x7f0abd3f);
        if (textView3 != null) {
            String str4 = this.rightButtonTxt;
            if (str4 != null) {
                str = str4;
            }
            textView3.setText(str);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._262_res_0x7f0abd3f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(this, 267));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d136e, viewGroup, false);
    }
}
