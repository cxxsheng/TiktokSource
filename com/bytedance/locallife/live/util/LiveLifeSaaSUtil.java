package com.bytedance.locallife.live.util;

import X.C15MI;
import X.InterfaceC1559560qZr;
import X.InterfaceC1912620zlJ;
import X.InterfaceC2341191Gdu;
import android.content.Context;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveLifeSaaSUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(196));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(251));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(195));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(47));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(250));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(44));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(46));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(272));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(271));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(274));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(48));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(273));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(277));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(278));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(276));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(275));

    public static Context LIZ() {
        return (Context) LJI.getValue();
    }

    public static String LIZIZ() {
        return (String) LJIIIIZZ.getValue();
    }

    @JvmStatic
    public static final Gson LIZJ() {
        return (Gson) LIZ.getValue();
    }

    public static InterfaceC1559560qZr LIZLLL() {
        return (InterfaceC1559560qZr) LJII.getValue();
    }

    public static InterfaceC1912620zlJ LJ() {
        return (InterfaceC1912620zlJ) LJIIJJI.getValue();
    }

    public static C15MI LJFF() {
        return (C15MI) LJIIL.getValue();
    }

    public static InterfaceC2341191Gdu LJI() {
        return (InterfaceC2341191Gdu) LJIIJ.getValue();
    }

    public static boolean LJIIIIZZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final Object LJII(Class targetClass, Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Lazy lazy = LJFF;
        if (((Map) lazy.getValue()).containsKey(key)) {
            return ((Map) lazy.getValue()).get(key);
        }
        Object objLIZJ = HostServiceUtilsKt.LJIJJ().LIZJ(key, targetClass, obj);
        if (objLIZJ != null) {
            ((Map) lazy.getValue()).put(key, objLIZJ);
            return objLIZJ;
        }
        ((Map) lazy.getValue()).put(key, obj);
        return obj;
    }
}
