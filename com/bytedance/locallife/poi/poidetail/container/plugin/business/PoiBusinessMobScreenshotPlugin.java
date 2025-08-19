package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1491470oo2;
import X.C1906380zbF;
import X.InterfaceC1490310omA;
import com.bytedance.locallife.biz.screenshot.ScreenShotHelper;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessMobScreenshotPlugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiBusinessMobScreenshotPlugin extends PoiDetailBizContainerPlugin {
    public static final List<String> f = new ArrayList();
    public final String d;
    public C1491470oo2 e;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "poi_screenshot_plugin";
    }

    public PoiBusinessMobScreenshotPlugin(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.d = enterFrom;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oo2] */
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.e == null) {
            this.e = new InterfaceC1490310omA() { // from class: X.0oo2
                @Override // X.InterfaceC1490310omA
                public final void LIZIZ(int i, long j, String relativePath) {
                    Intrinsics.checkNotNullParameter(relativePath, "relativePath");
                    if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull((List) PoiBusinessMobScreenshotPlugin.f), this.a.d)) {
                        String[] strArr = ScreenShotHelper.LIZ;
                        boolean z = true;
                        if ((i & 2) == 0) {
                            if ((i & 1) != 0) {
                                z = false;
                            }
                            if (z) {
                                String enterFrom = this.a.d;
                                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                C1909230zfq c1909230zfq = new C1909230zfq();
                                c1909230zfq.LJ("enter_from", enterFrom);
                                Map<String, String> map = c1909230zfq.LIZ;
                                Intrinsics.checkNotNullExpressionValue(map, "eventMapBuilder.builder()");
                                C1015280cPz.LIZJ("take_screenshot", map);
                            }
                            String enterFrom2 = this.a.d;
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            C1909230zfq c1909230zfq2 = new C1909230zfq();
                            c1909230zfq2.LJ("enter_from", enterFrom2);
                            c1909230zfq2.LIZIZ(j, "time_interval");
                            Map<String, String> map2 = c1909230zfq2.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map2, "eventMapBuilder.builder()");
                            C1015280cPz.LIZJ("take_screenshot_android", map2);
                        }
                    }
                }

                @Override // X.InterfaceC1490310omA
                public final void LIZ(int i, long j, String str, String str2) {
                    C1490320omB.LIZ(this, str, str2, j, i);
                }
            };
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1491470oo2 c1491470oo2 = this.e;
        if (c1491470oo2 != null) {
            ScreenShotHelper.LJ(c1491470oo2);
        }
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(f);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        ((ArrayList) f).add(this.d);
        C1491470oo2 c1491470oo2 = this.e;
        if (c1491470oo2 != null) {
            ScreenShotHelper.LIZ(c1491470oo2);
        }
    }
}
