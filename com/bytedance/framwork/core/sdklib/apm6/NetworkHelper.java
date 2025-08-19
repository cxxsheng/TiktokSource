package com.bytedance.framwork.core.sdklib.apm6;

import O.O;
import X.C1284350jPy;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.downgrade.DowngradeController;
import com.bytedance.framwork.core.sdklib.apm6.downgrade.DowngradeInfo;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IZstdCompress;
import com.bytedance.services.apm.api.IZstdDict;
import com.bytedance.services.apm.api.QuotaHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.MonitorLancet;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class NetworkHelper {
    public int callstackDepth;
    public int channelPosition;
    public int compressType;
    public String lastChannelUrl;
    public volatile boolean moreChannelSwitch;
    public String redirectHost;
    public IZstdDict zstdDict;
    public IZstdCompress zstdService;

    public static class InnerHolder {
        public static NetworkHelper instance = new NetworkHelper();
    }

    private HttpResponse sendLog(String str, byte[] bArr) {
        return com_bytedance_framwork_core_sdklib_apm6_NetworkHelper_com_ss_android_ugc_aweme_lancet_MonitorLancet_sendLog(this, str, bArr);
    }

    public static NetworkHelper getInstance() {
        return InnerHolder.instance;
    }

    public NetworkHelper() {
    }

    private String getReportUrl() {
        List<String> reportList = LogReportController.getInstance().getReportList();
        if (!TextUtils.isEmpty(this.redirectHost)) {
            if (reportList != null && reportList.size() > 0) {
                try {
                    return O.C("https://", this.redirectHost, new URL(reportList.get(0)).getPath());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.NetworkHelper", "getReportUrl", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return null;
        }
        if (!TextUtils.isEmpty(this.lastChannelUrl)) {
            return this.lastChannelUrl;
        }
        if (this.moreChannelSwitch) {
            this.channelPosition++;
        }
        if (reportList == null) {
            return null;
        }
        int size = reportList.size();
        int i = this.channelPosition;
        if (size > i && i >= 0) {
            return reportList.get(i);
        }
        this.channelPosition = 0;
        return reportList.get(0);
    }

    private void dealWithSettingsInfoAndData(JSONObject jSONObject) {
        SDKMonitor sDKMonitorUtils;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings_info");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null && (sDKMonitorUtils = SDKMonitorUtils.getInstance(next)) != null) {
                    sDKMonitorUtils.updateWithSpecificAidResult(jSONObjectOptJSONObject2);
                }
            }
        }
    }

    public void setCompressType(int i) {
        if (i == 2) {
            if (System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "dict_interval", 0).getLong("force_zstd_timestamp", 0L) <= 3600000) {
                this.compressType = 1;
                return;
            }
        }
        this.compressType = i;
    }

    private JSONObject getData(HttpResponse httpResponse) throws JSONException {
        String str;
        try {
            JSONObject jSONObject = new JSONObject(new String(httpResponse.getResponseBytes()));
            Map<String, String> headers = httpResponse.getHeaders();
            if (headers != null && !headers.isEmpty()) {
                str = headers.get("ran");
                if (TextUtils.isEmpty(str)) {
                    str = headers.get("Ran");
                }
            } else {
                str = null;
            }
            try {
                String strOptString = jSONObject.optString("data");
                boolean zIsEmpty = true;
                if (!strOptString.isEmpty()) {
                    if (!TextUtils.isEmpty(str)) {
                        String strDecodeData = decodeData(strOptString.getBytes(), str);
                        jSONObject = new JSONObject(strDecodeData);
                        zIsEmpty = true ^ TextUtils.isEmpty(strDecodeData);
                    } else {
                        jSONObject = new JSONObject(new String(strOptString.getBytes()));
                    }
                }
                if (!zIsEmpty) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("message", "success");
                    return jSONObject2;
                }
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.NetworkHelper", "gd", "java/lang/Throwable", ProfileManager.VERSION);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("message", "success");
                return jSONObject3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.NetworkHelper", "gd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public boolean sendLog(byte[] bArr) {
        boolean z;
        Object obj;
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        try {
            String reportUrl = getReportUrl();
            HttpResponse httpResponseSendLog = sendLog(reportUrl, bArr);
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = new StringBuilder("http result:");
                if (httpResponseSendLog == null) {
                    obj = -1;
                } else {
                    obj = httpResponseSendLog.getStatusCode() + " header:" + httpResponseSendLog.getHeaders();
                }
                sb.append(obj);
                Logger.d("APM-SDK", sb.toString());
            }
            this.redirectHost = null;
            this.lastChannelUrl = null;
            if (httpResponseSendLog != null && httpResponseSendLog.getStatusCode() > 0) {
                z = false;
            } else {
                z = true;
            }
            this.moreChannelSwitch = z;
            if (QuotaHelper.getInstance("/monitor/collect/batch/").checkEnterBackoff(httpResponseSendLog)) {
                if (SDKContext.isDebugMode()) {
                    Logger.i("APM-SDK", "need enter backoff status");
                }
                return false;
            }
            JSONObject data = getData(httpResponseSendLog);
            dealWithSettingsInfoAndData(data);
            if (data == null || httpResponseSendLog.getStatusCode() != 200) {
                return false;
            }
            String strOptString = data.optString("message");
            String strOptString2 = data.optString("redirect");
            long jOptLong = data.optLong("delay");
            if (data.optLong("server_code", 0L) == 10001 && this.compressType == 2 && this.zstdService != null && this.callstackDepth == 0) {
                this.compressType = 1;
                KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "dict_interval", 0).edit().putLong("dict_interval", 0L).putLong("force_zstd_timestamp", System.currentTimeMillis()).commit();
                this.callstackDepth++;
                boolean zSendLog = sendLog(bArr);
                this.callstackDepth--;
                return zSendLog;
            }
            this.lastChannelUrl = reportUrl;
            JSONObject jSONObjectOptJSONObject = data.optJSONObject("downgrade_rule");
            if (jSONObjectOptJSONObject != null) {
                DowngradeController.getInstance().setDowngradeInfo(DowngradeInfo.parse(jSONObjectOptJSONObject), true);
            }
            this.redirectHost = strOptString2;
            if (jOptLong > 0) {
                QuotaHelper.getInstance("/monitor/collect/batch/").delayReport(jOptLong);
            }
            boolean zCheckEnterQuota = QuotaHelper.getInstance("/monitor/collect/batch/").checkEnterQuota(strOptString);
            if (SDKContext.isDebugMode()) {
                Logger.i("APM-SDK", "/monitor/collect/batch/ check enter quota:" + zCheckEnterQuota);
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.NetworkHelper", "senl", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "sendLog failed.", th);
            return false;
        }
    }

    private String decodeData(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(Base64.decode(bArr, 0))).replaceAll("\\$+$", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.NetworkHelper", "decd", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "NetworkHelper->decodeData method error");
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012b A[EXC_TOP_SPLITTER, PHI: r9
      0x012b: PHI (r9v1 byte[]) = (r9v0 byte[]), (r9v0 byte[]), (r9v0 byte[]), (r9v0 byte[]), (r9v5 byte[]), (r9v6 byte[]) binds: [B:8:0x002d, B:17:0x004f, B:22:0x0061, B:24:0x006f, B:26:0x0077, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.services.apm.api.HttpResponse com_bytedance_framwork_core_sdklib_apm6_NetworkHelper__sendLog$___twin___(java.lang.String r11, byte[] r12) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.sdklib.apm6.NetworkHelper.com_bytedance_framwork_core_sdklib_apm6_NetworkHelper__sendLog$___twin___(java.lang.String, byte[]):com.bytedance.services.apm.api.HttpResponse");
    }

    public static HttpResponse com_bytedance_framwork_core_sdklib_apm6_NetworkHelper_com_ss_android_ugc_aweme_lancet_MonitorLancet_sendLog(NetworkHelper networkHelper, String str, byte[] bArr) {
        HttpResponse httpResponseCom_bytedance_framwork_core_sdklib_apm6_NetworkHelper__sendLog$___twin___ = networkHelper.com_bytedance_framwork_core_sdklib_apm6_NetworkHelper__sendLog$___twin___(str, bArr);
        MonitorLancet.detectMonitor(str, bArr, httpResponseCom_bytedance_framwork_core_sdklib_apm6_NetworkHelper__sendLog$___twin___);
        return httpResponseCom_bytedance_framwork_core_sdklib_apm6_NetworkHelper__sendLog$___twin___;
    }
}
