package com.ss.android.ugc.aweme;

import android.os.Build;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomePageScreenUtils {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    static {
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = BRAND.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LIZ = lowerCase;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(51));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(47));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(50));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(48));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(46));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(49));
    }
}
