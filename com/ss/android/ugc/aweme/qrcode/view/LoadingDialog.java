package com.ss.android.ugc.aweme.qrcode.view;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class LoadingDialog extends ProgressDialog {
    public ImageView mAnimationView;
    public Drawable mBackground;
    public boolean mCreated;
    public ImageView mDoneView;
    public CharSequence mMessage;
    public RotateAnimation mRotateAnimation;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ImageView imageView = this.mAnimationView;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        if (isShowing()) {
            dismiss();
        }
    }

    public void showDone() {
        this.mAnimationView.setVisibility(4);
        this.mDoneView.setVisibility(0);
    }

    public void showLoading() {
        ImageView imageView = this.mAnimationView;
        if (imageView != null) {
            imageView.clearAnimation();
            ((AnimationDrawable) this.mAnimationView.getDrawable()).start();
        }
    }

    public LoadingDialog(Context context) {
        super(context, 3);
    }

    public void setBackground(Drawable drawable) {
        View viewFindViewById;
        if (this.mCreated && (viewFindViewById = findViewById(R.id.root)) != null) {
            viewFindViewById.setBackground(new LayerDrawable(new Drawable[]{drawable, ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084279)}));
        }
        this.mBackground = drawable;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView;
        super.setMessage(charSequence);
        if (this.mCreated && (textView = (TextView) findViewById(R.id.nhr)) != null) {
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence);
            }
        }
        this.mMessage = charSequence;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2185);
        this.mCreated = true;
        this.mAnimationView = (ImageView) findViewById(R.id._05_res_0x7f0a0490);
        this.mDoneView = (ImageView) findViewById(R.id.f_8_res_0x7f0a2d07);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.dimAmount = 0.0f;
        getWindow().setAttributes(attributes);
        setMessage(this.mMessage);
        setIndeterminate(false);
        Drawable drawable = this.mBackground;
        if (drawable != null) {
            setBackground(drawable);
        }
    }

    public LoadingDialog(Context context, int i) {
        super(context, 3);
    }

    public static LoadingDialog show(Context context, String str) {
        LoadingDialog loadingDialog = new LoadingDialog(context, 3);
        loadingDialog.setCancelable(false);
        loadingDialog.setIndeterminate(false);
        loadingDialog.setMax(100);
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.LoadingDialog", "s", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        loadingDialog.setMessage(str);
        loadingDialog.showLoading();
        return loadingDialog;
    }
}
