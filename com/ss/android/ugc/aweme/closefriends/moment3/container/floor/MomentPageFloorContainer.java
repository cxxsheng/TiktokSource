package com.ss.android.ugc.aweme.closefriends.moment3.container.floor;

import X.C03L5;
import X.C1403610mWK;
import X.C983003m5;
import X.InterfaceC1403230mVi;
import X.InterfaceC1403590mWI;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageFloorContainer {
    public final InterfaceC1403230mVi LIZ;

    public MomentPageFloorContainer(InterfaceC1403230mVi momentPageContext, MomentPageFloorViewModel momentPageFloorViewModel) {
        C983003m5<C1403610mWK> c983003m5;
        Intrinsics.checkNotNullParameter(momentPageContext, "momentPageContext");
        this.LIZ = momentPageContext;
        if (momentPageFloorViewModel != null && (c983003m5 = momentPageFloorViewModel.h) != null) {
            c983003m5.observeForever(new C03L5(new ALambdaS913S0100000_29(this, 131)));
        }
    }

    public final void LIZ(int i, InterfaceC1403590mWI interfaceC1403590mWI, InterfaceC1403590mWI interfaceC1403590mWI2, boolean z) {
        ViewGroup viewGroup;
        Fragment fragmentLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction;
        AppCompatActivity appCompatActivityActivity = this.LIZ.LIZLLL().activity();
        if (appCompatActivityActivity != null && (viewGroup = (ViewGroup) appCompatActivityActivity.findViewById(i)) != null) {
            FragmentManager fragmentManager = this.LIZ.LIZLLL().fragmentManager();
            if (fragmentManager == null || (fragmentLIZ = fragmentManager.findFragmentByTag(interfaceC1403590mWI2.tag())) == null) {
                fragmentLIZ = interfaceC1403590mWI2.LIZ(viewGroup);
            }
            FragmentManager fragmentManager2 = this.LIZ.LIZLLL().fragmentManager();
            if (fragmentManager2 != null && (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) != null) {
                if (z) {
                    if (interfaceC1403590mWI != null) {
                        interfaceC1403590mWI.LIZJ(fragmentTransactionBeginTransaction, true, interfaceC1403590mWI2);
                    }
                    interfaceC1403590mWI2.LIZJ(fragmentTransactionBeginTransaction, false, interfaceC1403590mWI2);
                }
                fragmentTransactionBeginTransaction.replace(i, fragmentLIZ, interfaceC1403590mWI2.tag());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
