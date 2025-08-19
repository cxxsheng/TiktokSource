package com.bytedance.ies.bullet.service.monitor.intercept;

import X.C1526940pjF;
import X.C823300WBh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletMonitorIntercept;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.Identifier;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletTeaReporter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(166));

    public static void LIZ(MonitorConfig config, ReportInfo info, String str, String str2) {
        MonitorSettingsConfig monitorSettingsConfig;
        String strLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(info, "info");
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService == null || (monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class)) == null) {
            monitorSettingsConfig = MonitorSettingsConfig.LJIIIZ;
        }
        try {
            String[] strArrLIZJ = monitorSettingsConfig.LIZJ();
            if (strArrLIZJ != null && ArraysKt___ArraysKt.contains(strArrLIZJ, info.getEventName())) {
                return;
            }
            Function3 function3 = (Function3) LIZ.getValue();
            String eventName = info.getEventName();
            String url = info.getUrl();
            Identifier pageIdentifier = info.getPageIdentifier();
            String strLIZ2 = null;
            if (pageIdentifier != null) {
                strLIZ = pageIdentifier.LIZ();
            } else {
                strLIZ = null;
            }
            if (!((Boolean) function3.invoke(eventName, url, strLIZ)).booleanValue()) {
                BulletMonitorIntercept intercept = config.getIntercept();
                if (intercept != null) {
                    String eventName2 = info.getEventName();
                    String url2 = info.getUrl();
                    Identifier pageIdentifier2 = info.getPageIdentifier();
                    if (pageIdentifier2 != null) {
                        strLIZ2 = pageIdentifier2.LIZ();
                    }
                    if (!intercept.shouldReportToTea(eventName2, url2, strLIZ2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            C823300WBh.LIZIZ(jSONObject, info.getCategory());
            C823300WBh.LIZIZ(jSONObject, info.getMetrics());
            C823300WBh.LIZIZ(jSONObject, info.getExtra());
            C823300WBh.LIZIZ(jSONObject, info.getCommon());
            jSONObject.put("bid", str);
            jSONObject.put("virtual_aid", str2);
            Function2<String, JSONObject, Unit> teaReporter = config.getTeaReporter();
            if (teaReporter == null) {
                MonitorReportService.Companion.getClass();
                teaReporter = C1526940pjF.LIZ().getMonitorConfig().getTeaReporter();
                if (teaReporter == null) {
                    return;
                }
            }
            teaReporter.invoke(info.getEventName(), jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.int11.bul22", "rtea1", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletReportInterceptorDelegate reportTea failed: ");
            sb.append(e);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "Monitor-Report");
        }
    }
}
