package com.ss.android.ugc.aweme.experiment;

import android.util.DisplayMetrics;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class FeedUiOptHelperV2 {
    public static final DisplayMetrics LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static float LJFF;

    static {
        DisplayMetrics displayMetrics = ApplicationHolder.getApplication().getResources().getDisplayMetrics();
        LIZ = displayMetrics;
        LIZIZ = displayMetrics.widthPixels;
        LIZJ = displayMetrics.heightPixels;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(668));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(667));
        LJFF = Float.MIN_VALUE;
    }

    public static float LIZ(int i) {
        float f = LJFF;
        if (f == Float.MIN_VALUE) {
            if (((Number) LIZLLL.getValue()).intValue() != 0 && i != 0) {
                LJFF = (LIZ.density / ((((Number) r1.getValue()).intValue() * 1.0f) / i)) - 1;
            }
            return LJFF;
        }
        return f;
    }
}
