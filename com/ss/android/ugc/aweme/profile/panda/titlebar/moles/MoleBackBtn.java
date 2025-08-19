package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C0XVK;
import X.C0XVL;
import X.C0XVN;
import X.C0XVZ;
import X.C0XZ0;
import X.C0XZ1;
import X.C0XZ2;
import X.C1CI9;
import X.C2396821IlR;
import X.C511360Jul;
import X.C817760Vvn;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class MoleBackBtn extends C0XZ1 {
    public C0XVK e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 617));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 618));
    public boolean h = true;

    @Override // X.C0XZ1
    public final void LJIJ() {
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.BACK_BTN;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        if (!LJIILL() && this.h) {
            return true;
        }
        return false;
    }

    @Override // X.C0XZ1
    public final Integer LJIIJ() {
        float f;
        DisplayMetrics displayMetrics;
        if (LJIILJJIL()) {
            f = 12;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 6;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        MutableLiveData<C0XZ0> mutableLiveDataLJIL;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "full_icon";
        c0xvl.LIZLLL = (Drawable) this.g.getValue();
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f113302));
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk, new ALambdaS904S0100000_20(this, 275));
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJI(LJI().LJIIL()) && !LJIILL()) {
            LiveData<C0XZ2> liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivityLIZJ);
            if (liveDataLJJI != null) {
                liveDataLJJI.observe(LJII(), new C511360Jul(new ALambdaS493S0200000_20(fragmentActivityLIZJ, this, 76)));
            }
            if (C2396821IlR.LIZIZ.LJJII() && (mutableLiveDataLJIL = iPadMultiScreenDelegate.LJIL(fragmentActivityLIZJ)) != null) {
                mutableLiveDataLJIL.observe(LJII(), new C511360Jul(new ALambdaS493S0200000_20(this, fragmentActivityLIZJ, 77)));
            }
        }
    }

    @Override // X.C0XZ1
    public final void LJIJI(float f, int i) {
        C0XVN.LIZ(i, f, this.e, (C1CI9) this.f.getValue(), (C1CI9) this.g.getValue());
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        C0XVK c0xvk;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (C0XVZ.LIZ[event.ordinal()] == 1 && (c0xvk = this.e) != null) {
            c0xvk.setIconDrawable((Drawable) this.g.getValue());
        }
    }

    @Override // X.C0XZ1
    public final void LJIIZILJ(float f, int i, int i2) {
        LJIJI(f, i);
    }
}
