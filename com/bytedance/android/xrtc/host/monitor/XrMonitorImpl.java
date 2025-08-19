package com.bytedance.android.xrtc.host.monitor;

import com.bytedance.android.xrsdk.api.host.monitor.IXrMonitorApi;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrMonitorImpl implements IXrMonitorApi {
    public static volatile XrMonitorImpl LIZ;

    public static XrMonitorImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (XrMonitorImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrMonitorImpl();
                }
            }
        }
        return LIZ;
    }

    public static IXrMonitorApi LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrMonitorApi.class, false);
        if (serviceFromMap != null) {
            return (IXrMonitorApi) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.bytedance.android.xrsdk.api.host.monitor.IXrMonitorApi
    public final void addNpthTags(Map<String, String> maps) {
        Intrinsics.checkNotNullParameter(maps, "maps");
        Npth.addTags(maps);
    }
}
