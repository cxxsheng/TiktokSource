package com.ss.android.ugc.tools.view.style;

import Y.ARunnableS356S0100000_20;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.view.widget.CircularProgressView;

/* loaded from: classes14.dex */
public class StyleProgressDialog extends ProgressDialog implements DialogInterface.OnKeyListener {
    public Drawable mBackground;
    public boolean mCreated;
    public CharSequence mMessage;
    public boolean mShowProgress;
    public String mTipContent;
    public Handler uiHandler;

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismiss$0() {
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(R.id.kf__res_0x7f0a4712);
        if (circularProgressView != null) {
            circularProgressView.LIZJ();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ARunnableS356S0100000_20 aRunnableS356S0100000_20 = new ARunnableS356S0100000_20(this, 9);
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            aRunnableS356S0100000_20.run();
        } else {
            this.uiHandler.post(aRunnableS356S0100000_20);
        }
    }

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

    public void setShowProgress(boolean z) {
        this.mShowProgress = z;
    }

    public void setProgress(String str) {
        ((TextView) findViewById(R.id.progress)).setText(str);
    }

    public StyleProgressDialog(Context context) {
        super(context, 3);
        this.mShowProgress = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StyleProgressDialog_<init>_uiHandler");
        this.uiHandler = transmitHandler;
    }

    private void setTipContent(String str) {
        TextView textView;
        if (this.mCreated && (textView = (TextView) findViewById(R.id._0k0_res_0x7f0aad20)) != null && str != null && str.length() == 0) {
            textView.setText(str);
            textView.setVisibility(0);
        }
        this.mTipContent = str;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3740);
        this.mCreated = true;
        setMessage(this.mMessage);
        setIndeterminate(false);
        setTipContent(this.mTipContent);
        Drawable drawable = this.mBackground;
        if (drawable != null) {
            setBackground(drawable);
        }
        setOnKeyListener(this);
    }

    public void setBackground(Drawable drawable) {
        View viewFindViewById;
        if (this.mCreated && (viewFindViewById = findViewById(R.id.root)) != null) {
            viewFindViewById.setBackground(new LayerDrawable(new Drawable[]{drawable, ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085ef7)}));
        }
        this.mBackground = drawable;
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

    public StyleProgressDialog(Context context, int i) {
        super(context, 3);
        this.mShowProgress = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StyleProgressDialog_<init>_uiHandler");
        this.uiHandler = transmitHandler;
    }

    public static StyleProgressDialog show(Context context, String str) {
        StyleProgressDialog styleProgressDialog = new StyleProgressDialog(context, 3);
        styleProgressDialog.setCancelable(false);
        styleProgressDialog.setIndeterminate(false);
        styleProgressDialog.setMax(100);
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(styleProgressDialog);
        }
        styleProgressDialog.setMessage(str);
        styleProgressDialog.rotate();
        return styleProgressDialog;
    }

    public static StyleProgressDialog show(Context context, String str, String str2) {
        StyleProgressDialog styleProgressDialog = new StyleProgressDialog(context, 3);
        styleProgressDialog.setCancelable(false);
        styleProgressDialog.setIndeterminate(false);
        styleProgressDialog.setMax(100);
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(styleProgressDialog);
        }
        styleProgressDialog.setMessage(str);
        styleProgressDialog.setTipContent(str2);
        styleProgressDialog.rotate();
        return styleProgressDialog;
    }
}
