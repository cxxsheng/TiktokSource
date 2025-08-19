package com.dragon.reader.lib.monitor.duration;

import com.GlobalProxyLancet;
import com.dragon.reader.lib.monitor.CommonConst$STATUS;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class DurationMonitor {
    public static final DurationMonitor LIZ = new DurationMonitor();

    @JvmStatic
    public static final long recordStart() {
        return System.nanoTime();
    }

    @JvmStatic
    public static final void recordParaBindProcessEnd(IReaderMonitor iReaderMonitor, int i, long j, boolean z, CommonConst$STATUS commonConst$STATUS) throws JSONException {
        String str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("use_tt_engine", String.valueOf(z));
        map2.put("status", commonConst$STATUS.getValue());
        DurationMonitor durationMonitor = LIZ;
        if (i == 0 || i == 1 || (i != 2 && i != 3)) {
            str = "bdreader_para_bind_process_normal";
        } else {
            str = "bdreader_para_bind_process_epub";
        }
        durationMonitor.getClass();
        LIZ(iReaderMonitor, str, j, map2, map);
    }

    public static void LIZ(IReaderMonitor iReaderMonitor, String str, long j, Map map, Map map2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", (j / 1000) / 100);
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry2 : ((HashMap) map).entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            if (iReaderMonitor != null) {
                iReaderMonitor.LIZ(str, jSONObject2, jSONObject, null);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, IReaderMonitor iReaderMonitor, int i, long j, int i2, boolean z, long j2, long j3) throws JSONException {
        String str2;
        HashMap map = new HashMap();
        map.put("page_size", String.valueOf(i2));
        map.put("create_page_duration", String.valueOf(j2));
        map.put("layout_duration", String.valueOf(j3));
        long jNanoTime = System.nanoTime() - j;
        HashMap map2 = new HashMap();
        map2.put("cache", String.valueOf(z));
        map2.put("layout_type", str);
        DurationMonitor durationMonitor = LIZ;
        if (i == 0 || i == 1 || (i != 2 && i != 3)) {
            str2 = "bdreader_parse_and_layout_normal";
        } else {
            str2 = "bdreader_parse_and_layout_epub";
        }
        durationMonitor.getClass();
        LIZ(iReaderMonitor, str2, jNanoTime, map2, map);
    }
}
