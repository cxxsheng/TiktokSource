package com.ss.videoarch.strategy.strategy.networkStrategy;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.network.ThreadPoolApi;
import com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnDataHandle;
import com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnTask;
import com.ss.videoarch.strategy.strategy.nodeOptimizer.DnsOptimizer;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LSPreconnManager {
    public boolean mAccessPermission;
    public Context mContext;
    public boolean mDidPreconnSucced;
    public OnPreconnMessageListener mListener;
    public PreconnResultCallBack mPreconnResultCallBack;
    public String mScfgPath;
    public LSPreconnDataHandle dataHandle = new LSPreconnDataHandle();
    public final ThreadPoolApi mThreadPoolApi = new ThreadPoolApi();
    public LSPreconnTask.LSPreconnTaskHandler preconnTaskHandler = new LSPreconnTask.LSPreconnTaskHandler() { // from class: com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnManager.1
        @Override // com.ss.videoarch.strategy.strategy.networkStrategy.LSPreconnTask.LSPreconnTaskHandler
        public void callback(String str, String str2, int i) {
            synchronized (LSPreconnManager.class) {
                LSPreconnManager lSPreconnManager = LSPreconnManager.this;
                if (!lSPreconnManager.mDidPreconnSucced && i == 0) {
                    lSPreconnManager.mDidPreconnSucced = true;
                }
                if (lSPreconnManager.mPreconnResultCallBack != null) {
                    LSPreconnManager.this.mPreconnResultCallBack.onConnected(new PreconnResultCallBack.PreconnResult(str, str2, i));
                }
            }
        }
    };

    public static class LSPreconnManagerInstance {
        public static final LSPreconnManager mInstance = new LSPreconnManager();
    }

    public interface OnPreconnMessageListener {
        String onPreconnMessageListener(String str);
    }

    public enum PROTOCOL {
        QUIC,
        H2Q
    }

    public static LSPreconnManager inst() {
        return LSPreconnManagerInstance.mInstance;
    }

    private boolean __aquireReflectionAccessPermission() {
        Boolean bool = Boolean.TRUE;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.ContextUtils");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("initApplicationContext", Context.class);
                method.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{this.mContext.getApplicationContext()});
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.live.ttquic.JNIUtils");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null) {
                Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("setClassLoader", ClassLoader.class);
                method2.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{this.mContext.getClassLoader()});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.vid8.str.str.networkStrategy.LSPreconnManager", "__aquireReflectionAccessPermission", "java/lang/Throwable", ProfileManager.VERSION);
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.mAccessPermission = zBooleanValue;
        return zBooleanValue;
    }

    public void setListener(OnPreconnMessageListener onPreconnMessageListener) {
        this.mListener = onPreconnMessageListener;
    }

    public void setPreconnResultCallBack(PreconnResultCallBack preconnResultCallBack) {
        this.mPreconnResultCallBack = preconnResultCallBack;
    }

    private void startIPRace(String str) {
        DnsOptimizer.inst().startIPRace(str);
    }

    public String getPreconnIp(String str) {
        return this.dataHandle.getPreconnIp(str);
    }

    public void setLSConnectToggles(LSPreconnDataHandle.PreconnToggles preconnToggles) {
        this.dataHandle.setLSConnectToggles(preconnToggles);
    }

    public class ConnectionInfo {
        public String domain = "";
        public String ip = "";
        public PROTOCOL protocol;

        public ConnectionInfo() {
        }
    }

    public class PreconnInfo {
        public String ip = "0.0.0.0";
        public long mLastUpdateTs = -1;

        public PreconnInfo() {
        }

        public void updateResult(String str, int i) {
            this.ip = str;
            this.mLastUpdateTs = System.currentTimeMillis();
        }
    }

    public void setAppInfoBundle(Context context) {
        this.mContext = context;
        __aquireReflectionAccessPermission();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mContext).getAbsolutePath());
        sb.append("/pullstream.scfg");
        this.mScfgPath = StringBuilderCache.release(sb);
    }

    public void preconnect(String str) {
        OnPreconnMessageListener onPreconnMessageListener;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ConnectionInfo connectionInfo__getConnectionInfoFromStreamInfo = __getConnectionInfoFromStreamInfo(new JSONObject(new JSONObject(str).optString("stream_info")));
            if (TextUtils.isEmpty(connectionInfo__getConnectionInfoFromStreamInfo.domain) || (onPreconnMessageListener = this.mListener) == null) {
                return;
            }
            String strOnPreconnMessageListener = onPreconnMessageListener.onPreconnMessageListener(connectionInfo__getConnectionInfoFromStreamInfo.domain);
            connectionInfo__getConnectionInfoFromStreamInfo.ip = strOnPreconnMessageListener;
            String str2 = connectionInfo__getConnectionInfoFromStreamInfo.domain;
            if (connectionInfo__getConnectionInfoFromStreamInfo.protocol == PROTOCOL.QUIC) {
                z = true;
            } else {
                z = false;
            }
            __dopreconnect(str2, strOnPreconnMessageListener, z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.LSPreconnManager", "pre17", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    private ConnectionInfo __getConnectionInfoFromStreamInfo(JSONObject jSONObject) {
        ConnectionInfo connectionInfo = new ConnectionInfo();
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "origin"), "main");
            JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("sdk_params"));
            String strOptString = jSONObject3.optString("SuggestFormat");
            String strOptString2 = jSONObject3.optString("SuggestProtocol");
            if (TextUtils.isEmpty(strOptString2) && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mUseH2QByDefault == 1) {
                strOptString2 = "h2q";
            }
            if (strOptString2.equals("quic")) {
                connectionInfo.protocol = PROTOCOL.QUIC;
            } else if (strOptString2.equals("h2q")) {
                connectionInfo.protocol = PROTOCOL.H2Q;
            } else {
                return connectionInfo;
            }
            String host = new URL(jSONObject2.optString(strOptString)).getHost();
            connectionInfo.domain = host;
            startIPRace(host);
            return connectionInfo;
        } catch (MalformedURLException | JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.LSPreconnManager", "__getConnectionInfoFromStreamInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return connectionInfo;
        }
    }

    public void preconnect(String str, String str2) {
        __dopreconnect(str, str2, true);
    }

    public interface PreconnResultCallBack {
        void onConnected(PreconnResult preconnResult);

        public static class PreconnResult {
            public String host;
            public String ip;
            public int ret;

            public PreconnResult(String str, String str2, int i) {
                this.ret = i;
                this.ip = str2;
                this.host = str;
            }
        }
    }

    private int __dopreconnect(String str, String str2, boolean z) {
        if (!this.mAccessPermission && __aquireReflectionAccessPermission()) {
            return 0;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            this.mThreadPoolApi.execute(new LSPreconnTask(this.preconnTaskHandler, str, str2, 80, this.mScfgPath, z));
            return 0;
        }
        return -1;
    }

    public void setliveStartingTogglesFromStreamInfo(String str, int i, String str2) {
        boolean z;
        String strOptString;
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        int iOptInt2;
        String strOptString3;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LSPreconnDataHandle.LiveStartOptToggles liveStartOptToggles = new LSPreconnDataHandle.LiveStartOptToggles();
        liveStartOptToggles.suggestSendingRate = i;
        liveStartOptToggles.networkType = str2;
        try {
            JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(new JSONObject(new JSONObject(str).optString("stream_info")), "data"), "origin"), "main").optString("sdk_params"));
            if (jSONObject.has("EnableLiveStartingOpt")) {
                z = true;
                if (jSONObject.optInt("EnableLiveStartingOpt") != 1) {
                    z = false;
                }
            } else {
                z = liveStartOptToggles.enableLiveStartingOpt;
            }
            liveStartOptToggles.enableLiveStartingOpt = z;
            if (jSONObject.has("EnableNetworkClass")) {
                strOptString = jSONObject.optString("EnableNetworkClass");
            } else {
                strOptString = liveStartOptToggles.enableNetworkClass;
            }
            liveStartOptToggles.enableNetworkClass = strOptString;
            if (jSONObject.has("EnableSuggestSendingRate")) {
                iOptInt = jSONObject.optInt("EnableSuggestSendingRate");
            } else {
                iOptInt = liveStartOptToggles.enableSuggestSendingRate;
            }
            liveStartOptToggles.enableSuggestSendingRate = iOptInt;
            if (jSONObject.has("httpx") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("httpx")) != null) {
                if (jSONObjectOptJSONObject.has("HttpConfigJson")) {
                    strOptString2 = jSONObjectOptJSONObject.optString("HttpConfigJson");
                } else {
                    strOptString2 = liveStartOptToggles.httpConfigJson;
                }
                liveStartOptToggles.httpConfigJson = strOptString2;
                if (jSONObjectOptJSONObject.has("UseLSQUIC")) {
                    iOptInt2 = jSONObjectOptJSONObject.optInt("UseLSQUIC");
                } else {
                    iOptInt2 = liveStartOptToggles.UseLSQUIC;
                }
                liveStartOptToggles.UseLSQUIC = iOptInt2;
                if (jSONObjectOptJSONObject.has("LSEngineParamJson")) {
                    strOptString3 = jSONObjectOptJSONObject.optString("LSEngineParamJson");
                } else {
                    strOptString3 = liveStartOptToggles.LSEngineParamJson;
                }
                liveStartOptToggles.LSEngineParamJson = strOptString3;
            }
            this.dataHandle.setLiveStartOptToggles(liveStartOptToggles);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.LSPreconnManager", "setliveStartingTogglesFromStreamInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
