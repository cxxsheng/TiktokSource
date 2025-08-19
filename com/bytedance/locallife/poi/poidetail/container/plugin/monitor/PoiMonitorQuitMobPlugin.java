package com.bytedance.locallife.poi.poidetail.container.plugin.monitor;

import X.C1015280cPz;
import X.C1906380zbF;
import X.C1909230zfq;
import Y.AObserverS267S0100000_37;
import android.os.SystemClock;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiMonitorQuitMobPlugin extends PoiDetailBizContainerPlugin {
    public boolean e;
    public long d = 1;
    public String f = "";
    public boolean g = true;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 158));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.d = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        String strValueOf = String.valueOf(jElapsedRealtime);
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LIZLLL("total_time", strValueOf);
        c1909230zfq.LIZIZ(jElapsedRealtime, "total_duration");
        c1909230zfq.LIZJ(Boolean.valueOf(this.e), "is_request_finished");
        c1909230zfq.LIZLLL("page", "poi_detail_ng");
        c1909230zfq.LIZLLL("request_result", this.f);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder.builder()");
        C1015280cPz.LIZJ("poi_page_quit", map);
    }
}
