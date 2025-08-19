package com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup;

import X.AbstractC2347721GoR;
import X.C046S;
import X.C2335081GLv;
import X.InterfaceC2347761GoV;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.StableFloatChild;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class StableFloatFloatGroup extends AbstractC2347721GoR {
    public final StableFloatChild LIZIZ;
    public final InterfaceC2347761GoV LIZJ;

    public final void LIZJ() {
        LIZIZ(new ALambdaS882S0100000_51(this, 323));
    }

    public final boolean LIZLLL() {
        if (Intrinsics.areEqual(this.LIZIZ.getParent(), this.LIZ) && this.LIZIZ.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void LJFF(C2335081GLv floatArea) {
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        LIZIZ(new ALambdaS576S0200000_51(this, floatArea, 70));
    }

    public final void LJI(C2335081GLv floatArea) {
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        LIZIZ(new ALambdaS576S0200000_51(this, floatArea, 71));
    }

    public final void LJ(StableFloatChild stableFloatChild, C2335081GLv c2335081GLv) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C2335081GLv c2335081GLvLIZ = LIZ(c2335081GLv);
        ViewGroup.LayoutParams layoutParams = stableFloatChild.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = c2335081GLvLIZ.LIZJ;
            marginLayoutParams.height = c2335081GLvLIZ.LIZLLL;
            marginLayoutParams.leftMargin = c2335081GLvLIZ.LIZ;
            marginLayoutParams.topMargin = c2335081GLvLIZ.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stableFloatChild, marginLayoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StableFloatFloatGroup(StableFloatChild stableFloatChild, C046S floatingContainer, InterfaceC2347761GoV interfaceC2347761GoV) {
        super(floatingContainer);
        Intrinsics.checkNotNullParameter(stableFloatChild, "stableFloatChild");
        Intrinsics.checkNotNullParameter(floatingContainer, "floatingContainer");
        this.LIZIZ = stableFloatChild;
        this.LIZJ = interfaceC2347761GoV;
    }
}
