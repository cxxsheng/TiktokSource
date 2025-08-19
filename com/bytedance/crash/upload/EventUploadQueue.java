package com.bytedance.crash.upload;

import X.RunnableC1264070itG;
import android.text.TextUtils;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.event.EnsureReportData;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class EventUploadQueue {
    public static void enqueue(EventBody eventBody) {
        enqueue(null, eventBody);
    }

    public static void enqueue(Object obj, EventBody eventBody) {
        JSONObject json = eventBody.getJson();
        String strOptString = json.optString("log_type");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = null;
        }
        String strOptString2 = json.optString("stack");
        String strOptString3 = json.optString("event_type");
        String strOptString4 = json.optString("java_data");
        String strOptString5 = json.optString("stack");
        String str = "core_exception_monitor";
        if (strOptString3.equals(BgAudioManagerClient.API_CALLBACK_EXCEPTION)) {
            RunnableC1264070itG appEnsureManager = MonitorManager.getAppEnsureManager();
            appEnsureManager.getClass();
            String strOptString6 = json.optString("message");
            if (!TextUtils.isEmpty(strOptString)) {
                str = strOptString;
            }
            if (appEnsureManager.LIZJ(str, strOptString6)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportJavaEnsure：isDrop:");
                sb.append(str);
                sb.append(" ");
                sb.append(strOptString6);
                StringBuilderCache.release(sb);
                return;
            }
            appEnsureManager.LJIIIIZZ(new EnsureReportData(str, strOptString2, null, json, BgAudioManagerClient.API_CALLBACK_EXCEPTION));
            return;
        }
        if (!strOptString3.equals("native_exception")) {
            return;
        }
        RunnableC1264070itG appEnsureManager2 = MonitorManager.getAppEnsureManager();
        appEnsureManager2.getClass();
        if (!TextUtils.isEmpty(strOptString)) {
            str = strOptString;
        }
        String strOptString7 = json.optString("message");
        if (appEnsureManager2.LIZJ(str, strOptString7)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportNativeEnsure：isDrop:");
            sb2.append(str);
            sb2.append(" ");
            sb2.append(strOptString7);
            StringBuilderCache.release(sb2);
            return;
        }
        appEnsureManager2.LJIIIIZZ(new EnsureReportData(str, strOptString4, strOptString5, json, "native_exception"));
    }
}
