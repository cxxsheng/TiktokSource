package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.C1D8O;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadAdaptInnerCloseDialogAdapter extends PadBaseAdaptDialogAdapter implements C1D8O {
    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptInnerCloseDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
