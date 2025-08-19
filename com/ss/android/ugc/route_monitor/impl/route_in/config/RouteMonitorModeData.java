package com.ss.android.ugc.route_monitor.impl.route_in.config;

import X.AbstractC1253150ibe;
import X.C1252870ibC;
import X.C1252880ibD;
import X.C1252890ibE;
import X.C1253110iba;
import X.C1253120ibb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* loaded from: classes21.dex */
public final class RouteMonitorModeData {
    public final Map<String, String> modeData;
    public final String modeName;

    public final Map<String, String> getModeData() {
        return this.modeData;
    }

    public final String getModeName() {
        return this.modeName;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{modeName = ");
        sb.append(this.modeName);
        sb.append(", modeData = ");
        sb.append(this.modeData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final AbstractC1253150ibe getRouteMonitorMode() {
        String str;
        String str2;
        String str3;
        String str4 = this.modeName;
        if (str4 != null) {
            int i = 1;
            switch (str4.hashCode()) {
                case -1762350171:
                    if (!str4.equals("NoneMonitorMode")) {
                        return null;
                    }
                    return C1253120ibb.LIZIZ;
                case -1287120073:
                    if (!str4.equals("DeeplinkMonitorMode")) {
                        return null;
                    }
                    return C1253110iba.LIZIZ;
                case -769328550:
                    if (!str4.equals("SpecificDestPageMonitorMode")) {
                        return null;
                    }
                    Map<String, String> map = this.modeData;
                    if (map == null || (str = map.get("destPageClassName")) == null) {
                        str = "";
                    }
                    return new C1252890ibE(str);
                case 653124271:
                    if (!str4.equals("SpecificPageCountMonitorMode")) {
                        return null;
                    }
                    try {
                        Map<String, String> map2 = this.modeData;
                        if (map2 != null && (str2 = map2.get("pageCount")) != null) {
                            i = Integer.parseInt(str2);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_in.con1.RouteMonitorModeData", "getRouteMonitorMode", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return new C1252880ibD(i);
                case 2098117939:
                    if (!str4.equals("AtLeastPageCountMonitorMode")) {
                        return null;
                    }
                    try {
                        Map<String, String> map3 = this.modeData;
                        if (map3 != null && (str3 = map3.get("minPageCount")) != null) {
                            i = Integer.parseInt(str3);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.route_monitor.im.route_in.con1.RouteMonitorModeData", "getRouteMonitorMode", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return new C1252870ibC(i);
                default:
                    return null;
            }
        }
        return null;
    }

    public RouteMonitorModeData(String str, Map<String, String> map) {
        this.modeName = str;
        this.modeData = map;
    }
}
