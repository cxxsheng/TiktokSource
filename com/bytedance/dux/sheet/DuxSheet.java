package com.bytedance.dux.sheet;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class DuxSheet extends BottomSheetDialogFragment {
    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DuxBottomSheetDialog duxBottomSheetDialog = new DuxBottomSheetDialog(requireContext(), R.style.__res_0x7f120294);
        duxBottomSheetDialog.getBehavior().setSkipCollapsed(true);
        BottomSheetBehavior<FrameLayout> behavior = duxBottomSheetDialog.getBehavior();
        Context context = duxBottomSheetDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        behavior.setPeekHeight(DuxUnitExtensionKt.LIZIZ(context));
        return duxBottomSheetDialog;
    }
}
