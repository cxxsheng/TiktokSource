package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util;

import X.C932530aGW;
import X.InterfaceC931650aF6;
import android.animation.ValueAnimator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveMainTabSkyLightAnimHelper {
    public static final Set<InterfaceC931650aF6> LIZ = new LinkedHashSet();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1029));

    public static ValueAnimator LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public static void LIZIZ() {
        C932530aGW.LJ("LiveMainTabSkyLightAnimHelper", "breath anim stopped");
        LIZ().cancel();
    }
}
