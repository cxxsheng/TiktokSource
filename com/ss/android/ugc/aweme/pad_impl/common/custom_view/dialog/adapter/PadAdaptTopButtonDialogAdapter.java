package com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.adapter;

import X.InterfaceC2256481DDn;
import X.InterfaceC2256531DDs;
import android.content.Context;
import androidx.core.view.ViewCompat;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class PadAdaptTopButtonDialogAdapter extends PadBaseAdaptDialogAdapter implements InterfaceC2256531DDs {
    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // X.InterfaceC2256531DDs
    public Pair<Function0<Unit>, Function0<Unit>> getDialogButtonCallback() {
        InterfaceC2256531DDs interfaceC2256531DDs;
        Pair<Function0<Unit>, Function0<Unit>> dialogButtonCallback;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if (!(mPadAdaptFragmentAdapter instanceof InterfaceC2256531DDs) || (interfaceC2256531DDs = (InterfaceC2256531DDs) mPadAdaptFragmentAdapter) == null || (dialogButtonCallback = interfaceC2256531DDs.getDialogButtonCallback()) == null) {
            return new Pair<>(null, null);
        }
        return dialogButtonCallback;
    }

    @Override // X.InterfaceC2256531DDs
    public Pair<String, String> getDialogButtonText() {
        InterfaceC2256531DDs interfaceC2256531DDs;
        Pair<String, String> dialogButtonText;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if (!(mPadAdaptFragmentAdapter instanceof InterfaceC2256531DDs) || (interfaceC2256531DDs = (InterfaceC2256531DDs) mPadAdaptFragmentAdapter) == null || (dialogButtonText = interfaceC2256531DDs.getDialogButtonText()) == null) {
            return new Pair<>("", "");
        }
        return dialogButtonText;
    }

    @Override // X.InterfaceC2256531DDs
    public Pair<Integer, Integer> getDialogButtonColor() {
        InterfaceC2256531DDs interfaceC2256531DDs;
        Pair<Integer, Integer> dialogButtonColor;
        InterfaceC2256481DDn mPadAdaptFragmentAdapter = getMPadAdaptFragmentAdapter();
        if (!(mPadAdaptFragmentAdapter instanceof InterfaceC2256531DDs) || (interfaceC2256531DDs = (InterfaceC2256531DDs) mPadAdaptFragmentAdapter) == null || (dialogButtonColor = interfaceC2256531DDs.getDialogButtonColor()) == null) {
            return new Pair<>(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        }
        return dialogButtonColor;
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadAdaptTopButtonDialogAdapter(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
