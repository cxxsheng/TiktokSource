package com.ss.android.ugc.aweme.experiment;

import X.C1261890ipk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("java_alloc_gc_monitor")
/* loaded from: classes21.dex */
public final class JavaAllocGCMonitorAB {

    @Group(isDefault = true, value = "关闭")
    public static final C1261890ipk LIZ = new C1261890ipk();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    public static final C1261890ipk LIZ() {
        return (C1261890ipk) LIZIZ.getValue();
    }

    static {
        new C1261890ipk(100);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(705));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(706));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(704));
    }
}
