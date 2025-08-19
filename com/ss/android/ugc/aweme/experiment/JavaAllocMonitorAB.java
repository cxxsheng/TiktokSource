package com.ss.android.ugc.aweme.experiment;

import X.C1261930ipo;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("java_alloc_monitor")
/* loaded from: classes21.dex */
public final class JavaAllocMonitorAB {

    @Group(isDefault = true, value = "关闭")
    public static final C1261930ipo LIZ = new C1261930ipo();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static final C1261930ipo LIZ() {
        return (C1261930ipo) LIZIZ.getValue();
    }

    static {
        new C1261930ipo(100);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(707));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(708));
    }
}
