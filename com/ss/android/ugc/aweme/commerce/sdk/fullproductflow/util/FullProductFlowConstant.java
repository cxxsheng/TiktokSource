package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.util;

import X.C085A;
import X.C14HE;
import android.app.Activity;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class FullProductFlowConstant {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(107));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(109));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(108));

    public static int LIZIZ(Activity activity) throws Resources.NotFoundException {
        int navigationBarHeight;
        int iIntValue = ((Number) LIZIZ.getValue()).intValue();
        if (C14HE.LJIJI(activity)) {
            navigationBarHeight = ScreenUtils.getNavigationBarHeight();
        } else {
            navigationBarHeight = 0;
        }
        return iIntValue - navigationBarHeight;
    }

    public static int LIZ(Activity activity) throws Resources.NotFoundException {
        int navigationBarHeight;
        double dDoubleValue = ((Number) LIZ.getValue()).doubleValue() - C085A.LIZIZ(42);
        if (C14HE.LJIJI(activity)) {
            navigationBarHeight = ScreenUtils.getNavigationBarHeight();
        } else {
            navigationBarHeight = 0;
        }
        return (int) (dDoubleValue - navigationBarHeight);
    }
}
