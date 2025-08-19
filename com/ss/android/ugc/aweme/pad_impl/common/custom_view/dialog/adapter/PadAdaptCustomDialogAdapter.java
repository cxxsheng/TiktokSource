package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.InterfaceC2256481DDn;
import X.InterfaceC2256511DDq;
import android.content.Context;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadAdaptCustomDialogAdapter extends PadBaseAdaptDialogAdapter implements InterfaceC2256511DDq {
    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        InterfaceC2256511DDq interfaceC2256511DDq;
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if ((mPadAdaptFragmentAdapter instanceof InterfaceC2256511DDq) && (interfaceC2256511DDq = (InterfaceC2256511DDq) mPadAdaptFragmentAdapter) != null) {
            return interfaceC2256511DDq.getPadAdaptMaxHeight(currentPageSize);
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptCustomDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
