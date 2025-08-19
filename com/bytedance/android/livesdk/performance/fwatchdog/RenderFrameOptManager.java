package com.bytedance.android.livesdk.performance.fwatchdog;

import X.C1ID1;
import X.C274470AiY;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RenderFrameOptManager {
    public static int LIZ;
    public static final int LIZIZ = WidgetFrameworkOptHelper.getStrategy();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(303));
    public static int LIZLLL;

    public static C1ID1 LIZ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1ID1) value;
    }

    public static void LIZIZ(RenderFrameOptScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LIZ().LIZIZ) {
            return;
        }
        if (LIZLLL == 0) {
            WidgetFrameworkOptHelper.LJII(LIZ().LIZJ);
        }
        LIZLLL = scene.getBit() | LIZLLL;
    }

    public static void LIZJ(int i) {
        if (i == LIZ) {
            return;
        }
        if (i == 1) {
            int i2 = LIZIZ;
            if (i2 != 1 && i2 != 3) {
                if (i2 == 2) {
                    C274470AiY.LIZ();
                }
            } else {
                WidgetFrameworkOptHelper.LJFF();
            }
        } else if (i == 0) {
            int i3 = LIZIZ;
            if (i3 == 1) {
                WidgetFrameworkOptHelper.stopFWatchDog();
            } else if (i3 == 2) {
                C274470AiY.LIZIZ();
            }
        }
        LIZ = i;
    }
}
