package com.bytedance.locallife.dito;

import X.C1909720zgd;
import X.C1910570zi0;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Dito {
    public static boolean LIZIZ;
    public static C1910570zi0 LJFF;
    public static final Dito LIZ = new Dito();
    public static final C1909720zgd LIZJ = new C1909720zgd();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(230));
    public static volatile boolean LJ = true;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS335S0000000_37.get$arr$(228));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(120));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(229));

    public static Gson LIZIZ() {
        return (Gson) LJII.getValue();
    }

    public static C1910570zi0 LIZ() {
        if (LJ) {
            return (C1910570zi0) LJI.getValue();
        }
        C1910570zi0 c1910570zi0 = LJFF;
        if (c1910570zi0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            return null;
        }
        return c1910570zi0;
    }
}
