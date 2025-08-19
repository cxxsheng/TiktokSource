package com.ss.android.ugc.aweme.legoImp.task.scalpel;

import X.C1274860jAf;
import com.bytedance.libcore.perfcollector.ScalpelBinderPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelLockPerfCollector;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelInitializer {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1279));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1276));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1275));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1283));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1281));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1278));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1282));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1277));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZ() {
        ScalpelLockPerfCollector scalpelLockPerfCollector = ScalpelLockPerfCollector.LIZIZ;
        C1274860jAf c1274860jAf = (C1274860jAf) LJ.getValue();
        scalpelLockPerfCollector.getClass();
        Intrinsics.checkNotNullParameter(c1274860jAf, "<set-?>");
        ScalpelLockPerfCollector.LJI = c1274860jAf;
        ScalpelBinderPerfCollector scalpelBinderPerfCollector = ScalpelBinderPerfCollector.LIZIZ;
        C1274860jAf c1274860jAf2 = (C1274860jAf) ScalpelBinderHelper.LIZLLL.getValue();
        scalpelBinderPerfCollector.getClass();
        Intrinsics.checkNotNullParameter(c1274860jAf2, "<set-?>");
        ScalpelBinderPerfCollector.LJIIIIZZ = c1274860jAf2;
        ((C1274860jAf) LJFF.getValue()).init();
    }
}
