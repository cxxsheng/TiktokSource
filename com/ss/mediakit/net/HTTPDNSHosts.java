package com.ss.mediakit.net;

import O.O;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLNetClient;
import com.ss.mediakit.net.HTTPDNSHosts;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class HTTPDNSHosts {
    public static String mTTDNSServer = "/q?host=";
    public boolean mCancelled;
    public Handler mHandler;
    public String[] mHostnames;
    public int mHttpDNSType;
    public String mId;
    public AVMDLNetClient mNetClient;

    public static /* synthetic */ String lambda$_handleResponse$3() {
        return String.format(Locale.US, "json null err", new Object[0]);
    }

    public static /* synthetic */ String lambda$_handleResponse$5() {
        return String.format(Locale.US, "****parse end", new Object[0]);
    }

    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$_handleResponse$1() {
        return String.format(Locale.US, "****http dns id:%s type:%d", this.mId, Integer.valueOf(this.mHttpDNSType));
    }

    private String _getURL() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(AVMDLDNSParser.mGlobalOwnDNSParseHost);
        sb2.append(mTTDNSServer);
        sb.append(StringBuilderCache.release(sb2));
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.mHostnames;
            if (i < strArr.length) {
                if (!TextUtils.isEmpty(strArr[i])) {
                    if (i2 == 0) {
                        sb.append(this.mHostnames[i]);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb3.append(this.mHostnames[i]);
                        sb.append(StringBuilderCache.release(sb3));
                    }
                    i2++;
                }
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    public void start() {
        String str_getURL = _getURL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batch http dns  url:");
        sb.append(str_getURL);
        AVMDLLog.d("BatchParseHTTPDNSHosts", StringBuilderCache.release(sb));
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, null, null, 0, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNSHosts.1
                    @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNSHosts.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNSHosts.2
            @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNSHosts.this._handleResponse(jSONObject, error);
            }
        });
    }

    public static /* synthetic */ String lambda$_handleResponse$2(Error error) {
        return String.format(Locale.US, "handle response receive err:%s", error.errStr);
    }

    public static /* synthetic */ String lambda$_handleResponse$4(Throwable th) {
        return String.format(Locale.US, "handle response exception:%s", th.toString());
    }

    private void parseResult(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "dns");
            for (int i = 0; i < jSONArray.length(); i++) {
                AVMDLDNSInfo aVMDLDNSInfo = parserResultForSingleHost(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                if (aVMDLDNSInfo != null) {
                    IPCache.getInstance().put(aVMDLDNSInfo.mHost, aVMDLDNSInfo);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.HTTPDNSHosts", "pares", "java/lang/Exception", ProfileManager.VERSION);
            AVMDLLog.d("BatchParseHTTPDNSHosts", "parse json exception" + e);
        }
    }

    private AVMDLDNSInfo parserResultForSingleHost(JSONObject jSONObject) {
        int iOptInt;
        final String strOptString;
        final long jCurrentTimeMillis;
        String string;
        int i = this.mHttpDNSType;
        final String strC = "";
        if (i != 2 && i != 1) {
            jCurrentTimeMillis = 0;
            strOptString = null;
        } else {
            if (jSONObject != null && jSONObject.length() != 0) {
                if (jSONObject.has("ttl")) {
                    iOptInt = jSONObject.optInt("ttl");
                } else {
                    iOptInt = 60;
                }
                if (jSONObject.has("host")) {
                    strOptString = jSONObject.optString("host");
                } else {
                    strOptString = null;
                }
                jCurrentTimeMillis = System.currentTimeMillis() + (iOptInt * 1000);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        try {
                            string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.HTTPDNSHosts", "parserResultForSingleHost", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            string = null;
                        }
                        if (!TextUtils.isEmpty(string)) {
                            if (TextUtils.isEmpty(strC)) {
                                new StringBuilder();
                                strC = O.C(strC, string);
                            } else {
                                new StringBuilder();
                                strC = O.C(strC, Constants.ACCEPT_TIME_SEPARATOR_SP, string);
                            }
                        }
                    }
                }
            }
            return null;
        }
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strC)) {
            if (AVMDLLog.isLogLevelEnabled(1)) {
                AVMDLLog.d("BatchParseHTTPDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxW
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNSHosts.lambda$parserResultForSingleHost$0(strOptString, strC, jCurrentTimeMillis);
                    }
                });
            }
            return new AVMDLDNSInfo(this.mHttpDNSType, strOptString, strC, jCurrentTimeMillis, this.mId, -1);
        }
        AVMDLLog.d("BatchParseHTTPDNSHosts", "parse result is null");
        return null;
    }

    public void _handleResponse(JSONObject jSONObject, final Error error) {
        AVMDLLog.d("BatchParseHTTPDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxT
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$_handleResponse$1();
            }
        });
        if (error != null) {
            AVMDLLog.d("BatchParseHTTPDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxQ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return HTTPDNSHosts.lambda$_handleResponse$2(error);
                }
            });
            return;
        }
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                parseResult(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.mediakit.ne.HTTPDNSHosts", "han9", "java/lang/Throwable", ProfileManager.VERSION);
                AVMDLLog.d("BatchParseHTTPDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxR
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNSHosts.lambda$_handleResponse$4(th);
                    }
                });
            }
            AVMDLLog.d("BatchParseHTTPDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxV
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return HTTPDNSHosts.lambda$_handleResponse$5();
                }
            });
            return;
        }
        AVMDLLog.d("BatchParseHTTPDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxU
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return HTTPDNSHosts.lambda$_handleResponse$3();
            }
        });
    }

    public static /* synthetic */ String lambda$parserResultForSingleHost$0(String str, String str2, long j) {
        return String.format(Locale.US, "parse result host:%s ips:%s expiredT:%d", str, str2, Long.valueOf(j));
    }

    public HTTPDNSHosts(String[] strArr, AVMDLNetClient aVMDLNetClient, int i, Handler handler) throws Exception {
        this.mHttpDNSType = 2;
        if (i == 2) {
            if (strArr != null && strArr.length != 0) {
                this.mHttpDNSType = i;
                this.mHostnames = strArr;
                this.mNetClient = aVMDLNetClient;
                if (aVMDLNetClient == null) {
                    this.mNetClient = new AVMDLHTTPNetwork();
                }
                this.mHttpDNSType = i;
                this.mHandler = handler;
                return;
            }
            AVMDLLog.d("BatchParseHTTPDNSHosts", "host array is valid");
            throw new Exception("host array is valid");
        }
        AVMDLLog.d("BatchParseHTTPDNSHosts", "create fail type is not own");
        throw new Exception("type is not own");
    }
}
