package com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder;

import X.C143N;
import android.animation.ValueAnimator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SkyLightLiveAnimHelper {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final Set<C143N> LIZ = new LinkedHashSet();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(451));

    public static ValueAnimator LIZ() {
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public static void LIZIZ() {
        if (!LIZ().isRunning()) {
            if (!LIZJ) {
                LIZIZ = true;
            } else {
                LIZ().start();
                LIZIZ = false;
            }
        }
    }
}
