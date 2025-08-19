package com.ss.android.ugc.aweme.experiment;

import X.C2273851Dsa;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@ABKey("ui_refresh_monitor")
/* loaded from: classes46.dex */
public final class UIRefreshMonitor {

    @Group(isDefault = true, value = "关闭监控")
    public static final C2273851Dsa LIZ = new C2273851Dsa();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(97));
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ().LIZIZ();
    }

    public static C2273851Dsa LIZIZ() {
        return (C2273851Dsa) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        return LIZIZ().LJI();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(98));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(99));
    }
}
