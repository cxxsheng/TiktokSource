package dagger.android.support;

import X.C2214761BfT;
import X.C2214771BfU;
import X.InterfaceC2214751BfS;
import X.InterfaceC777600UVn;
import android.content.Context;
import androidx.fragment.app.DialogFragment;

/* loaded from: classes43.dex */
public abstract class DaggerDialogFragment extends DialogFragment implements InterfaceC2214751BfS {
    public C2214761BfT<Object> androidInjector;

    @Override // X.InterfaceC2214751BfS
    public InterfaceC777600UVn<Object> androidInjector() {
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C2214771BfU.LIZ(this);
        super.onAttach(context);
    }
}
