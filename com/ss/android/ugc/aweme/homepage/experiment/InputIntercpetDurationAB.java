package com.ss.android.ugc.aweme.homepage.experiment;

import X.C1270090j2y;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("InputIntercpetDurationAB")
/* loaded from: classes21.dex */
public final class InputIntercpetDurationAB {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    @Group(english = "default", isDefault = true, value = "默认值")
    public static final C1270090j2y LIZ = new C1270090j2y();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(931));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(932));
    public static boolean LJII = LIZJ();

    public static final C1270090j2y LIZ() {
        return (C1270090j2y) LJFF.getValue();
    }

    public static final int LIZIZ() {
        return ((Number) LJI.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ().LJFF()) {
            return true;
        }
        if (LIZ().LJII() && LIZIZ) {
            return true;
        }
        if (LIZ().LJ() && LIZJ) {
            if (LIZ().LJI() && LIZLLL) {
                return false;
            }
            if (!LIZ().LIZIZ()) {
                return true;
            }
            return LIZLLL;
        }
        if (LJ && IMProxy.get().getExperimentService().LLI()) {
            return true;
        }
        return false;
    }
}
