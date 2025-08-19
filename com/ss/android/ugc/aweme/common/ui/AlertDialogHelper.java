package com.ss.android.ugc.aweme.common.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes44.dex */
public class AlertDialogHelper {
    public final AlertDialog.Builder LIZ;

    public AlertDialog show() {
        return GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(this.LIZ);
    }

    public AlertDialogHelper(Context context) {
        this.LIZ = new AlertDialog.Builder(context, R.style.__res_0x7f1206fd);
    }

    public void setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        this.LIZ.setAdapter(listAdapter, onClickListener);
    }

    public void setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        this.LIZ.setItems(charSequenceArr, onClickListener);
    }
}
