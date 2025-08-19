package com.ss.android.cert.manager.ablity;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes43.dex */
public interface ICertDialogDepend {

    public static class AlertDialogParams {
        public Context context;
        public String message;
        public String negativeLabel;
        public DialogInterface.OnClickListener negativeListener;
        public String positiveLabel;
        public DialogInterface.OnClickListener positiveListener;
        public String title;
    }

    boolean showAlertDialog(AlertDialogParams alertDialogParams);

    ICertLoadingDialog showLoading(Context context, String str);
}
