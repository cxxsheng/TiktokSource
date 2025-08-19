package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C0XVK;
import X.C0XVL;
import X.C0XVN;
import X.C0XVY;
import X.C0XZ1;
import X.C0XZ2;
import X.C1175304c0;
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
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleEnterProfileBtn extends C0XZ1 {
    public C0XVK e;
    public C1CI9 f;
    public C1CI9 g;
    public final String h = C817760Vvn.LJFF(R.string.__res_0x7f1170e0);
    public boolean i;

    @Override // X.C0XZ1
    public final void LJIJ() {
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.ENTER_PROFILE_BTN;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        if (!LJIILJJIL() && !LJIILL() && IPadMultiScreenDelegate.INSTANCE.LIZ() && this.i) {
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
        this.f = C1CI9.LIZ(R.drawable.__res_0x7f085054, fragmentActivityLIZJ);
        this.g = C1CI9.LIZ(R.drawable.__res_0x7f085056, fragmentActivityLIZJ);
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "icon_text";
        c0xvl.LIZLLL = this.g;
        c0xvl.LIZJ = true;
        c0xvl.LJ = this.h;
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(this.h);
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            c0xvk.setBackgroundResource(R.drawable.__res_0x7f084f34);
        }
        C0XVK c0xvk2 = this.e;
        if (c0xvk2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk2, new ALambdaS904S0100000_20(this, 277));
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJI(LJI().LJIIL()) && !LJIILL() && (liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivityLIZJ)) != null) {
            liveDataLJJI.observe(LJII(), new C1175304c0(new ALambdaS904S0100000_20(this, 278)));
        }
    }

    @Override // X.C0XZ1
    public final void LJIJI(float f, int i) {
        C0XVN.LIZ(i, f, this.e, this.f, this.g);
        if (i >= 0) {
            if (1 - f < 0.75d) {
                C0XVK c0xvk = this.e;
                if (c0xvk != null) {
                    C0XVK.D1(c0xvk, false, false, 1);
                }
                C0XVK c0xvk2 = this.e;
                if (c0xvk2 != null) {
                    c0xvk2.setBackgroundResource(R.drawable.__res_0x7f084f13);
                    return;
                }
                return;
            }
            C0XVK c0xvk3 = this.e;
            if (c0xvk3 != null) {
                c0xvk3.setText(this.h);
            }
            C0XVK c0xvk4 = this.e;
            if (c0xvk4 == null) {
                return;
            }
            c0xvk4.setBackgroundResource(R.drawable.__res_0x7f084f34);
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (C0XVY.LIZ[event.ordinal()] == 1) {
            C0XVK c0xvk = this.e;
            if (c0xvk != null) {
                c0xvk.setIconDrawable(this.g);
            }
            C0XVK c0xvk2 = this.e;
            if (c0xvk2 != null) {
                c0xvk2.setText(this.h);
            }
            C0XVK c0xvk3 = this.e;
            if (c0xvk3 != null) {
                c0xvk3.setBackgroundResource(R.drawable.__res_0x7f084f34);
            }
        }
    }

    @Override // X.C0XZ1
    public final void LJIIZILJ(float f, int i, int i2) {
        LJIJI(f, i);
    }
}
