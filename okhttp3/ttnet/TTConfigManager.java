package okhttp3.ttnet;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Request;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TTConfigManager {
    public static volatile TTConfigManager mInstance;
    public static AtomicBoolean sIgnoreSlashEnabled = new AtomicBoolean(false);
    public final AtomicInteger mPingProbeTimeOut = new AtomicInteger(10000);
    public final AtomicInteger mPingKeepAliveInterval = new AtomicInteger(60000);
    public final CopyOnWriteArrayList<String> mPingKeepAliveHosts = new CopyOnWriteArrayList<>();
    public final AtomicBoolean mAppResume = new AtomicBoolean(true);
    public final AtomicBoolean mEnableIpReconnectQuickTest = new AtomicBoolean(false);
    public final AtomicInteger mReconnectTimeoutMs = new AtomicInteger(320);
    public final AtomicInteger mTriplicateIpNumbers = new AtomicInteger(0);
    public final AtomicBoolean mRequestRetryForceHttpDns = new AtomicBoolean(false);
    public final CopyOnWriteArrayList<Integer> mRequestRetryForceHttpDnsErrList = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<String> mRequestRetryForceHttpDnsHostList = new CopyOnWriteArrayList<>();
    public final RedirectRequestControlConfig mRedirectRequestControlConfig = new RedirectRequestControlConfig();
    public final List<String> mShareCookieHostList = new CopyOnWriteArrayList();
    public final AtomicBoolean mEnableTls1_1 = new AtomicBoolean(false);

    public static class RedirectRequestControlConfig {
        public final CopyOnWriteArrayList<String> mSecureHeaders = new CopyOnWriteArrayList<>();
        public final CopyOnWriteArrayList<String> mSecureRedirectWhiteList = new CopyOnWriteArrayList<>();
        public final AtomicBoolean mRmInsecureRedirectHeadersOutWhiteList = new AtomicBoolean(false);
        public final CopyOnWriteArrayList<String> mSecureRedirectBlackList = new CopyOnWriteArrayList<>();
        public final AtomicBoolean mDisableReportInsecureRedirect = new AtomicBoolean(false);
        public final AtomicBoolean mOnlyControlWebview = new AtomicBoolean(false);
        public final AtomicBoolean mReportFullUrl = new AtomicBoolean(false);
        public final AtomicBoolean mV2On = new AtomicBoolean(false);
        public final List<String> mKeepHeadersV2 = new ArrayList();
        public final List<String> mRmStdKeepHeadersV2 = new ArrayList();
    }

    public List<String> getPingKeepAliveHosts() {
        return this.mPingKeepAliveHosts;
    }

    public RedirectRequestControlConfig getRedirectRequestControlConfig() {
        return this.mRedirectRequestControlConfig;
    }

    public static boolean isIgnoreSlashEnabled() {
        return sIgnoreSlashEnabled.get();
    }

    public boolean enableTls1_1() {
        return this.mEnableTls1_1.get();
    }

    public boolean getAppResume() {
        return this.mAppResume.get();
    }

    public int getPingKeepAliveInterval() {
        return this.mPingKeepAliveInterval.get();
    }

    public int getReconnctTimeout() {
        return this.mReconnectTimeoutMs.get();
    }

    public int getTriplicateIpNumbers() {
        return this.mTriplicateIpNumbers.get();
    }

    public boolean isIpReconnQuickTestEnable() {
        return this.mEnableIpReconnectQuickTest.get();
    }

    public static TTConfigManager inst() {
        if (mInstance == null) {
            synchronized (TTConfigManager.class) {
                if (mInstance == null) {
                    mInstance = new TTConfigManager();
                }
            }
        }
        return mInstance;
    }

    public static void setIgnoreSlashEnabledV2(boolean z) {
        sIgnoreSlashEnabled.set(z);
    }

    public void setAppResume(boolean z) {
        this.mAppResume.set(z);
    }

    public static boolean inCookieHostList(String str) {
        return inCookieHostList(str, inst().mShareCookieHostList);
    }

    public void onServerConfigChanged(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        parseRedirectRequestControlConfig(jSONObject);
        parseMiscConfig(jSONObject);
    }

    public void parseMiscConfig(JSONObject jSONObject) {
        int iOptInt;
        if (jSONObject != null && (iOptInt = jSONObject.optInt("ttok_enable_tls1.1", -1)) >= 0) {
            AtomicBoolean atomicBoolean = this.mEnableTls1_1;
            boolean z = true;
            if (iOptInt != 1) {
                z = false;
            }
            atomicBoolean.set(z);
        }
    }

    public void parseRedirectRequestControlConfig(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("rect_request_control")) == null) {
            return;
        }
        parseJsonArray(jSONObjectOptJSONObject, "scy_headers", this.mRedirectRequestControlConfig.mSecureHeaders);
        parseJsonArray(jSONObjectOptJSONObject, "scy_rect_wl", this.mRedirectRequestControlConfig.mSecureRedirectWhiteList);
        int iOptInt = jSONObjectOptJSONObject.optInt("rm_inscy_out_wl", -1);
        boolean z5 = false;
        if (iOptInt >= 0) {
            AtomicBoolean atomicBoolean = this.mRedirectRequestControlConfig.mRmInsecureRedirectHeadersOutWhiteList;
            if (iOptInt == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            atomicBoolean.set(z4);
        }
        parseJsonArray(jSONObjectOptJSONObject, "scy_rect_bl", this.mRedirectRequestControlConfig.mSecureRedirectBlackList);
        int iOptInt2 = jSONObjectOptJSONObject.optInt("disable_report_inscy_rect", -1);
        if (iOptInt2 >= 0) {
            AtomicBoolean atomicBoolean2 = this.mRedirectRequestControlConfig.mDisableReportInsecureRedirect;
            if (iOptInt2 == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            atomicBoolean2.set(z3);
        }
        int iOptInt3 = jSONObjectOptJSONObject.optInt("only_control_webview", -1);
        if (iOptInt3 >= 0) {
            AtomicBoolean atomicBoolean3 = this.mRedirectRequestControlConfig.mOnlyControlWebview;
            if (iOptInt3 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            atomicBoolean3.set(z2);
        }
        int iOptInt4 = jSONObjectOptJSONObject.optInt("enable_report_full_url", -1);
        if (iOptInt4 >= 0) {
            AtomicBoolean atomicBoolean4 = this.mRedirectRequestControlConfig.mReportFullUrl;
            if (iOptInt4 == 1) {
                z = true;
            } else {
                z = false;
            }
            atomicBoolean4.set(z);
        }
        int iOptInt5 = jSONObjectOptJSONObject.optInt("v2_on", -1);
        if (iOptInt5 >= 0) {
            AtomicBoolean atomicBoolean5 = this.mRedirectRequestControlConfig.mV2On;
            if (iOptInt5 == 1) {
                z5 = true;
            }
            atomicBoolean5.set(z5);
        }
        parseJsonArray(jSONObjectOptJSONObject, "keep_headers_v2", this.mRedirectRequestControlConfig.mKeepHeadersV2);
        parseJsonArray(jSONObjectOptJSONObject, "rm_std_keep_headers_v2", this.mRedirectRequestControlConfig.mRmStdKeepHeadersV2);
        parseShareCookieHostList(jSONObject.optString("share_cookie_host_list"), this.mShareCookieHostList);
    }

    public static boolean inCookieHostList(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2) && str.endsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void parseShareCookieHostList(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!TextUtils.isEmpty(str2) && !inCookieHostList(str2, list)) {
                    list.add(str2.trim());
                }
            }
        }
    }

    public static void parseJsonArray(JSONObject jSONObject, String str, List<String> list) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        list.clear();
        list.addAll(arrayList);
    }

    public boolean shouldRetryForceHttpdnsOnError(IOException iOException, Request request, int i) {
        if (iOException == null || request == null || request.url() == null || !this.mRequestRetryForceHttpDns.get() || !this.mRequestRetryForceHttpDnsErrList.contains(Integer.valueOf(i))) {
            return false;
        }
        String strHost = request.url().host();
        if (TextUtils.isEmpty(strHost) || !this.mRequestRetryForceHttpDnsHostList.contains(strHost)) {
            return false;
        }
        return true;
    }
}
