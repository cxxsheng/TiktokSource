package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C0XVK;
import X.C0XVL;
import X.C0XVN;
import X.C0XVX;
import X.C0XZ1;
import X.C0XZ2;
import X.C1175204bz;
import X.C1CI9;
import X.C817760Vvn;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleCloseBtn extends C0XZ1 {
    public C0XVK e;
    public C1CI9 f;
    public C1CI9 g;
    public boolean h;

    @Override // X.C0XZ1
    public final void LJIJ() {
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.CLOSE_BTN;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        if (!LJIILJJIL() && !LJIILL() && IPadMultiScreenDelegate.INSTANCE.LIZ() && this.h) {
            return true;
        }
        return false;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        LiveData<C0XZ2> liveDataLJJI;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        this.f = C1CI9.LIZ(R.drawable.__res_0x7f085057, fragmentActivityLIZJ);
        this.g = C1CI9.LIZ(R.drawable.__res_0x7f085059, fragmentActivityLIZJ);
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "full_icon";
        c0xvl.LIZLLL = this.g;
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f1170df));
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk, new ALambdaS904S0100000_20(this, 276));
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJI(LJI().LJIIL()) && !LJIILL() && (liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivityLIZJ)) != null) {
            liveDataLJJI.observe(LJII(), new C1175204bz(new ALambdaS493S0200000_20(fragmentActivityLIZJ, this, 78)));
        }
    }

    @Override // X.C0XZ1
    public final void LJIJI(float f, int i) {
        C0XVN.LIZ(i, f, this.e, this.f, this.g);
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        C0XVK c0xvk;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (C0XVX.LIZ[event.ordinal()] == 1 && (c0xvk = this.e) != null) {
            c0xvk.setIconDrawable(this.g);
        }
    }

    @Override // X.C0XZ1
    public final void LJIIZILJ(float f, int i, int i2) {
        LJIJI(f, i);
    }
}
