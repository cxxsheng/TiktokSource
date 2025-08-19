package com.ss.android.ugc.route_monitor.impl.route_in.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes13.dex */
public final class SingleRouteInMonitorConfig {
    public final List<SingleConfigCondition> configConditionList;
    public final RouteMonitorModeData monitorModeData;

    public final List<SingleConfigCondition> getConfigConditionList() {
        return this.configConditionList;
    }

    public final RouteMonitorModeData getMonitorModeData() {
        return this.monitorModeData;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{configConditionList = ");
        sb.append(this.configConditionList);
        sb.append(", monitorModeData = ");
        sb.append(this.monitorModeData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public SingleRouteInMonitorConfig(List<SingleConfigCondition> list, RouteMonitorModeData routeMonitorModeData) {
        this.configConditionList = list;
        this.monitorModeData = routeMonitorModeData;
    }
}
