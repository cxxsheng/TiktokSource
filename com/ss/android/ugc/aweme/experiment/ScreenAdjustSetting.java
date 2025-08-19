package com.ss.android.ugc.aweme.experiment;

import X.InterfaceC439440H4x;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("screen_adjust_setting")
/* loaded from: classes21.dex */
public final class ScreenAdjustSetting implements InterfaceC439440H4x {
    public static final ScreenAdjustSetting LIZ = new ScreenAdjustSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(403));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(789));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(788));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(402));
    public static int LJFF = -1;
    public static float LJI = -1.0f;
    public static boolean LJII;

    @Override // X.InterfaceC439440H4x
    public final int getDefaultBitmapDensity() {
        return LJFF;
    }

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static float LIZJ() {
        return ((Number) LIZLLL.getValue()).floatValue();
    }

    @Override // X.InterfaceC439440H4x
    public final void setBitmapDensity(Bitmap bitmap) {
        int i = LJFF;
        if (i > 0 && bitmap != null) {
            bitmap.setDensity(i);
        }
    }

    @Override // X.InterfaceC439440H4x
    public final void LIZ(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (LIZJ() > 0.0f && resources.getDisplayMetrics().density != LIZJ()) {
            if (LJI <= 0.0f) {
                LJI = LIZJ() * (resources.getDisplayMetrics().scaledDensity / resources.getDisplayMetrics().density);
            }
            if (LJFF <= 0) {
                LJFF = (int) (BalanceExecutionNormalLow.ID * LIZJ());
            }
            resources.getDisplayMetrics().densityDpi = LJFF;
            resources.getDisplayMetrics().density = LIZJ();
            resources.getDisplayMetrics().scaledDensity = LJI;
            if (!LJII) {
                LynxViewBuilder.setDefaultDensity(Float.valueOf(LIZJ()));
                LJII = true;
            }
        }
    }
}
