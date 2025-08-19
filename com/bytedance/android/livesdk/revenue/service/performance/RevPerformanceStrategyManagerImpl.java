package com.bytedance.android.livesdk.revenue.service.performance;

import X.AbstractC1616020s2v;
import X.C026G;
import X.C07VH;
import X.C1616040s2x;
import X.C917970Zt2;
import X.InterfaceC1640830sgw;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevPerformanceStrategyManagerImpl implements InterfaceC1640830sgw, C07VH {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(454));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1640830sgw
    public final boolean UN() {
        return ((C026G) ResCacheOpt.LIZIZ(C1616040s2x.LIZ)).LIZ();
    }

    @Override // X.InterfaceC1640830sgw
    public final int getCurrentPerformanceLevel() {
        return ((IPerformanceStrategyManager) this.a.getValue()).getCurrentPerformanceLevel();
    }

    @Override // X.InterfaceC1640830sgw
    public final long eY0() {
        Intrinsics.checkNotNullExpressionValue(C917970Zt2.LJFF, "<get-LIVE_ANIMATOR_DEGRADE_FPS_OPT>(...)");
        return ((Number) ResCacheOpt.LIZIZ(r1)).intValue();
    }

    @Override // X.InterfaceC1640830sgw
    public final boolean canLoad(int i) {
        return ((IPerformanceStrategyManager) this.a.getValue()).canLoad(532);
    }

    @Override // X.InterfaceC1640830sgw
    public final void unregisterPerformanceStrategyTask(int i) {
        ((IPerformanceStrategyManager) this.a.getValue()).unregisterPerformanceStrategyTask(i);
    }

    @Override // X.InterfaceC1640830sgw
    public final void pS0(int i, final AbstractC1616020s2v performanceStrategyTask) {
        Intrinsics.checkNotNullParameter(performanceStrategyTask, "performanceStrategyTask");
        ((IPerformanceStrategyManager) this.a.getValue()).registerPerformanceStrategyTask(i, new BasePerformanceStrategyTask(performanceStrategyTask) { // from class: X.0s2u
            public final AbstractC1616020s2v LIZ;

            @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
            public final boolean onTriggerEnhance(int i2, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(performanceStrategyTask, "origin");
                this.LIZ = performanceStrategyTask;
            }

            @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
            public final void onTriggerOrigin(Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                this.LIZ.LIZIZ(MapsKt__MapsKt.toMap(basePerformanceInfo), new C1616030s2w(monitor));
            }

            @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
            public final boolean onTriggerDegrade(int i2, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                Intrinsics.checkNotNullParameter(monitor, "monitor");
                if (i2 != 1 && i2 != 2 && i2 != 11 && i2 != 12) {
                    return false;
                }
                return this.LIZ.LIZ(i2, MapsKt__MapsKt.toMap(basePerformanceInfo), new C1616030s2w(monitor));
            }
        });
    }
}
