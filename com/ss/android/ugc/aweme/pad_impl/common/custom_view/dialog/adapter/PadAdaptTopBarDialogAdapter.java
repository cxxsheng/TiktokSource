package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.InterfaceC2256481DDn;
import X.InterfaceC2256521DDr;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadAdaptTopBarDialogAdapter extends PadAdaptCustomDialogAdapter implements InterfaceC2256521DDr {
    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        InterfaceC2256521DDr interfaceC2256521DDr;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if ((mPadAdaptFragmentAdapter instanceof InterfaceC2256521DDr) && (interfaceC2256521DDr = (InterfaceC2256521DDr) mPadAdaptFragmentAdapter) != null) {
            return interfaceC2256521DDr.isNeedTopBar();
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptTopBarDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
