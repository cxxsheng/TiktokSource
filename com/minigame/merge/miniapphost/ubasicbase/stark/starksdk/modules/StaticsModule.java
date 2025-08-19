package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0IZ9;
import X.C472290IXg;
import X.C473260IaP;
import X.C473750IbC;
import X.C484220Is5;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class StaticsModule implements IBridgeModule {
    public long LIZ;
    public long LIZIZ;
    public final ArrayList<Integer> LIZJ = new ArrayList<>();
    public long LIZLLL = -2147483648L;
    public final BdpAppContext LJ;

    @UNBridgeMethod
    public void collectCpuInfo() {
        BdpLogger.i("StaticsModule", "collectCpuInfo");
        if (Build.VERSION.SDK_INT < 26) {
            this.LIZ = LIZ();
            this.LIZIZ = LIZIZ();
        }
    }

    public static long LIZ() throws Throwable {
        String strLIZJ = LIZJ("/proc/stat");
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                String[] strArrSplit = strLIZJ.split(" ");
                int length = strArrSplit.length;
                long j = 0;
                for (int i = 2; i < length; i++) {
                    j += Long.parseLong(strArrSplit[i]);
                }
                return j;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.sta13", "gtotcpti", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("StaticsModule", e.getMessage());
                return -1L;
            }
        }
        return -1L;
    }

    public static long LIZIZ() throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/");
        sb.append(iMyPid);
        sb.append("/stat");
        String strLIZJ = LIZJ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                String[] strArrSplit = strLIZJ.split(" ");
                long j = 0;
                int i = 13;
                do {
                    j += Long.parseLong(strArrSplit[i]);
                    i++;
                } while (i <= 16);
                return j;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.sta13", "gtotprcpti", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("StaticsModule", e.getMessage());
                return -1L;
            }
        }
        return -1L;
    }

    public StaticsModule(BdpAppContext bdpAppContext) {
        this.LJ = bdpAppContext;
    }

    public static String LIZJ(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)), 4096);
            try {
                try {
                    String line = bufferedReader.readLine();
                    IOUtils.close(bufferedReader);
                    return line;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.sta13", "reafirlin1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("StaticsModule", e.getMessage());
                    IOUtils.close(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                IOUtils.close(bufferedReader2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(bufferedReader2);
            throw th;
        }
    }

    @UNBridgeMethod
    public void applogReport(@UNBridgeParam("event") String str, @UNBridgeParam("params") JSONObject jSONObject) throws JSONException {
        C484220Is5 c484220Is5;
        try {
            synchronized (C484220Is5.LJ) {
                c484220Is5 = C484220Is5.LJFF;
            }
            if (c484220Is5 != null) {
                jSONObject.put("app_name", c484220Is5.LIZIZ);
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, c484220Is5.LIZLLL);
                jSONObject.put(Constants.APP_ID, c484220Is5.LIZJ);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.sta13", "app3r", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C473750IbC.LIZ(this.LJ, str, C472290IXg.LIZIZ.LIZJ.getEngineCode(), jSONObject);
    }

    @UNBridgeMethod
    public void applogReportPerformance(@UNBridgeParam("event") String str, @UNBridgeParam("params") JSONObject jSONObject) throws Throwable {
        if (Build.VERSION.SDK_INT < 26 && this.LIZ > 0 && this.LIZIZ > 0) {
            try {
                long jLIZ = LIZ();
                long jLIZIZ = LIZIZ();
                if (jLIZ > 0 && jLIZIZ > 0) {
                    int iRound = Math.round((((jLIZIZ - this.LIZIZ) * 1.0f) / (jLIZ - this.LIZ)) * 100.0f);
                    this.LIZJ.add(Integer.valueOf(iRound));
                    long j = iRound;
                    if (j > this.LIZLLL) {
                        this.LIZLLL = j;
                    }
                    int iIntValue = 0;
                    for (int i = 0; i < this.LIZJ.size(); i++) {
                        iIntValue += this.LIZJ.get(i).intValue();
                    }
                    jSONObject.put("max_cpu_ratio", this.LIZLLL);
                    jSONObject.put("avg_cpu_ratio", iIntValue / this.LIZJ.size());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.sta13", "app3rper", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("StaticsModule", e.getMessage());
            }
        }
        BdpLogger.i("StaticsModule", String.format("applogReport event=%s params=%s", str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        if (((GameTimeline) this.LJ.getService(GameTimeline.class)).isPerformanceTest()) {
            ((GameTimeline) this.LJ.getService(GameTimeline.class)).performanceMonitor(jSONObject);
        }
        C473750IbC.LIZ(this.LJ, str, C472290IXg.LIZIZ.LIZJ.getEngineCode(), jSONObject);
    }

    @UNBridgeMethod
    public void sendtoTAQ(@UNBridgeParam("tag") String str, @UNBridgeParam("data") JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "embeded_ad");
            jSONObject2.put("label", "convert");
            jSONObject2.put("source", "mini program");
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", ProfileManager.VERSION);
            jSONObject2.put("launch_from", "ad");
            jSONObject2.put("report_event_from", "microsdk");
            jSONObject2.put("report_event_sence", "from_external");
            if (jSONObject.has("convert_id")) {
                jSONObject2.put("convert_id", jSONObject.optString("convert_id"));
            }
            if (jSONObject.has("event_type")) {
                jSONObject2.put("event_type", jSONObject.optString("event_type"));
            }
            if (jSONObject.has("event_value")) {
                jSONObject2.put("event_value", jSONObject.optString("event_value"));
            }
            if (jSONObject.has(MiPushMessage.KEY_EXTRA)) {
                StringBuffer stringBuffer = new StringBuffer();
                JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_EXTRA);
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject3.opt(next);
                    jSONObject2.put(next, objOpt);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append("=");
                    sb.append(objOpt);
                    stringBuffer.append(StringBuilderCache.release(sb));
                    if (itKeys.hasNext()) {
                        stringBuffer.append("&");
                    }
                }
                jSONObject2.put("event_properties", stringBuffer.toString());
            }
            JSONObject query = this.LJ.getAppInfo().getSchemeInfo().getQuery();
            if (query != null && query.has("ad_params")) {
                JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(query, "ad_params");
                Iterator<String> itKeys2 = jSONObject4.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject2.put(next2, jSONObject4.opt(next2));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.sta13", "sen14taq", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendToTAQ, tag->");
        sb2.append(str);
        BdpLogger.d("StaticsModule", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sendToTAQ, data->");
        sb3.append(jSONObject2);
        BdpLogger.d("StaticsModule", StringBuilderCache.release(sb3));
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str, this.LJ, null, null);
        c473260IaPLIZ.LIZ.addKVJsonObject(jSONObject2);
        c473260IaPLIZ.LIZ();
    }
}
