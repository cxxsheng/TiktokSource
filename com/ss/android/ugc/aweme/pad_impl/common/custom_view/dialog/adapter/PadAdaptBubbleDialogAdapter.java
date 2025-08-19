package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.C1DE8;
import X.InterfaceC2256481DDn;
import android.content.Context;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadAdaptBubbleDialogAdapter extends PadBaseAdaptDialogAdapter implements C1DE8 {
    @Override // X.C1DE8
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        C1DE8 c1de8;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if (!(mPadAdaptFragmentAdapter instanceof C1DE8) || (c1de8 = (C1DE8) mPadAdaptFragmentAdapter) == null) {
            return null;
        }
        return c1de8.getPadBubbleAnchorConfig();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptBubbleDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
