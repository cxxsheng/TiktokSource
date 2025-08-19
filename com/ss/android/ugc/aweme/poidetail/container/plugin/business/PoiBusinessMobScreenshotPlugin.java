package com.ss.android.ugc.aweme.poidetail.container.plugin.business;

import X.C1490290om8;
import X.C1906430zbK;
import X.InterfaceC1490310omA;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.utils.ScreenShotHelper;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessMobScreenshotPlugin;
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
    public C1490290om8 e;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "poi_screenshot_plugin";
    }

    public PoiBusinessMobScreenshotPlugin(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.d = enterFrom;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0om8] */
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.e == null) {
            this.e = new InterfaceC1490310omA() { // from class: X.0om8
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
                                PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C1002310c54.LIZJ("take_screenshot", mapBuilder);
                            }
                            String enterFrom2 = this.a.d;
                            PoiMobUtils poiMobUtils2 = PoiMobUtils.LIZ;
                            Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom2);
                            eventMapBuilderNewBuilder2.appendParam("time_interval", j);
                            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                            C1002310c54.LIZJ("take_screenshot_android", mapBuilder2);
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

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1490290om8 c1490290om8 = this.e;
        if (c1490290om8 != null) {
            ScreenShotHelper.LJ(c1490290om8);
        }
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(f);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        ((ArrayList) f).add(this.d);
        C1490290om8 c1490290om8 = this.e;
        if (c1490290om8 != null) {
            ScreenShotHelper.LIZ(c1490290om8);
        }
    }
}
