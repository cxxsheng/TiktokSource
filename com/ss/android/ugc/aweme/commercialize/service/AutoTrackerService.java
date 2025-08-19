package com.ss.android.ugc.aweme.commercialize.service;

import X.C01XQ;
import X.C01XR;
import X.C08HC;
import X.C1570240qr5;
import com.bytedance.android.auto_tracker.util.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.track.AutoTrackerHostTrackServiceKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AutoTrackerService implements IAutoTrackerService {
    public static volatile AutoTrackerService LIZ;

    public static AutoTrackerService LIZIZ() {
        if (LIZ == null) {
            synchronized (AutoTrackerService.class) {
                if (LIZ == null) {
                    LIZ = new AutoTrackerService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAutoTrackerService
    public final void LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C01XQ.class, new C01XQ() { // from class: X.0qr4
            @Override // X.C01XQ
            public void onEvent(Map<String, ? extends Object> map) {
                if (map != null && !map.isEmpty()) {
                    C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ(AutoTrackerHostTrackServiceKt.LIZ("tag", map), AutoTrackerHostTrackServiceKt.LIZ("label", map), AutoTrackerHostTrackServiceKt.LIZ("creative_id", map), AutoTrackerHostTrackServiceKt.LIZ("log_extra", map), AutoTrackerHostTrackServiceKt.LIZ("group_id", map), AutoTrackerHostTrackServiceKt.LIZ("category", map), Boolean.FALSE, null);
                    c19818112ZcLIZJ.LJ(map);
                    c19818112ZcLIZJ.LJIIIZ();
                    return;
                }
                C1570240qr5.LIZ("AutoTrackerHostTrackService", "event params is NULL");
            }
        });
        if (!linkedHashMap.isEmpty()) {
            boolean z = !C08HC.LIZIZ();
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ConcurrentHashMap<Class<?>, C01XR> concurrentHashMap = ServiceManager.LIZ;
                    Object clazz = entry.getKey();
                    Object service = entry.getValue();
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (ServiceManager.LIZ.put(clazz, service) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerService: register service ");
                        sb.append(service.getClass());
                        sb.append(" duplicated");
                        C1570240qr5.LIZ("ServiceManager", StringBuilderCache.release(sb));
                    }
                }
            }
            C1570240qr5.LIZ = z;
            return;
        }
        C1570240qr5.LIZ("AutoTrackerService", "injected hostServices is NULL or empty");
    }
}
