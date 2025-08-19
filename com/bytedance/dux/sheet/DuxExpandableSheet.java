package com.bytedance.dux.sheet;

import android.app.Dialog;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes23.dex */
public class DuxExpandableSheet extends DuxSheet {
    @Override // com.bytedance.dux.sheet.DuxSheet, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DuxBottomSheetDialog duxBottomSheetDialog = new DuxBottomSheetDialog(requireContext(), R.style.__res_0x7f120294);
        duxBottomSheetDialog.setDismissWithAnimation(false);
        duxBottomSheetDialog.getBehavior().setSkipCollapsed(true);
        duxBottomSheetDialog.getBehavior().setFitToContents(true);
        duxBottomSheetDialog.setIs69Expandable(true);
        return duxBottomSheetDialog;
    }
}
