package com.ss.android.ugc.aweme.experiment;

import X.C1260480inT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("java_alloc_anr_monitor")
/* loaded from: classes21.dex */
public final class JavaAllocAnrMonitorAB {

    @Group(isDefault = true, value = "关闭")
    public static final C1260480inT LIZ = new C1260480inT();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static final C1260480inT LIZ() {
        return (C1260480inT) LIZIZ.getValue();
    }

    static {
        new C1260480inT(100);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(702));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(703));
    }
}
