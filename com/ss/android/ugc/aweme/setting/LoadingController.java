package com.ss.android.ugc.aweme.setting;

import android.app.Dialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.ui.LoginAuthLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes49.dex */
public final class LoadingController {
    public static final Companion Companion = new Companion();
    public Context context;
    public Dialog loadingDialog;
    public int mCurrentLoadingStatus = 4;

    public static final class Companion {
    }

    public final Context getContext() {
        return this.context;
    }

    public final Dialog getLoadingDialog() {
        return this.loadingDialog;
    }

    public final boolean isFailed() {
        if (this.mCurrentLoadingStatus == 0) {
            return true;
        }
        return false;
    }

    public final boolean isLoading() {
        if (this.mCurrentLoadingStatus == 1) {
            return true;
        }
        return false;
    }

    public final void unBindContext() {
        this.context = null;
        this.loadingDialog = null;
    }

    public final boolean isLoaded() {
        if (this.mCurrentLoadingStatus == 2) {
            return true;
        }
        return false;
    }

    public final void setStatusFailed() {
        this.mCurrentLoadingStatus = 0;
        Dialog dialog = this.loadingDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void setStatusLoaded() {
        this.mCurrentLoadingStatus = 2;
        Dialog dialog = this.loadingDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void bindContext(Context context) {
        this.context = context;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setLoadingDialog(Dialog dialog) {
        this.loadingDialog = dialog;
    }

    public final void setStatusLoading(long j) {
        this.mCurrentLoadingStatus = 1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoadingController_setStatusLoading");
        transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.setting.LoadingController.setStatusLoading.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context;
                LoadingController loadingController = LoadingController.this;
                if (loadingController.mCurrentLoadingStatus == 1) {
                    if (loadingController.getLoadingDialog() == null && (context = LoadingController.this.getContext()) != null) {
                        LoadingController.this.setLoadingDialog(new LoginAuthLoadingDialog(context));
                    }
                    Dialog loadingDialog = LoadingController.this.getLoadingDialog();
                    if (loadingDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
                        return;
                    }
                    return;
                }
                Dialog loadingDialog2 = loadingController.getLoadingDialog();
                if (loadingDialog2 == null) {
                    return;
                }
                loadingDialog2.dismiss();
            }
        }, j);
    }
}
