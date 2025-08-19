package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("share_to_story_support_optimize")
/* loaded from: classes50.dex */
public final class StoryOptimizeSwitch {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "share_to_story_support_optimize", 31744, 4094);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(257));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(254));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(262));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(259));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(263));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(260));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(256));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(255));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(253));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(258));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(261));

    public static boolean LIZ() {
        return ((Boolean) LJIIIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LJIIIIZZ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LJIIJ.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LJ() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    public static boolean LJFF() {
        return ((Boolean) LJIIJJI.getValue()).booleanValue();
    }

    public static boolean LJI() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LJII() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }
}
