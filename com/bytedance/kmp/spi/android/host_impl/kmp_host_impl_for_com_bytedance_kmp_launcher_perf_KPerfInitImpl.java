package com.bytedance.kmp.spi.android.host_impl;

import X.C0FA6;
import X.C0FA8;
import com.bytedance.kmp.performance.IKPerformanceConfig;

/* loaded from: classes54.dex */
public final class kmp_host_impl_for_com_bytedance_kmp_launcher_perf_KPerfInitImpl implements IKPerformanceConfig {
    public static volatile kmp_host_impl_for_com_bytedance_kmp_launcher_perf_KPerfInitImpl LIZIZ;
    public final /* synthetic */ C0FA8 LIZ = new C0FA8();

    public static kmp_host_impl_for_com_bytedance_kmp_launcher_perf_KPerfInitImpl LJJLIIJ() {
        if (LIZIZ == null) {
            synchronized (kmp_host_impl_for_com_bytedance_kmp_launcher_perf_KPerfInitImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new kmp_host_impl_for_com_bytedance_kmp_launcher_perf_KPerfInitImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.kmp.performance.IKPerformanceConfig
    public final C0FA6 getConfig() {
        return this.LIZ.getConfig();
    }
}
