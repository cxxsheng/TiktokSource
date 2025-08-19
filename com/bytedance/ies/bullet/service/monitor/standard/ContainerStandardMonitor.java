package com.bytedance.ies.bullet.service.monitor.standard;

import X.C1526940pjF;
import android.view.View;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.standard.ContainerType;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ContainerStandardMonitor {
    public static final ContainerStandardMonitor INSTANCE = new ContainerStandardMonitor();
    public static final ConcurrentHashMap<String, Integer> schemaLogMap = new ConcurrentHashMap<>(16);

    private final boolean enableCollect() {
        MonitorSettingsConfig monitorSettingsConfig;
        IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportServiceLIZ == null) {
            MonitorReportService.Companion.getClass();
            iMonitorReportServiceLIZ = C1526940pjF.LIZ();
        }
        MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null) {
            monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class);
        } else {
            monitorSettingsConfig = null;
        }
        if (monitorConfig.getLogSwitch() || monitorSettingsConfig == null || monitorSettingsConfig.LJFF()) {
            return true;
        }
        return false;
    }

    public final void invalidateID(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!enableCollect()) {
            return;
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidateID_");
        sb.append(sessionId);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Standard");
        ContainerStandardApi.INSTANCE.invalidateID(sessionId);
        schemaLogMap.remove(sessionId);
    }

    public final void batchCollect(String sessionId, JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(data, "data");
        ContainerStandardApi.INSTANCE.batchCollect(sessionId, data);
    }

    public final void addContext(String monitorId, String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ContainerStandardApi.INSTANCE.addContext(monitorId, key, value);
    }

    public final void attach(String sessionId, View view, String type) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!enableCollect()) {
            return;
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach_");
        sb.append(sessionId);
        sb.append('_');
        sb.append(type);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Standard");
        if (Intrinsics.areEqual(type, "lynx") || Intrinsics.areEqual(type, "web")) {
            ContainerStandardApi.INSTANCE.attach(sessionId, new ContainerType(view, type));
        }
    }

    public final void collect(String sessionId, String field, Object data) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!enableCollect()) {
            return;
        }
        if (!IConditionCallKt.enableALogMemoryLeakFix()) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collect_");
            sb.append(sessionId);
            sb.append('_');
            sb.append(field);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Standard");
        }
        if (Intrinsics.areEqual(field, "schema") || Intrinsics.areEqual(field, "open_time")) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = schemaLogMap;
            if (!concurrentHashMap.contains(sessionId)) {
                concurrentHashMap.put(sessionId, 1);
            } else {
                return;
            }
        }
        if (data instanceof String) {
            ContainerStandardApi.INSTANCE.collectString(sessionId, field, (String) data);
            return;
        }
        if (data instanceof Boolean) {
            ContainerStandardApi.INSTANCE.collectBoolean(sessionId, field, ((Boolean) data).booleanValue());
            return;
        }
        if (data instanceof Integer) {
            ContainerStandardApi.INSTANCE.collectInt(sessionId, field, ((Integer) data).intValue());
        } else if (data instanceof Long) {
            ContainerStandardApi.INSTANCE.collectLong(sessionId, field, ((Long) data).longValue());
        } else {
            ContainerStandardApi.INSTANCE.collectString(sessionId, field, data.toString());
        }
    }

    public final void reportError(View view, String sessionId, int i, String errorMsg, String virtualAid, String biz) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(virtualAid, "virtualAid");
        Intrinsics.checkNotNullParameter(biz, "biz");
        if (!enableCollect()) {
            return;
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportError_");
        sb.append(sessionId);
        sb.append('_');
        sb.append(i);
        sb.append('_');
        sb.append(errorMsg);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Monitor-Standard");
        ContainerStandardApi.INSTANCE.reportContainerError(view, sessionId, new ContainerError(i, errorMsg, virtualAid, biz));
    }
}
