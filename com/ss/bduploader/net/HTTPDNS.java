package com.ss.bduploader.net;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDUploadLog;
import com.ss.bduploader.net.BDVNetClient;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class HTTPDNS extends BaseDNS {
    public static String mGlobalGoogleDNSParseHost = "";
    public static String mGlobalOwnDNSParseHost = "";
    public static String mGoogleDNSServerPath = "/resolve?name=";
    public static String mTTDNSServerPath = "/q?host=";
    public int mHttpDNSType;
    public Object mSource;
    public long mSourceId;

    @Override // com.ss.bduploader.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    private String _getURL() {
        StringBuilder sb = new StringBuilder();
        int i = this.mHttpDNSType;
        if (i != 2 && i != 1) {
            if (i == 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(mGlobalGoogleDNSParseHost);
                sb2.append(mGoogleDNSServerPath);
                sb.append(StringBuilderCache.release(sb2));
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("https://");
            sb3.append(mGlobalOwnDNSParseHost);
            sb3.append(mTTDNSServerPath);
            sb.append(StringBuilderCache.release(sb3));
        }
        sb.append(this.mHostname);
        return sb.toString();
    }

    @Override // com.ss.bduploader.net.BaseDNS
    public void start() throws SecurityException {
        String str_getURL = _getURL();
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, null, null, 0, new BDVNetClient.CompletionListener() { // from class: com.ss.bduploader.net.HTTPDNS.1
                    @Override // com.ss.bduploader.net.BDVNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNS.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new BDVNetClient.CompletionListener() { // from class: com.ss.bduploader.net.HTTPDNS.2
            @Override // com.ss.bduploader.net.BDVNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNS.this._handleResponse(jSONObject, error);
            }
        });
    }

    private BDUploadDNSInfo parserResult(JSONObject jSONObject) {
        long jCurrentTimeMillis;
        String string;
        int i = this.mHttpDNSType;
        String strRelease = "";
        int iOptInt = 60;
        if (i != 2 && i != 1) {
            jCurrentTimeMillis = 0;
            string = null;
        } else {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                if (jSONObject.has("ttl")) {
                    iOptInt = jSONObject.optInt("ttl");
                }
                jCurrentTimeMillis = System.currentTimeMillis() + (iOptInt * 1000);
                string = null;
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    try {
                        string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.bdu.ne.htt3", "parserResult", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        string = null;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        if (TextUtils.isEmpty(strRelease)) {
                            strRelease = strRelease + string;
                        } else {
                            strRelease = strRelease + Constants.ACCEPT_TIME_SEPARATOR_SP + string;
                        }
                    }
                }
            } else {
                BDUploadLog.d("HTTPDNS", String.format("no ips in json, type:%d", Integer.valueOf(this.mHttpDNSType)));
                return null;
            }
        }
        if (this.mHttpDNSType == 3) {
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "Answer");
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i3);
                    if (jSONObject2.has("type") && JSONObjectProtectorUtils.getInt(jSONObject2, "type") == 1) {
                        if (jSONObject2.has("TTL")) {
                            iOptInt = jSONObject2.optInt("TTL");
                        }
                        if (jSONObject2.has("data")) {
                            string = jSONObject2.optString("data");
                        }
                        if (!TextUtils.isEmpty(string)) {
                            if (TextUtils.isEmpty(strRelease)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(string);
                                strRelease = StringBuilderCache.release(sb);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strRelease);
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb2.append(string);
                                strRelease = StringBuilderCache.release(sb2);
                            }
                        }
                    }
                }
                jCurrentTimeMillis = System.currentTimeMillis() + (iOptInt * 1000);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.bdu.ne.htt3", "parserResult", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return new BDUploadDNSInfo(this.mHttpDNSType, this.mHostname, strRelease, jCurrentTimeMillis, this.mId);
    }

    public static void setDNSServerHost(String str, String str2) {
        synchronized (HTTPDNS.class) {
            if (!TextUtils.isEmpty(str)) {
                mGlobalOwnDNSParseHost = str;
            }
            if (!TextUtils.isEmpty(str2)) {
                mGlobalGoogleDNSParseHost = str2;
            }
        }
    }

    public void _handleResponse(JSONObject jSONObject, Error error) {
        BDUploadLog.d("HTTPDNS", String.format("****http dns id:%s", this.mId));
        BDUploadDNSInfo bDUploadDNSInfo = new BDUploadDNSInfo(this.mHttpDNSType, this.mHostname, null, 0L, this.mId);
        if (error != null) {
            bDUploadDNSInfo.mErrorStr = error.errStr;
        } else if (jSONObject != null && jSONObject.length() != 0) {
            BDUploadDNSInfo bDUploadDNSInfo2 = parserResult(jSONObject);
            if (bDUploadDNSInfo2 != null) {
                IPCache.getInstance().put(this.mHostname, bDUploadDNSInfo2);
                notifySuccess(bDUploadDNSInfo2);
                return;
            }
        } else {
            BDUploadLog.d("HTTPDNS", String.format("http dns json is empty type:%d", Integer.valueOf(this.mHttpDNSType)));
        }
        notifyError(bDUploadDNSInfo);
    }

    public HTTPDNS(String str, BDVNetClient bDVNetClient, int i, Handler handler) {
        super(str, bDVNetClient, handler);
        this.mHttpDNSType = i;
    }
}
