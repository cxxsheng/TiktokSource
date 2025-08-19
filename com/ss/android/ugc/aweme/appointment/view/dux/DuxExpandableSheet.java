package com.ss.android.ugc.aweme.appointment.view.dux;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class DuxExpandableSheet extends BottomSheetDialogFragment {
    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.059x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(R.style.__res_0x7f12093c);
                        }
                    }
                }, 300L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app11.v.du.dux14", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DuxBottomSheetDialog duxBottomSheetDialog = new DuxBottomSheetDialog(requireContext(), R.style.__res_0x7f120937);
        duxBottomSheetDialog.setDismissWithAnimation(false);
        duxBottomSheetDialog.getBehavior().setSkipCollapsed(true);
        duxBottomSheetDialog.getBehavior().setFitToContents(true);
        duxBottomSheetDialog.setIs69Expandable(true);
        return duxBottomSheetDialog;
    }
}
