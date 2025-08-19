package com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view;

import android.os.Build;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey(preciseExperiment = true, value = "search_keyboard_ani_opt")
/* loaded from: classes20.dex */
public final class BottomAnimatorOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(700));

    public static boolean LIZ() {
        if (Build.VERSION.SDK_INT >= 30) {
            return ((Boolean) LIZ.getValue()).booleanValue();
        }
        return false;
    }
}
