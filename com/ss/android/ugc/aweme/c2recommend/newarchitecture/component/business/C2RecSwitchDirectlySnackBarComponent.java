package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0ME3;
import X.C1229730hzs;
import X.C1B8J;
import X.C1BBG;
import X.C928890aAe;
import android.os.Bundle;
import android.view.View;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchDirectlySnackBarExp;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class C2RecSwitchDirectlySnackBarComponent extends C1B8J {
    public final long b = 86400000;
    public Boolean c;
    public DuxPopupNotice d;

    @Override // X.C1B8J
    public final void LJJ() {
        DuxPopupNotice duxPopupNotice;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryHideSnackBar: isShowing:");
        DuxPopupNotice duxPopupNotice2 = this.d;
        Boolean boolValueOf = null;
        if (duxPopupNotice2 != null) {
            boolValueOf = Boolean.valueOf(duxPopupNotice2.isShowing());
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        DuxPopupNotice duxPopupNotice3 = this.d;
        if (duxPopupNotice3 != null && duxPopupNotice3.isShowing() && (duxPopupNotice = this.d) != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    public final boolean LJJIIJZLJL() {
        int i;
        if (this.c == null) {
            Keva keva = C928890aAe.LIZ;
            boolean z = false;
            if (keva != null) {
                i = keva.getInt("show_times", 0);
            } else {
                i = 0;
            }
            if (i < C2SwitchDirectlySnackBarExp.LIZ().LIZLLL() && (keva == null || !keva.getBoolean("click_btn", false))) {
                z = true;
            }
            this.c = Boolean.valueOf(z);
        }
        Boolean bool = this.c;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 158));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1BBG.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 157));
    }
}
