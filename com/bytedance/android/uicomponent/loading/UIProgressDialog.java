package com.bytedance.android.uicomponent.loading;

import X.InterfaceC670450QBk;
import Y.ACListenerS57S0100000_20;
import Y.ARunnableS157S0200000_20;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class UIProgressDialog extends ProgressDialog {
    public InterfaceC670450QBk closeListener;
    public View closeView;
    public View.OnClickListener closeViewClickListener;
    public boolean mCloseViewVisible;
    public boolean mCreated;
    public CharSequence mMessage;
    public boolean mShowProgress;

    public void rotate() {
        View viewFindViewById = findViewById(R.id.progress);
        if (viewFindViewById == null) {
            return;
        }
        if (this.mShowProgress) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(4);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        ARunnableS157S0200000_20 aRunnableS157S0200000_20 = new ARunnableS157S0200000_20(this, circularProgressView, 9);
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            aRunnableS157S0200000_20.run();
        } else {
            if (circularProgressView == null) {
                return;
            }
            TimonTransmit.android_view_View_post(circularProgressView, aRunnableS157S0200000_20);
        }
    }

    public void setCloseViewClickListener(View.OnClickListener onClickListener) {
        this.closeViewClickListener = onClickListener;
    }

    public void setOnCloseListener(InterfaceC670450QBk interfaceC670450QBk) {
        this.closeListener = interfaceC670450QBk;
    }

    public void setShowProgress(boolean z) {
        this.mShowProgress = z;
    }

    public UIProgressDialog(Context context) {
        super(context, 3);
        this.mShowProgress = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismiss$1(CircularProgressView circularProgressView) {
        if (circularProgressView != null) {
            circularProgressView.LIZIZ();
        }
        super.dismiss();
        InterfaceC670450QBk interfaceC670450QBk = this.closeListener;
        if (interfaceC670450QBk != null) {
            interfaceC670450QBk.onClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        View.OnClickListener onClickListener = this.closeViewClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void setCLoseViewAlpha(float f) {
        View view;
        if (this.mCreated && (view = this.closeView) != null) {
            view.setAlpha(f);
        }
    }

    public void setProgress(String str) {
        ((TextView) findViewById(R.id.progress)).setText(str);
    }

    public void setCloseViewVisible(boolean z) {
        View view;
        int i;
        this.mCloseViewVisible = z;
        if (this.mCreated && (view = this.closeView) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d43f7);
        View viewFindViewById = findViewById(R.id.iv_close);
        this.closeView = viewFindViewById;
        if (this.mCloseViewVisible) {
            i = 0;
        } else {
            i = 8;
        }
        viewFindViewById.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.closeView, new ACListenerS57S0100000_20(this, 196));
        this.mCreated = true;
        setMessage(this.mMessage);
        setIndeterminate(false);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.ProgressDialog
    public void setIndeterminate(boolean z) {
        int i;
        super.setIndeterminate(z);
        if (this.mCreated) {
            CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
            if (circularProgressView != null) {
                circularProgressView.setIndeterminate(z);
            }
            View viewFindViewById = findViewById(R.id.progress);
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            viewFindViewById.setVisibility(i);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView;
        int i;
        super.setMessage(charSequence);
        if (this.mCreated && (textView = (TextView) findViewById(R.id.nhr)) != null) {
            textView.setText(charSequence);
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
        this.mMessage = charSequence;
    }

    @Override // android.app.ProgressDialog
    public void setProgress(int i) {
        super.setProgress(i);
        TextView textView = (TextView) findViewById(R.id.progress);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("%");
            textView.setText(StringBuilderCache.release(sb));
        }
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
        }
    }

    public UIProgressDialog(Context context, int i) {
        super(context, 3);
        this.mShowProgress = true;
    }

    public static UIProgressDialog show(Context context, String str) {
        UIProgressDialog uIProgressDialog = new UIProgressDialog(context, 3);
        uIProgressDialog.setCancelable(false);
        uIProgressDialog.setIndeterminate(false);
        uIProgressDialog.setMax(100);
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uIProgressDialog);
        }
        uIProgressDialog.setMessage(str);
        uIProgressDialog.rotate();
        return uIProgressDialog;
    }
}
