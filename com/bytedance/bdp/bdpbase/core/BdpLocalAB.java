package com.bytedance.bdp.bdpbase.core;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;

/* loaded from: classes4.dex */
public enum BdpLocalAB {
    LogTrace,
    ApiOpt,
    EnvInjectOpt,
    EnvSpToFile,
    SkeletonEnable,
    TopApiOpt,
    PathPreHost,
    LcpTest,
    ForceRecord,
    PerfTools,
    WorkerEnable,
    BdpPoolOptEnable,
    BdpBlockALogOptEnable,
    BdpPreloadDegradeEnable,
    BdpPlayLetPluginEnable,
    IndustrySdkServiceLazyLoad,
    EnableBackgroundMessages,
    BdpLcpImageEnable,
    LaunchRoutePreload,
    CloseDebug,
    CloseTrace,
    BdpNewInitEnable,
    HybridDevtoolEnable,
    PerformanceDialog,
    BdpPkgReuse,
    UnityProcessConfig,
    NativeBridge,
    BaseBundleV2Enable,
    XPluginExtendEnable,
    PluginDownloadDomainSort,
    UseLynxMergeRuntime;

    public final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 274));

    public final boolean getValue() {
        return ((Boolean) this.value$delegate.getValue()).booleanValue();
    }

    BdpLocalAB() {
    }
}
