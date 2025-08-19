package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C0X1W;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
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
            C0X1W.LIZJ(awemeLoadingDialog);
            awemeLoadingDialog.setContentView(R.layout.__res_0x7f0d038d);
            awemeLoadingDialog.setMessage(str);
            awemeLoadingDialog.rotate();
            return awemeLoadingDialog;
        }
        return null;
    }
}
