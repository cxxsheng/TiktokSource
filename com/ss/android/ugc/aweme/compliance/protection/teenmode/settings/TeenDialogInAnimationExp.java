package com.ss.android.ugc.aweme.compliance.protection.teenmode.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("teen_mode_dialog_show_anim_opt")
/* loaded from: classes22.dex */
public final class TeenDialogInAnimationExp {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(208));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS326S0000000_28.get$arr$(207));
    }
}
