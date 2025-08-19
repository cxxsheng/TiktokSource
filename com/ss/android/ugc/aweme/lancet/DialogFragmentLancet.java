package com.ss.android.ugc.aweme.lancet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class DialogFragmentLancet {
    public void onViewStateRestored(Bundle bundle) {
        try {
            Origin.callVoid();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.DialogFragmentLancet", "ovsta1res17", "java/lang/IllegalStateException", ProfileManager.VERSION);
            DialogFragment dialogFragment = (DialogFragment) This.get();
            StringBuilder sb = new StringBuilder("DialogFragment: ");
            sb.append(dialogFragment);
            sb.append(", class: ");
            sb.append(dialogFragment.getClass().getName());
            Dialog dialog = dialogFragment.getDialog();
            if (dialog != null) {
                sb.append(", dialog: ");
                sb.append(dialog);
                sb.append(", class: ");
                sb.append(dialog.getClass().getName());
            }
            throw new IllegalStateException(sb.toString(), e);
        }
    }
}
