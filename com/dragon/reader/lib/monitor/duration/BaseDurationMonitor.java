package com.dragon.reader.lib.monitor.duration;

import com.GlobalProxyLancet;
import com.dragon.reader.lib.monitor.CommonConst$STATUS;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BaseDurationMonitor {
    public final long recordStart() {
        return System.nanoTime();
    }

    public static void LIZ(BaseDurationMonitor baseDurationMonitor, IReaderMonitor iReaderMonitor, String str, int i, Map map) throws JSONException {
        baseDurationMonitor.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            if (i == 0) {
                jSONObject2.put("status", CommonConst$STATUS.FAIL.getValue());
            } else {
                jSONObject2.put("status", String.valueOf(i));
            }
            if (iReaderMonitor != null) {
                iReaderMonitor.LIZ(str, jSONObject2, jSONObject, null);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(IReaderMonitor iReaderMonitor, String str, long j, Map map, Map map2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", (j / 1000) / 100);
            for (Map.Entry entry : ((HashMap) map2).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry2 : ((HashMap) map).entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put("status", CommonConst$STATUS.SUCCESS.getValue());
            if (iReaderMonitor != null) {
                iReaderMonitor.LIZ(str, jSONObject2, jSONObject, null);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
