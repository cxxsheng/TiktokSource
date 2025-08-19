package pub.devrel.easypermissions;

import X.C20625215gV;
import X.DialogInterfaceOnClickListenerC20624815gR;
import X.InterfaceC697402h7;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes38.dex */
public class RationaleDialogFragmentCompat extends AppCompatDialogFragment {
    public InterfaceC697402h7 mPermissionCallbacks;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mPermissionCallbacks = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() != null && (getParentFragment() instanceof InterfaceC697402h7)) {
            this.mPermissionCallbacks = (InterfaceC697402h7) getParentFragment();
        } else {
            if (!(context instanceof InterfaceC697402h7)) {
                return;
            }
            this.mPermissionCallbacks = (InterfaceC697402h7) context;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder;
        setCancelable(false);
        C20625215gV c20625215gV = new C20625215gV(getArguments());
        DialogInterfaceOnClickListenerC20624815gR dialogInterfaceOnClickListenerC20624815gR = new DialogInterfaceOnClickListenerC20624815gR(this, c20625215gV, this.mPermissionCallbacks);
        Context context = getContext();
        int i = c20625215gV.LIZJ;
        if (i > 0) {
            builder = new AlertDialog.Builder(context, i);
        } else {
            builder = new AlertDialog.Builder(context);
        }
        builder.setCancelable(false);
        builder.setPositiveButton(c20625215gV.LIZ, dialogInterfaceOnClickListenerC20624815gR);
        builder.setNegativeButton(c20625215gV.LIZIZ, dialogInterfaceOnClickListenerC20624815gR);
        builder.setMessage(c20625215gV.LJ);
        return builder.create();
    }

    public void showAllowingStateLoss(FragmentManager fragmentManager, String str) {
        if (fragmentManager.isStateSaved()) {
            return;
        }
        show(fragmentManager, str);
    }

    public static RationaleDialogFragmentCompat newInstance(String str, String str2, String str3, int i, int i2, String[] strArr) {
        RationaleDialogFragmentCompat rationaleDialogFragmentCompat = new RationaleDialogFragmentCompat();
        rationaleDialogFragmentCompat.setArguments(new C20625215gV(str2, str3, str, i, i2, strArr).LIZ());
        return rationaleDialogFragmentCompat;
    }
}
