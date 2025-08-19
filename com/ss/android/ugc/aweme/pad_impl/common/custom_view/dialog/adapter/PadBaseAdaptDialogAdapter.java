package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import android.content.Context;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadBaseAdaptDialogAdapter extends BottomSheetDialog implements InterfaceC2256481DDn {
    public InterfaceC2256481DDn mPadAdaptFragmentAdapter;

    public final InterfaceC2256481DDn getMPadAdaptFragmentAdapter() {
        return this.mPadAdaptFragmentAdapter;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        InterfaceC2256481DDn interfaceC2256481DDn = this.mPadAdaptFragmentAdapter;
        if (interfaceC2256481DDn != null) {
            interfaceC2256481DDn.executePadAdaptOperation();
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        C2256591DDy padAdaptDialogConfig;
        InterfaceC2256481DDn interfaceC2256481DDn = this.mPadAdaptFragmentAdapter;
        if (interfaceC2256481DDn == null || (padAdaptDialogConfig = interfaceC2256481DDn.getPadAdaptDialogConfig()) == null) {
            return new C2256591DDy(0, false, null, null, false, false, false, false, false, false, 4095);
        }
        return padAdaptDialogConfig;
    }

    public final void setMPadAdaptFragmentAdapter(InterfaceC2256481DDn interfaceC2256481DDn) {
        this.mPadAdaptFragmentAdapter = interfaceC2256481DDn;
    }

    public final void setPadAdaptFunctionForDialog(InterfaceC2256481DDn interfaceC2256481DDn) {
        this.mPadAdaptFragmentAdapter = interfaceC2256481DDn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadBaseAdaptDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
