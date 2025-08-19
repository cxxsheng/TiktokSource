package com.bytedance.services.apm.api;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class QuotaHelper {
    public static long sAid;
    public static final ConcurrentHashMap<String, QuotaHelper> sAidToQuotaHelper = new ConcurrentHashMap<>();
    public static String sApmCheckUrl;
    public static long sHostAidForSDKMonitor;
    public static String sSdkCheckUrl;
    public long backoffDestTime;
    public boolean isInQuota;
    public int longBackoffCount;
    public final String mPath;
    public boolean preNetworkError;
    public int shortBackoffCount;

    private void quitQuotaStatus() {
        this.isInQuota = false;
        this.preNetworkError = false;
        this.longBackoffCount = 0;
        this.shortBackoffCount = 0;
        this.backoffDestTime = 0L;
    }

    public boolean isBackoffDuration() {
        if (System.currentTimeMillis() <= this.backoffDestTime) {
            return true;
        }
        return false;
    }

    public synchronized boolean isInQuotaStatus() {
        if (!this.isInQuota) {
            return false;
        }
        if (isBackoffDuration()) {
            return true;
        }
        return checkQuotaStatus();
    }

    private void startLongBackoff() {
        int i = this.longBackoffCount;
        if (i < 6) {
            this.longBackoffCount = i + 1;
        }
        this.backoffDestTime = Math.max(System.currentTimeMillis() + (this.longBackoffCount * 5 * 60000), this.backoffDestTime);
    }

    private void startShortBackoff() {
        int i = this.shortBackoffCount;
        if (i < 5) {
            this.shortBackoffCount = i + 1;
        }
        this.backoffDestTime = Math.max(System.currentTimeMillis() + (((int) Math.pow(2.0d, this.shortBackoffCount)) * 15 * 1000), this.backoffDestTime);
    }

    private boolean checkQuotaStatus() throws JSONException {
        String str;
        IHttpService iHttpService;
        boolean z;
        boolean z2;
        if (TextUtils.isEmpty(sApmCheckUrl)) {
            str = sSdkCheckUrl;
        } else {
            str = sApmCheckUrl;
        }
        long j = sAid;
        if (j <= 0) {
            j = sHostAidForSDKMonitor;
        }
        if (!TextUtils.isEmpty(str) && j != 0 && (iHttpService = (IHttpService) ServiceManager.getService(IHttpService.class)) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("aid", Long.valueOf(j));
                jSONObject.put("os", "Android");
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.mPath);
                HttpResponse httpResponseDoPost = iHttpService.doPost(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), null);
                if (httpResponseDoPost != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (httpResponseDoPost.getResponseBytes() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z & z2) {
                    String strOptString = new JSONObject(new String(httpResponseDoPost.getResponseBytes())).optString("quota_status");
                    if (TextUtils.isEmpty(strOptString)) {
                        quitQuotaStatus();
                        return false;
                    }
                    if (TextUtils.equals(strOptString, "long escape")) {
                        quitQuotaStatus();
                        startLongBackoff();
                        return false;
                    }
                    startLongBackoff();
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ser.apm.api.QuotaHelper", "checkQuotaStatus", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void setAppAid(long j) {
        sAid = j;
    }

    public static void setHostAid(long j) {
        sHostAidForSDKMonitor = j;
    }

    public QuotaHelper(String str) {
        this.mPath = str;
    }

    public static void setApmHost(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        sb.append("/monitor/collect/quota_status");
        sApmCheckUrl = StringBuilderCache.release(sb);
    }

    public static void setSdkMonitorHost(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        sb.append("/monitor/collect/quota_status");
        sSdkCheckUrl = StringBuilderCache.release(sb);
    }

    public synchronized boolean checkEnterQuota(String str) {
        if ("drop data".equals(str)) {
            this.isInQuota = true;
            startLongBackoff();
            return true;
        }
        quitQuotaStatus();
        return false;
    }

    public synchronized void delayReport(long j) {
        this.backoffDestTime = Math.max(this.backoffDestTime, System.currentTimeMillis() + (j * 1000));
    }

    public static QuotaHelper getInstance(String str) {
        ConcurrentHashMap<String, QuotaHelper> concurrentHashMap = sAidToQuotaHelper;
        if (concurrentHashMap.get(str) == null) {
            synchronized (QuotaHelper.class) {
                if (concurrentHashMap.get(str) == null) {
                    concurrentHashMap.put(str, new QuotaHelper(str));
                }
            }
        }
        return concurrentHashMap.get(str);
    }

    public synchronized boolean checkEnterBackoff(HttpResponse httpResponse) {
        if (httpResponse != null) {
            if (httpResponse.getStatusCode() > 0) {
                if (500 <= httpResponse.getStatusCode() && httpResponse.getStatusCode() <= 600) {
                    if (this.preNetworkError) {
                        startLongBackoff();
                    }
                    this.preNetworkError = true;
                    return true;
                }
                if (httpResponse.getStatusCode() != 200) {
                    this.preNetworkError = true;
                }
                return false;
            }
        }
        if (this.preNetworkError) {
            startShortBackoff();
        }
        this.preNetworkError = true;
        return true;
    }
}
