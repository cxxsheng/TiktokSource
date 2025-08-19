package com.bytedance.framwork.core.sdklib.apm6;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.downgrade.DowngradeController;
import com.bytedance.framwork.core.sdklib.apm6.header.HeaderManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class Monitor {
    public static ConcurrentHashMap<Long, Long> headerIds = new ConcurrentHashMap<>();
    public static PersistentBuffer persistentBuffer;
    public volatile boolean inited;

    public static class InnerHolder {
        public static final Monitor holder = new Monitor();
    }

    public static Monitor getInstance() {
        return InnerHolder.holder;
    }

    private synchronized void ensureInited() {
        if (this.inited) {
            return;
        }
        this.inited = true;
        if (SDKContext.isDebugMode()) {
            Logger.d("APM-SDK", "Initializing SlardarHandler...");
        }
        persistentBuffer = new PersistentBuffer(DiskEnvironmentHelper.getPersistentFile(), DiskEnvironmentHelper.getFlushDirectory());
        LogReporter.getInstance().setPersistentBuffer(persistentBuffer);
        LogReporter.getInstance().init();
        LogSender.getInstance().init();
    }

    public void record(long j, JSONObject jSONObject) {
        try {
            if (!DowngradeController.getInstance().uploadEnabled(jSONObject, (int) j)) {
                if (SDKContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("push failed: event(aid=");
                    sb.append(j);
                    sb.append(" is downgraded: ");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    Logger.d("APM-SDK", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            if (!headerIds.containsKey(Long.valueOf(j))) {
                headerIds.put(Long.valueOf(j), Long.valueOf(HeaderManager.getInstance().init(j, SDKContext.getHeaderInfo(j))));
            }
            ensureInited();
            try {
                if (JSONObjectProtectorUtils.getJSONObject(jSONObject, "_debug_self") == null) {
                    jSONObject.put("_debug_self", new JSONObject());
                }
                new JSONObject().put("sdk_report_from", "apm6");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.Monitor", "rec", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (SDKContext.isDebugMode()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("record:");
                sb2.append(j);
                sb2.append(" ");
                sb2.append(jSONObject);
                Logger.d("APM-SDK", StringBuilderCache.release(sb2));
            }
            persistentBuffer.push(j, headerIds.get(Long.valueOf(j)).longValue(), jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.Monitor", "rec", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "record", th);
        }
    }
}
