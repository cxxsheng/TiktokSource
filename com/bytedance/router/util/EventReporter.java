package com.bytedance.router.util;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.IEventAbility;
import com.bytedance.router.RouteManagerDefaultConfigProvider;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class EventReporter {
    public static final IEventAbility eventAbility = RouteManagerDefaultConfigProvider.getEventAbility();

    public static void reportEvent(String str, JSONObject jSONObject) {
        IEventAbility iEventAbility = eventAbility;
        if (iEventAbility != null) {
            iEventAbility.report(str, jSONObject);
        }
    }

    public static void reportSmartRouterResult(String str, boolean z, String str2, String str3, String str4, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api", str);
            jSONObject.put("result", z);
            jSONObject.put("url", str2);
            if (!TextUtils.isEmpty(str2)) {
                Uri uri = Uri.parse(str2);
                jSONObject.put("scheme", uri.getScheme());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append(uri.getPath());
                jSONObject.put("host_path", StringBuilderCache.release(sb));
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str3);
            jSONObject.put("target", str4);
            long jUptimeMillis = 0;
            if (j != 0) {
                jUptimeMillis = SystemClock.uptimeMillis() - j;
            }
            jSONObject.put("cost_time", jUptimeMillis);
            jSONObject.put("stack", Log.getStackTraceString(new Throwable()));
            reportEvent("smart_router_result", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ro.uti.EventReporter", "reportSmartRouterResult", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
