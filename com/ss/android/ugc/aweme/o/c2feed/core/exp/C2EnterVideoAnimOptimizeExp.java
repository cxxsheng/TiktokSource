package com.ss.android.ugc.aweme.o.c2feed.core.exp;

import X.C1919480zwN;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("c2_enter_video_animate_performance_opt")
/* loaded from: classes33.dex */
public final class C2EnterVideoAnimOptimizeExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1919480zwN LIZ = new C1919480zwN(false, true, 0, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(452));

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (((C1919480zwN) lazy.getValue()).LIZIZ() && ((C1919480zwN) lazy.getValue()).LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Lazy lazy = LIZIZ;
        if (((C1919480zwN) lazy.getValue()).LIZIZ() && ((C1919480zwN) lazy.getValue()).LIZJ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Lazy lazy = LIZIZ;
        if (((C1919480zwN) lazy.getValue()).LIZIZ() && ((C1919480zwN) lazy.getValue()).LJ() >= 1) {
            return true;
        }
        return false;
    }
}
