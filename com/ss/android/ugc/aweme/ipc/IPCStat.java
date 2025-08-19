package com.ss.android.ugc.aweme.ipc;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.NumberFormat;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IPCStat {
    public static final boolean DEBUG = false;
    public static ConcurrentHashMap<String, IPCOptStat> statMap = new ConcurrentHashMap<>();
    public static AtomicInteger statCount = new AtomicInteger(0);
    public static final int MAX_STAT_THRESHOLD = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    public static class IPCOptStat {
        public int hitCount;
        public int lostCount;
    }

    public static void dumpStat() {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : statMap.keySet()) {
            IPCOptStat iPCOptStat = statMap.get(str);
            if (iPCOptStat != null) {
                stringBuffer.append(str);
                stringBuffer.append("\t");
                stringBuffer.append(iPCOptStat.hitCount);
                stringBuffer.append("\t");
                stringBuffer.append(iPCOptStat.lostCount);
                stringBuffer.append("\t");
                stringBuffer.append(calPercent(iPCOptStat.hitCount, iPCOptStat.lostCount));
                stringBuffer.append("\n");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dump every ");
        sb.append(MAX_STAT_THRESHOLD);
        sb.append("\n");
        sb.append(stringBuffer.toString());
        StringBuilderCache.release(sb);
    }

    public static void reportOptCompareResult() throws JSONException {
        if (statCount.get() < MAX_STAT_THRESHOLD) {
            return;
        }
        try {
            if (DEBUG) {
                dumpStat();
            }
            statCount.set(0);
            for (String str : statMap.keySet()) {
                IPCOptStat iPCOptStat = statMap.get(str);
                if (iPCOptStat != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ipc_type", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("hit_count", iPCOptStat.hitCount);
                    jSONObject2.put("lost_count", iPCOptStat.lostCount);
                    ApmAgent.monitorEvent("ipc_opt_stat", jSONObject, jSONObject2, null);
                }
            }
            statMap.clear();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ip.ipc8", "roptcom13res", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String calPercent(int i, int i2) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(numberFormat.format((i / (i + i2)) * 100.0f));
        sb.append("%");
        return StringBuilderCache.release(sb);
    }

    public static void compareOpt(String str, String str2, String str3) throws JSONException {
        statCount.incrementAndGet();
        boolean zEquals = TextUtils.equals(str2, str3);
        IPCOptStat iPCOptStat = statMap.get(str);
        if (iPCOptStat == null) {
            iPCOptStat = new IPCOptStat();
            statMap.put(str, iPCOptStat);
        }
        if (zEquals) {
            iPCOptStat.hitCount++;
        } else {
            iPCOptStat.lostCount++;
        }
        reportOptCompareResult();
    }
}
