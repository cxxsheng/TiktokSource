package com.ss.ugc.aweme.large_font_mode_api.scale;

import X.InterfaceC955550are;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ViewZoomApiKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(342));

    public static final float LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return ((InterfaceC955550are) LIZ.getValue()).LIZIZ(number);
    }

    public static final void LIZIZ(ViewGroup viewGroup, NoZoomStrategy strategy) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        ((InterfaceC955550are) LIZ.getValue()).LIZJ(viewGroup, strategy);
    }

    public static void LIZJ(View view, float f, float f2, NoZoomStrategy noZoomStrategy, boolean z, int i) {
        boolean z2;
        boolean z3 = z;
        NoZoomStrategy noZoomStrategy2 = noZoomStrategy;
        float f3 = f2;
        if ((i & 2) != 0) {
            f3 = 1.0f;
        }
        if ((i & 4) != 0) {
            noZoomStrategy2 = NoZoomStrategy.NO_VIEW_ZOOM;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(noZoomStrategy2, "noZoomStrategy");
        ((InterfaceC955550are) LIZ.getValue()).LIZLLL(view, f, f3, noZoomStrategy2, z2, false, z3);
    }
}
