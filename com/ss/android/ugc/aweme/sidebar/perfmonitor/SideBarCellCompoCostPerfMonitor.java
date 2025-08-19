package com.ss.android.ugc.aweme.sidebar.perfmonitor;

import X.InterfaceC395320FVf;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class SideBarCellCompoCostPerfMonitor implements InterfaceC395320FVf {
    public final Map<String, Map<String, Long>> LIZ = new LinkedHashMap();

    public final void LIZ() {
        if (this.LIZ.isEmpty()) {
            return;
        }
        Map map = MapsKt__MapsKt.toMap(this.LIZ);
        ((LinkedHashMap) this.LIZ).clear();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new SideBarCellCompoCostPerfMonitor$onFinish$1(map, null), 2, null);
    }

    public final void LIZIZ(long j, String businessType, String stage) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Map map = (Map) ((LinkedHashMap) this.LIZ).get(businessType);
        if (map == null) {
            Map<String, Map<String, Long>> map2 = this.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(stage, Long.valueOf(j));
            map2.put(businessType, linkedHashMap);
            return;
        }
        if (map.containsKey(stage)) {
            return;
        }
        map.put(stage, Long.valueOf(j));
    }
}
