package com.ss.android.ugc.aweme.tools.subjectiveevaluation.view;

import X.InterfaceC1299220jnx;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CancelableLoadingDialog extends DmtLoadingDialog {
    public InterfaceC1299220jnx cancelCallback;

    public final InterfaceC1299220jnx getCancelCallback() {
        return this.cancelCallback;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        InterfaceC1299220jnx interfaceC1299220jnx = this.cancelCallback;
        if (interfaceC1299220jnx != null) {
            interfaceC1299220jnx.LIZ();
        }
    }

    public final void setCancelCallback(InterfaceC1299220jnx interfaceC1299220jnx) {
        this.cancelCallback = interfaceC1299220jnx;
    }

    @Override // com.ss.android.ugc.aweme.views.DmtLoadingDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelableLoadingDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelCallback = new InterfaceC1299220jnx() { // from class: X.0jnz
            @Override // X.InterfaceC1299220jnx
            public final void LIZ() {
            }
        };
    }
}
