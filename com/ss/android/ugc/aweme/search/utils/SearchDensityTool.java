package com.ss.android.ugc.aweme.search.utils;

import android.app.Application;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* loaded from: classes15.dex */
public final class SearchDensityTool {
    public static final Application LIZ;
    public static final Lazy LIZIZ;

    public static float LIZIZ() {
        return LIZ.getResources().getDisplayMetrics().density;
    }

    static {
        Lazy lazy = SearchTools.LIZ;
        Application applicationLIZIZ = SearchTools.LIZIZ();
        LIZ = applicationLIZIZ;
        applicationLIZIZ.getResources().getDisplayMetrics();
        applicationLIZIZ.getResources().getDisplayMetrics();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(553));
    }

    @JvmStatic
    public static final int LIZ(int i) {
        return (int) ((i * LIZIZ()) + 0.5d);
    }

    @JvmStatic
    public static final int LIZJ(int i) {
        float fLIZIZ = LIZIZ();
        float f = i;
        if (fLIZIZ <= 0.0f) {
            fLIZIZ = 2.0f;
        }
        return (int) ((f / fLIZIZ) + 0.5d);
    }
}
