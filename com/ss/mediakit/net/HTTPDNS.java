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
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLNetClient;
import com.ss.mediakit.net.HTTPDNS;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class HTTPDNS extends BaseDNS {
    public static String mGoogleDNSServer = "/resolve?name=";
    public static String mHttpDNSServer = "/resolve?domain=";
    public static String mTTDNSServer = "/q?host=";
    public int mHttpDNSType;
    public Object mSource;
    public long mSourceId;

    public static /* synthetic */ String lambda$_handleResponse$5() {
        return String.format(Locale.US, "json null err", new Object[0]);
    }

    public static /* synthetic */ String lambda$_handleResponse$7() {
        return String.format(Locale.US, "info null err", new Object[0]);
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$_handleResponse$3() {
        return String.format(Locale.US, "****http dns id:%s type:%d host:%s", this.mId, Integer.valueOf(this.mHttpDNSType), this.mHostname);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$_handleResponse$9() {
        return String.format(Locale.US, "****parse failed for host:%s", this.mHostname);
    }

    private String _getURLWithAuth() {
        StringBuilder sb = new StringBuilder();
        AVMDLMultiNetwork.isIPv4Reachable();
        AVMDLMultiNetwork.isIPv4Reachable();
        String sign = getSign("0");
        if (AVMDLDNSParser.mGlobalDisableAuthentication == 1) {
            return _getURL();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(AVMDLDNSParser.mGlobalOwnDNSParseHost);
        sb2.append(mHttpDNSServer);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(this.mHostname);
        sb.append("&source=vod&timestamp=");
        sb.append(AVMDLDNSParser.mGlobalHttpDNSTimeStamp);
        sb.append("&account_id=");
        sb.append(AVMDLDNSParser.mGlobalHttpDNSAccountId);
        sb.append("&type=0&sign=");
        sb.append(sign);
        if (this.mHttpDNSType == 5) {
            sb.append("&needweight=true");
        }
        if (AVMDLDNSParser.mGlobalHTTPDNSNeedRank == 1) {
            sb.append("&needrank=true");
        }
        return sb.toString();
    }

    private String _getURL() {
        StringBuilder sb = new StringBuilder();
        boolean zIsIPv4Reachable = AVMDLMultiNetwork.isIPv4Reachable();
        boolean zIsIPv4Reachable2 = AVMDLMultiNetwork.isIPv4Reachable();
        int i = this.mHttpDNSType;
        if (i != 2 && i != 1 && i != 5) {
            if (i == 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(AVMDLDNSParser.mGlobalGoogleDNSParseHost);
                sb2.append(mGoogleDNSServer);
                sb.append(StringBuilderCache.release(sb2));
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("https://");
            sb3.append(AVMDLDNSParser.mGlobalOwnDNSParseHost);
            sb3.append(mTTDNSServer);
            sb.append(StringBuilderCache.release(sb3));
        }
        sb.append(this.mHostname);
        int i2 = this.mHttpDNSType;
        if (i2 == 2 || i2 == 1 || i2 == 5) {
            sb.append("&source=vod");
            AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
            if (config != null) {
                if (config.mAppID >= 0) {
                    sb.append("&aid=");
                    sb.append(config.mAppID);
                }
                if (config.mEnableNetworkChangeNotify == 1) {
                    if (zIsIPv4Reachable) {
                        if (zIsIPv4Reachable2) {
                            sb.append("&f=0");
                        } else {
                            sb.append("&f=1");
                        }
                    } else if (zIsIPv4Reachable2) {
                        sb.append("&f=2");
                    }
                }
            }
        }
        if (this.mHttpDNSType == 5) {
            sb.append("&needweight=true");
        }
        if (AVMDLDNSParser.mGlobalHTTPDNSNeedRank == 1) {
            sb.append("&needrank=true");
        }
        String str = AVMDLDNSParser.mGlobalHttpDNSAccountId;
        if (str != null && !str.isEmpty()) {
            sb.append("&account_id=");
            sb.append(AVMDLDNSParser.mGlobalHttpDNSAccountId);
        }
        return sb.toString();
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void start() throws SecurityException {
        String str_getURL;
        HashMap map;
        int i;
        if (AVMDLDNSParser.mGlobalEnableAuthentication == 1 && ((i = this.mHttpDNSType) == 2 || i == 5)) {
            str_getURL = _getURLWithAuth();
        } else {
            str_getURL = _getURL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http dns url:");
        sb.append(str_getURL);
        AVMDLLog.d("HTTPDNS", StringBuilderCache.release(sb));
        Method[] declaredMethods = this.mNetClient.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Method method = declaredMethods[i2];
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                z = true;
                break;
            }
            i2++;
        }
        if (AVMDLDNSParser.mGlobalHTTPDNSNewCache == 1) {
            map = new HashMap();
            map.put("Use-L1-Cache", "true");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add header :headers.size():");
            sb2.append(map.size());
            AVMDLLog.d("HTTPDNS", StringBuilderCache.release(sb2));
        } else {
            map = null;
        }
        AVMDLNetClient.CompletionListener completionListener = new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNS.1
            @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNS.this._handleResponse(jSONObject, error);
            }
        };
        if (z) {
            this.mNetClient.startTask(str_getURL, map, null, 0, completionListener);
        } else {
            this.mNetClient.startTask(str_getURL, map, completionListener);
        }
    }

    public static /* synthetic */ String lambda$_handleResponse$4(String str) {
        return String.format(Locale.US, "handle response receive err:%s", str);
    }

    public static /* synthetic */ String lambda$_handleResponse$6(Throwable th) {
        return String.format(Locale.US, "handle response exception:%s", th.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$_handleResponse$8(String str) {
        return String.format(Locale.US, "****parse suc for host:%s iplist:%s", this.mHostname, str);
    }

    public static /* synthetic */ String lambda$parserResult$0(int i) {
        return String.format(Locale.US, "receive expiredtime:%d force expiredtime:%d ", Integer.valueOf(i), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
    }

    public static /* synthetic */ String lambda$parserResult$1(int i) {
        return String.format(Locale.US, "receive expiredtime:%d force expiredtime:%d ", Integer.valueOf(i), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$parserResult$2(String str) {
        return String.format(Locale.US, "parserResult host:%s cl:%s", this.mHostname, str);
    }

    private String getSign(String str) {
        int i = 0;
        String[] strArr = {AVMDLDNSParser.mGlobalHttpDNSSecretKey, AVMDLDNSParser.mGlobalHttpDNSTimeStamp, AVMDLDNSParser.mGlobalHttpDNSAccountId, this.mHostname, "", str};
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        do {
            sb.append(strArr[i]);
            if (i >= 5) {
                break;
            }
            sb.append("_");
            i++;
        } while (i < 6);
        return md5(sb.toString());
    }

    private String md5(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.htt3", "md", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }

    private AVMDLDNSInfo parserResult(JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        String string;
        String string2;
        String str;
        String string3;
        int i;
        Boolean bool = Boolean.FALSE;
        int i2 = this.mHttpDNSType;
        String strC = "";
        final int iOptInt = 60;
        if (i2 != 2 && i2 != 1 && i2 != 5) {
            jCurrentTimeMillis = 0;
            string = "";
            string2 = null;
            iOptInt = 60;
            str = "";
        } else {
            if (jSONObject != null && jSONObject.length() != 0) {
                if (jSONObject.has("ttl")) {
                    iOptInt = jSONObject.optInt("ttl");
                }
                AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxX
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNS.lambda$parserResult$0(iOptInt);
                    }
                });
                int i3 = AVMDLDNSParser.mGlobalForceExpiredTime;
                if (i3 > 0) {
                    iOptInt = i3;
                }
                jCurrentTimeMillis = System.currentTimeMillis() + (iOptInt * 1000);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("weight");
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0 && jSONArrayOptJSONArray.length() == jSONArrayOptJSONArray2.length()) {
                        bool = Boolean.TRUE;
                    }
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cl");
                    if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) {
                        string = "";
                    } else {
                        string = jSONArrayOptJSONArray3.toString();
                    }
                    String strC2 = "";
                    String strC3 = "";
                    string2 = null;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                        try {
                            string2 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i6);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.htt3", "parserResult", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            string2 = null;
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            if (TextUtils.isEmpty(strC2)) {
                                new StringBuilder();
                                strC2 = O.C(strC2, string2);
                            } else {
                                new StringBuilder();
                                strC2 = O.C(strC2, Constants.ACCEPT_TIME_SEPARATOR_SP, string2);
                            }
                            i4++;
                        }
                        if (bool.booleanValue()) {
                            try {
                                string3 = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i6);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.mediakit.ne.htt3", "parserResult", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                string3 = null;
                            }
                            if (!TextUtils.isEmpty(string3)) {
                                if (TextUtils.isEmpty(strC3)) {
                                    new StringBuilder();
                                    strC3 = O.C(strC3, string3);
                                } else {
                                    new StringBuilder();
                                    strC3 = O.C(strC3, Constants.ACCEPT_TIME_SEPARATOR_SP, string3);
                                }
                                i5++;
                            }
                        }
                    }
                    if (bool.booleanValue() && i4 != i5) {
                        bool = Boolean.FALSE;
                    } else {
                        strC = strC3;
                    }
                    if (!bool.booleanValue() && this.mHttpDNSType == 5) {
                        this.mHttpDNSType = 2;
                    }
                    str = strC;
                    strC = strC2;
                }
            }
            return null;
        }
        if (this.mHttpDNSType == 3) {
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "Answer");
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i7);
                    if (jSONObject2.has("type") && JSONObjectProtectorUtils.getInt(jSONObject2, "type") == 1) {
                        if (jSONObject2.has("TTL")) {
                            iOptInt = jSONObject2.optInt("TTL");
                        }
                        if (jSONObject2.has("data")) {
                            string2 = jSONObject2.optString("data");
                        }
                        if (!TextUtils.isEmpty(string2)) {
                            if (TextUtils.isEmpty(strC)) {
                                new StringBuilder();
                                strC = O.C(strC, string2);
                            } else {
                                new StringBuilder();
                                strC = O.C(strC, Constants.ACCEPT_TIME_SEPARATOR_SP, string2);
                            }
                        }
                    }
                }
                AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxY
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNS.lambda$parserResult$1(iOptInt);
                    }
                });
                i = AVMDLDNSParser.mGlobalForceExpiredTime;
                if (i <= 0) {
                    i = iOptInt;
                }
                jCurrentTimeMillis = System.currentTimeMillis() + (i * 1000);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.mediakit.ne.htt3", "parserResult", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return null;
            }
        } else {
            i = iOptInt;
        }
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(this.mHttpDNSType, this.mHostname, strC, jCurrentTimeMillis, this.mId, this.mTaskType);
        if (!TextUtils.isEmpty(str)) {
            aVMDLDNSInfo.setDnsExtInfo("weight", str);
        }
        aVMDLDNSInfo.setDnsExtInfo("ttl", i);
        if (string != null && !string.isEmpty()) {
            aVMDLDNSInfo.setDnsExtInfo("cl", string);
            final String str2 = string;
            AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxZ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$parserResult$2(str2);
                }
            });
        }
        return aVMDLDNSInfo;
    }

    public void _handleResponse(JSONObject jSONObject, Error error) {
        AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxa
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$_handleResponse$3();
            }
        });
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(this.mHttpDNSType, this.mHostname, (String) null, 0L, this.mId, this.mTaskType);
        if (error != null) {
            aVMDLDNSInfo.mErrorStr = error.errStr;
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final String str = error.errStr;
                AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxb
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNS.lambda$_handleResponse$4(str);
                    }
                });
            }
        } else if (jSONObject != null && jSONObject.length() != 0) {
            try {
                AVMDLDNSInfo aVMDLDNSInfo2 = parserResult(jSONObject);
                if (aVMDLDNSInfo2 != null) {
                    final String str2 = aVMDLDNSInfo2.mIpList;
                    AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxe
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return this.LIZ.lambda$_handleResponse$8(str2);
                        }
                    });
                    IPCache.getInstance().put(this.mHostname, aVMDLDNSInfo2);
                    notifySuccess(aVMDLDNSInfo2);
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.mediakit.ne.htt3", "han9", "java/lang/Throwable", ProfileManager.VERSION);
                AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1HxS
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return HTTPDNS.lambda$_handleResponse$6(th);
                    }
                });
            }
            AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxd
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return HTTPDNS.lambda$_handleResponse$7();
                }
            });
        } else {
            int i = this.mHttpDNSType;
            new Error(i, this.mHostname, this.mId, String.format(Locale.US, "HTTP dns empty, type:%d", Integer.valueOf(i)));
            AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxc
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return HTTPDNS.lambda$_handleResponse$5();
                }
            });
        }
        AVMDLLog.d("HTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxf
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$_handleResponse$9();
            }
        });
        notifyError(aVMDLDNSInfo);
    }

    public HTTPDNS(String str, AVMDLNetClient aVMDLNetClient, int i, Handler handler, int i2) {
        super(str, aVMDLNetClient, handler, i2);
        this.mHttpDNSType = i;
    }
}
