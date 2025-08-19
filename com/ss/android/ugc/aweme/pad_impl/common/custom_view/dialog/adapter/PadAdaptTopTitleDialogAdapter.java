package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.C1DE1;
import X.C1DEA;
import X.InterfaceC2256481DDn;
import android.content.Context;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadAdaptTopTitleDialogAdapter extends PadBaseAdaptDialogAdapter implements C1DE1 {
    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // X.C1DE1
    public C1DEA getPadSubTitleConfig() {
        C1DE1 c1de1;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if ((mPadAdaptFragmentAdapter instanceof C1DE1) && (c1de1 = (C1DE1) mPadAdaptFragmentAdapter) != null) {
            c1de1.getPadSubTitleConfig();
        }
        return null;
    }

    @Override // X.C1DE1
    public C1DEA getPadTitleConfig() {
        C1DE1 c1de1;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if ((mPadAdaptFragmentAdapter instanceof C1DE1) && (c1de1 = (C1DE1) mPadAdaptFragmentAdapter) != null) {
            c1de1.getPadTitleConfig();
        }
        return null;
    }

    @Override // X.C1DE1
    public boolean isShowPadTopCloseButton() {
        C1DE1 c1de1;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if ((mPadAdaptFragmentAdapter instanceof C1DE1) && (c1de1 = (C1DE1) mPadAdaptFragmentAdapter) != null) {
            return c1de1.isShowPadTopCloseButton();
        }
        return false;
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptTopTitleDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
