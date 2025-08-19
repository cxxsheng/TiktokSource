package com.ss.android.ugc.aweme.swipe;

import X.C1299430joI;
import android.R;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("hp_main_struct_swipe_back_page_exp")
/* loaded from: classes22.dex */
public final class HpMainStructSwipeBackConfigExp {
    public static final Lazy LIZ;

    static {
        new C1299430joI(false, true, true);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(533));
    }

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity) {
        Window window;
        C1299430joI c1299430joI = (C1299430joI) LIZ.getValue();
        if (c1299430joI != null && c1299430joI.LIZIZ() && fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            window.setWindowAnimations(R.style.Animation);
        }
    }
}
