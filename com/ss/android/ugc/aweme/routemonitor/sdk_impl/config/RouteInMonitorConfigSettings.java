package com.ss.android.ugc.aweme.routemonitor.sdk_impl.config;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.route_monitor.impl.route_in.config.RouteInMonitorConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("route_in_monitor_mode_configuration")
/* loaded from: classes.dex */
public final class RouteInMonitorConfigSettings {

    @Group(isDefault = true, value = "默认数据")
    public static final RouteInMonitorConfig LIZ = new RouteInMonitorConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RouteInMonitorConfigSettings$getConfiguration$2) new Function0<RouteInMonitorConfig>() { // from class: com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.RouteInMonitorConfigSettings$getConfiguration$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ RouteInMonitorConfig invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            RouteInMonitorConfig routeInMonitorConfig = RouteInMonitorConfigSettings.LIZ;
            RouteInMonitorConfig routeInMonitorConfig2 = (RouteInMonitorConfig) c385001UvLJ.LJII("route_in_monitor_mode_configuration", "com/ss/android/ugc/aweme/routemonitor/sdk_impl/config/RouteInMonitorConfigSettings", RouteInMonitorConfig.class, routeInMonitorConfig, "ExpGroup1");
            if (routeInMonitorConfig2 == null) {
                RouteInMonitorConfig routeInMonitorConfig3 = RouteInMonitorConfigSettings.LIZ;
                return routeInMonitorConfig;
            }
            return routeInMonitorConfig2;
        }
    });
}
