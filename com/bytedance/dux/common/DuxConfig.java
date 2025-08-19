package com.bytedance.dux.common;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DuxConfig {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static Map<PadAdaptScene, Boolean> LJFF = MapsKt__MapsKt.emptyMap();
    public static final Lazy<Boolean> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(41));
    public static final Lazy<Boolean> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(43));
    public static final Lazy<Boolean> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(42));

    public static boolean LIZ() {
        Lazy<Boolean> lazy = LJI;
        if (lazy != null) {
            return lazy.getValue().booleanValue();
        }
        return false;
    }

    public static boolean LIZIZ(PadAdaptScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Boolean bool = LJFF.get(scene);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
