package com.google.android.material.bottomsheet;

import X.InterfaceC2256481DDn;
import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.ss.android.ugc.aweme.lancet.pad.PadLancet;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;

/* loaded from: classes14.dex */
public class BottomSheetDialogFragment extends AppCompatDialogFragment {
    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return com_google_android_material_bottomsheet_BottomSheetDialogFragment_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreateDialog(this, bundle);
    }

    public Dialog com_google_android_material_bottomsheet_BottomSheetDialogFragment__onCreateDialog$___twin___(Bundle bundle) {
        return new BottomSheetDialog(getContext(), getTheme());
    }

    public static Dialog com_google_android_material_bottomsheet_BottomSheetDialogFragment_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreateDialog(BottomSheetDialogFragment bottomSheetDialogFragment, Bundle bundle) {
        Dialog dialogLJIILJJIL;
        InterfaceC2256481DDn padDialogAdapter = PadLancet.getPadDialogAdapter(bottomSheetDialogFragment);
        if (padDialogAdapter != null && PadCustomViewServiceImpl.LIZIZ().LJIIJJI(padDialogAdapter) && (dialogLJIILJJIL = PadCustomViewServiceImpl.LIZIZ().LJIILJJIL(padDialogAdapter, bottomSheetDialogFragment)) != null) {
            return dialogLJIILJJIL;
        }
        return bottomSheetDialogFragment.com_google_android_material_bottomsheet_BottomSheetDialogFragment__onCreateDialog$___twin___(bundle);
    }
}
