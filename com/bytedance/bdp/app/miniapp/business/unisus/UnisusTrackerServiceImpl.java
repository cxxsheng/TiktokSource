package com.bytedance.bdp.app.miniapp.business.unisus;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.unisus.uniservice.tracker.UnisusTrackerService;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusTrackerServiceImpl extends UnisusTrackerService {
    @Override // com.bytedance.unisus.uniservice.tracker.UnisusTrackerService
    public void trackerEvent(String name, final Map<String, String> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder(name, null, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.bytedance.bdp.app.miniapp.business.unisus.UnisusTrackerServiceImpl.trackerEvent.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                Iterator<T> it = params.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    kv((String) entry.getKey(), entry.getValue());
                }
            }
        });
        builder.flush();
    }
}
