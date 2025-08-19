package com.ss.android.ugc.aweme.commercialize.views.bottomdialog;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes38.dex */
public abstract class AdBottomDialog extends AppCompatDialog {
    public abstract int getLayoutId();

    public AdBottomDialog(Context context) {
        super(context, R.style.__res_0x7f12028c);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
    }
}
