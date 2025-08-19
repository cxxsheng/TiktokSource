package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_cpu_monitor_boot_finish_p_score")
/* loaded from: classes21.dex */
public final class CpuMonitorBootFinishPScore {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final CpuMonitorBootFinishPScore INSTANCE = new CpuMonitorBootFinishPScore();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(995));

    public final CpuMonitorValue getValue$lego_release() {
        return (CpuMonitorValue) value$delegate.getValue();
    }
}
