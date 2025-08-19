package com.ss.android.ugc.aweme.dsp.playlist.base;

import X.C2189431Afi;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class MusicLoadingDialog extends AppCompatDialog {
    public final int messageResId;

    public final int getMessageResId() {
        return this.messageResId;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2429);
        TextView textView = (TextView) findViewById(R.id._2qa_res_0x7f0aba9e);
        if (textView != null) {
            textView.setText(getContext().getText(this.messageResId));
        }
        setCancelable(false);
        View viewFindViewById = findViewById(R.id.dqa);
        if (viewFindViewById != null) {
            C2189431Afi.LIZLLL(R.color.__res_0x7f0601d2, viewFindViewById);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicLoadingDialog(Context context, int i, int i2) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.messageResId = i2;
    }
}
