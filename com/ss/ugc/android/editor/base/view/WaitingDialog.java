package com.ss.ugc.android.editor.base.view;

import X.C0SW2;
import X.C721200SAp;
import X.InterfaceC721210SAq;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class WaitingDialog extends DialogFragment {
    public static final C721200SAp Companion = new Object() { // from class: X.0SAp
    };
    public Function0<Unit> cancelCallback;
    public InterfaceC721210SAq dismissListener;
    public TextView progressText;
    public String progressTip;
    public TextCircleProgress progressView;

    public final void setDismissListener(InterfaceC721210SAq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final Function0<Unit> getCancelCallback() {
        return this.cancelCallback;
    }

    public final String getProgressTip() {
        return this.progressTip;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.width = C0SW2.LIZ(104.0f);
            attributes.height = C0SW2.LIZ(88.0f);
            window.setAttributes(attributes);
        }
    }

    public final void setCancelCallback(Function0<Unit> function0) {
        this.cancelCallback = function0;
    }

    public final void setProgress(int i) {
        TextCircleProgress textCircleProgress = this.progressView;
        if (textCircleProgress != null) {
            textCircleProgress.setProgress(i);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Function0<Unit> function0 = this.cancelCallback;
        if (function0 != null) {
            function0.invoke();
        }
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    public final void setProgressTip(String str) {
        this.progressTip = str;
        TextView textView = this.progressText;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        TextView textView;
        TextCircleProgress textCircleProgress;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
            View viewInflate = layoutInflater.inflate(R.layout.__res_0x7f0d2bf7, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u25), new ACListenerS40S0100000_2(this, 4493));
            this.progressView = (TextCircleProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_6_res_0x7f0aab68);
            this.progressText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u3e);
            TextCircleProgress textCircleProgress2 = this.progressView;
            if (textCircleProgress2 != null) {
                textCircleProgress2.setProgress(0);
            }
            if (getResources().getConfiguration().fontScale > 1.0f && (textCircleProgress = this.progressView) != null) {
                textCircleProgress.setProgressTextSize(C0SW2.LIZ(13.0f));
            }
            String str = this.progressTip;
            if (str != null && (textView = this.progressText) != null) {
                textView.setText(str);
            }
            builder.setView(viewInflate);
            AlertDialog alertDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            alertDialogCreate.setCanceledOnTouchOutside(false);
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            Window window2 = alertDialogCreate.getWindow();
            if (window2 != null) {
                window2.setDimAmount(0.0f);
            }
            alertDialogCreate.requestWindowFeature(1);
            return alertDialogCreate;
        }
        throw new IllegalStateException("Activity cannot be null");
    }
}
