package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_cpu_monitor_background")
/* loaded from: classes21.dex */
public final class CpuMonitorBackground {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 0;
    public static final String REPO_LEGO_CPU_MONITOR_BACKGROUND = "repo_lego_cpu_monitor_background";
    public static final CpuMonitorBackground INSTANCE = new CpuMonitorBackground();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(993));

    public final CpuMonitorValue getValue$lego_release() {
        return (CpuMonitorValue) value$delegate.getValue();
    }
}
