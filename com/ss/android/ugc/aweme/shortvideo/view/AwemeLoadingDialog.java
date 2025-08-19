package com.ss.android.ugc.aweme.shortvideo.view;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes22.dex */
public class AwemeLoadingDialog extends AwemeProgressDialog {
    public AwemeLoadingDialog(Context context) {
        super(context);
    }

    public AwemeLoadingDialog(Context context, int i) {
        super(context, i);
        setShowProgress(false);
    }

    public static AwemeLoadingDialog show(Context context, String str) {
        if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            AwemeLoadingDialog awemeLoadingDialog = new AwemeLoadingDialog(context, 3);
            awemeLoadingDialog.setCancelable(false);
            awemeLoadingDialog.setIndeterminate(false);
            awemeLoadingDialog.setMax(100);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(awemeLoadingDialog);
            awemeLoadingDialog.setContentView(R.layout.__res_0x7f0d1f39);
            awemeLoadingDialog.setMessage(str);
            awemeLoadingDialog.rotate();
            return awemeLoadingDialog;
        }
        return null;
    }
}
