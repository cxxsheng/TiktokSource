package com.ss.android.ugc.aweme.account.business.ui;

import X.InterfaceC797900VBp;
import android.content.Context;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BlockCancelBottomSheetDialog extends BottomSheetDialog {
    public final InterfaceC797900VBp cancelListener;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockCancelBottomSheetDialog(Context context, int i, InterfaceC797900VBp interfaceC797900VBp) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
