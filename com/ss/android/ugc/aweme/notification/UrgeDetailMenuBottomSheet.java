package com.ss.android.ugc.aweme.notification;

import X.C1008460cEz;
import X.C800350VLa;
import X.C809390ViI;
import X.InterfaceC809380ViH;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS8S0010000_9;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UrgeDetailMenuBottomSheet extends BottomSheetDialogFragment {
    public static final C809390ViI Companion = new Object() { // from class: X.0ViI
    };
    public InterfaceC809380ViH infoHost;

    public final InterfaceC809380ViH getInfoHost() {
        return this.infoHost;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.infoHost = null;
    }

    public final void setInfoHost(InterfaceC809380ViH interfaceC809380ViH) {
        this.infoHost = interfaceC809380ViH;
    }

    public final void setUrgeBlockStatus(boolean z) {
        int i;
        InterfaceC809380ViH interfaceC809380ViH = this.infoHost;
        if (interfaceC809380ViH == null) {
            return;
        }
        C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
        WeakHandler weakHandlerLIZJ = interfaceC809380ViH.LIZJ();
        ACallableS8S0010000_9 aCallableS8S0010000_9 = new ACallableS8S0010000_9(z, 0);
        if (z) {
            interfaceC809380ViH.LIZIZ();
            i = 1;
        } else {
            interfaceC809380ViH.LIZ();
            i = 2;
        }
        c1008460cEzLIZIZ.LIZ(weakHandlerLIZJ, aCallableS8S0010000_9, i);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        InterfaceC809380ViH interfaceC809380ViH = this.infoHost;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C800350VLa c800350VLa = new C800350VLa(fragmentActivityRequireActivity);
        if (interfaceC809380ViH != null) {
            if (interfaceC809380ViH.LIZLLL()) {
                c800350VLa.LIZ(R.string.__res_0x7f11b5a1, new ACListenerS40S0100000_2(this, 3250));
            } else {
                c800350VLa.LIZ(R.string.__res_0x7f11b58f, new ACListenerS40S0100000_2(this, 3251));
            }
        }
        c800350VLa.LIZ(R.string.__res_0x7f11b59c, new ACListenerS40S0100000_2(this, 3252));
        c800350VLa.LJ(R.string.__res_0x7f110ebe);
        return new DmtBottomDialog(c800350VLa);
    }
}
