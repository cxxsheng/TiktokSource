package com.bytedance.ttnet.cronet;

import X.AbstractC443550HKs;
import X.C1A5P;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTMultiNetwork;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.clientkey.ClientKeyManager;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.tnc.TNCManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public abstract class AbsCronetDependAdapter implements ICronetDepend, ICronetAppProvider {
    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void doLoadLibrary(String str) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAbClient() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAbFeature() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAbFlag() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public List<String> getAbSdkVersion() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAbVersion() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAppId() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAppInitialRegionInfo() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAppName() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public long getAppStartTime() {
        return -1L;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getBypassBOEJSON() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getCarrierRegion() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getChannel() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getCityName() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public Map<String[], Pair<byte[], byte[]>> getClientOpaqueData() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getDeviceId() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getDevicePlatform() {
        return "android";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getGetDomainDefaultJSON() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getHttpDnsRequestFlags() {
        return "0";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getIId() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getIsDropFirstTnc() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getLanguage() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final boolean getLazyInitCronetIPC() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getManifestVersionCode() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public ArrayList<byte[]> getOpaqueData() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getOpenUdid() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean getOptInit() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean getOptNqeDefault() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean getOptNqePersist() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public Map<String, Pair<Integer, Integer>> getQuicHint() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getRegion() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getSdkAppId() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getSdkVersion() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public String getSsCookieKey() {
        return "X-SS-Cookie";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getSsmix() {
        return "a";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getStoreIdc() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getStoreIdcRuleJSON() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getSysRegion() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getTNCRequestFlags() {
        return "0";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public Map<String, String> getTNCRequestHeader() {
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getUUID() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getUpdateVersionCode() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getUserId() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getVersionCode() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getVersionName() {
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean isBOEProxyEnabled() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean isEnableBrotli() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean isEnableHttp2() {
        return true;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean isEnableQuic() {
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public void loggerD(String str, String str2) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public boolean needCustomLoadLibrary() {
        return false;
    }

    public void onCronetMappingRequestStatus(String str, int i) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onEffectiveConnectionTypeChanged(int i) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onMultiNetworkStateChanged(int i, int i2) {
    }

    public void onNQEEffectiveConnectionTypeChanged(int i) {
    }

    public void onNQEPacketLossComputed(int i, double d, double d2, double d3, double d4) {
    }

    public void onNQERTTOrThroughputComputed(int i, int i2, int i3) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onNetworkQualityLevelChanged(int i) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onNetworkQualityRttAndThroughputNotified(int i, int i2, int i3) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onPacketLossComputed(int i, double d, double d2, double d3, double d4) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3) {
    }

    public void onTTNetDetectResult(String str) {
    }

    public void onTTNetworkStateChanged(int i) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void sendAppMonitorEvent(String str, String str2) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public void setAdapter(ICronetDepend iCronetDepend) {
    }

    public final void tryStartTTNetDetect(List<String> list, int i, int i2) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getDeviceBrand() {
        return Build.BRAND;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getDeviceModel() {
        return Build.MODEL;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getDeviceType() {
        return Build.MODEL;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getAbi() {
        return Build.SUPPORTED_ABIS[0];
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getNetworkOperator() {
        TTNetInit.getSystemApiSandbox();
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getOSApi() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final int getProcessFlag() {
        return ProcessUtils.LIZ.get();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getSimOperator() {
        TTNetInit.getSystemApiSandbox();
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public int getWifiFrequency() {
        TTNetInit.getSystemApiSandbox();
        return 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public int getWifiRssi() {
        TTNetInit.getSystemApiSandbox();
        return 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public boolean loggerDebug() {
        return Logger.debug();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getCronetSoPath() {
        return AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).f8123t;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getNetAccessType() {
        return NetworkUtils.getNetworkAccessType(TTNetInit.getTTNetDepend().getContext());
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getRticket() {
        return String.valueOf(System.currentTimeMillis());
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onColdStartFinish() {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A4S
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                TTNetInit.notifyColdStartFinish();
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onCronetBootSucceed() {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A4a
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).LJIIL();
                HttpClient.setCronetBootSucceed(true);
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getDPI() {
        int dpi = UIUtils.getDpi(TTNetInit.getTTNetDepend().getContext());
        if (dpi > 0) {
            return String.valueOf(dpi);
        }
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getResolution() {
        String screenResolution = UIUtils.getScreenResolution(TTNetInit.getTTNetDepend().getContext());
        if (!StringUtils.isEmpty(screenResolution)) {
            return screenResolution;
        }
        return "";
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public Map<String, String> getTNCRequestQuery() {
        Object tTNetDepend = TTNetInit.getTTNetDepend();
        if (tTNetDepend != null && (tTNetDepend instanceof AbstractC443550HKs)) {
            return ((AbstractC443550HKs) tTNetDepend).LIZ();
        }
        return null;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public String getOSVersion() {
        try {
            String str = Build.VERSION.RELEASE;
            if (str != null && str.length() > 10) {
                return str.substring(0, 10);
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.cro.AbsCronetDependAdapter", "gosve", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public Map<String, String> getGetDomainDependHostMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] configServers = TTNetInit.getTTNetDepend().getConfigServers();
        if (configServers != null) {
            if (configServers.length > 0) {
                linkedHashMap.put("first", configServers[0]);
            }
            if (configServers.length > 1) {
                linkedHashMap.put("second", configServers[1]);
            }
            if (configServers.length > 2) {
                linkedHashMap.put("third", configServers[2]);
            }
        }
        Map<String, String> tTNetServiceDomainMap = TTNetInit.getTTNetDepend().getTTNetServiceDomainMap();
        if (TextUtils.isEmpty(tTNetServiceDomainMap.get("httpdns")) || (TextUtils.isEmpty(tTNetServiceDomainMap.get("boe")) && TextUtils.isEmpty(tTNetServiceDomainMap.get("boe_https")))) {
            throw new IllegalArgumentException("You must set HttpDns, NetLog and BOE service domain, please refer to TTNet access documents.");
        }
        linkedHashMap.putAll(tTNetServiceDomainMap);
        return linkedHashMap;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final C1A5P getAppInfoSubset() {
        C1A5P c1a5p = new C1A5P();
        List<String> abSdkVersion = getAbSdkVersion();
        String strRelease = "";
        if (abSdkVersion != null) {
            int i = 0;
            for (String str : abSdkVersion) {
                i++;
                if (i > 5) {
                    break;
                }
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
        }
        c1a5p.LIZ = strRelease;
        String[] configServers = TTNetInit.getTTNetDepend().getConfigServers();
        if (configServers != null) {
            if (configServers.length > 0) {
                c1a5p.LIZIZ = configServers[0];
            }
            if (configServers.length > 1) {
                c1a5p.LIZJ = configServers[1];
            }
            if (configServers.length > 2) {
                c1a5p.LIZLLL = configServers[2];
            }
        }
        Map<String, String> tTNetServiceDomainMap = TTNetInit.getTTNetDepend().getTTNetServiceDomainMap();
        String str2 = tTNetServiceDomainMap.get("httpdns");
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            c1a5p.LJ = str2;
        }
        String str3 = tTNetServiceDomainMap.get("boe");
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            c1a5p.LJFF = str3;
        }
        String str4 = tTNetServiceDomainMap.get("boe_https");
        if (str4 != null && !TextUtils.isEmpty(str4)) {
            c1a5p.LJI = str4;
        }
        c1a5p.LJII = getAppInitialRegionInfo();
        return c1a5p;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onClientIPChanged(final String str) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5X
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                TTNetInit.onClientIPChanged(str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onEffectiveConnectionTypeChangedOnIOThread(final int i) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5Q
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.b.onEffectiveConnectionTypeChanged(i);
                this.b.onNQEEffectiveConnectionTypeChanged(i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onNetworkQualityLevelChangedOnIOThread(final int i) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5V
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.b.onNetworkQualityLevelChanged(i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onTTNetDetectInfoChanged(final String str) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5L
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                try {
                    this.b.onTTNetDetectResult(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onServerConfigABTestChanged(final String str) {
        try {
            new ThreadPlus() { // from class: X.1A4Y
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() {
                    try {
                        AppConfig appConfig = AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext());
                        String str2 = str;
                        appConfig.getClass();
                        appConfig.y = BaseHttpRequestInfo.getABTestInfo(str2);
                        TNCManager.getInstance().LJIILIIL.LIZLLL = str2;
                        C1894690zIO.LJI().LJIIJJI = str2;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("NetWork-Event");
                }
            }.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter", "onServerConfigABTestChanged", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onServerConfigEtagChanged(final String str) {
        try {
            new ThreadPlus() { // from class: X.1A4Z
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() {
                    try {
                        AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).x = str;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("NetWork-Event");
                }
            }.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter", "onServerConfigEtagChanged", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onServerConfigUpdated(final String str) {
        try {
            Logger.debug();
            new ThreadPlus() { // from class: X.1A4f
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() {
                    try {
                        if (C1281140jKn.LIZ) {
                            C1281150jKo c1281150jKo = new C1281150jKo(str, new JSONObject(str));
                            C2177601A4d.LIZ(c1281150jKo);
                            if (C2177601A4d.LIZ.get()) {
                                AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).LJIIIZ(c1281150jKo, str);
                                ClientKeyManager.LJI().LIZ(c1281150jKo);
                                return;
                            }
                        }
                        AppConfig appConfig = AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext());
                        String str2 = str;
                        appConfig.LJIIIZ(str2, str2);
                        ClientKeyManager.LJI().LIZ(str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("NetWork-Event");
                }
            }.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter", "oser1conupd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onUserSpecifiedNetworkEnabled(boolean z) {
        Logger.debug();
        try {
            Reflect.on((Class<?>) TTMultiNetwork.class).call("notifyUserSpecifiedNetworkEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter", "onUserSpecifiedNetworkEnabled", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onDropReasonChanged(final boolean z, final List<Integer> list) {
        Logger.debug();
        new ThreadPlus() { // from class: X.0HBL
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                if (C0HBK.LIZJ == null) {
                    synchronized (C0HBK.class) {
                        if (C0HBK.LIZJ == null) {
                            C0HBK.LIZJ = new C0HBK();
                        }
                    }
                }
                C0HBK.LIZJ.LIZ(z, list);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    public final void onMappingRequestStatus(final String str, final int i) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5Z
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.c.onCronetMappingRequestStatus(str, i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onPublicIPsChanged(final List<String> list, final List<String> list2) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5Y
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                TTNetInit.onPublicIPsChanged(list, list2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onTNCUpdateFailed(final ArrayList<String> arrayList, final String str) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A4N
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                Context context;
                HashMap map;
                String strLIZ;
                String str2;
                String str3;
                String str4;
                String str5;
                if (C1A4O.LIZ == null) {
                    synchronized (C1A4O.class) {
                        if (C1A4O.LIZ == null) {
                            C1A4O.LIZ = new C1A4O();
                        }
                    }
                }
                C1A4O c1a4o = C1A4O.LIZ;
                ArrayList arrayList2 = arrayList;
                String str6 = str;
                c1a4o.getClass();
                if (arrayList2 != null && !arrayList2.isEmpty() && (context = TTNetInit.getTTNetDepend().getContext()) != null) {
                    Logger.debug();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String str7 = (String) it.next();
                        try {
                            C1A4H c1a4h = new C1A4H();
                            c1a4h.LIZIZ = true;
                            c1a4h.LIZJ = false;
                            UrlBuilder urlBuilder = new UrlBuilder(str7);
                            urlBuilder.addParam("tnc_src", "7");
                            String string = urlBuilder.toString();
                            map = new HashMap();
                            HashMap map2 = new HashMap();
                            if (!TextUtils.isEmpty(str6)) {
                                try {
                                    map2.put("x-tt-tnc-summary", str6);
                                } catch (Throwable th) {
                                    th = th;
                                    CatcherTrace.reportThrowable(th, "c.b.ttn.con1.CronetRetryEventHandler", "updateConfigOnCronetFailed", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                            }
                            TNCManager.getInstance().getClass();
                            strLIZ = C1A4G.LIZ(string, map2, map, c1a4h);
                            Logger.debug();
                            TNCManager.getInstance().getClass();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (!StringUtils.isEmpty(strLIZ) && "success".equals(JSONObjectProtectorUtils.getString(new JSONObject(strLIZ), "message"))) {
                            try {
                                String str8 = "";
                                if (map.get("x-ss-etag") == null || TextUtils.isEmpty((CharSequence) ((List) map.get("x-ss-etag")).get(0))) {
                                    str2 = "";
                                } else {
                                    str2 = (String) ((List) map.get("x-ss-etag")).get(0);
                                }
                                if (map.get("x-ss-canary") == null || TextUtils.isEmpty((CharSequence) ((List) map.get("x-ss-canary")).get(0))) {
                                    str3 = "";
                                } else {
                                    str3 = (String) ((List) map.get("x-ss-canary")).get(0);
                                }
                                if (map.get("x-tt-tnc-config") == null || TextUtils.isEmpty((CharSequence) ((List) map.get("x-tt-tnc-config")).get(0))) {
                                    str4 = "";
                                } else {
                                    str4 = (String) ((List) map.get("x-tt-tnc-config")).get(0);
                                }
                                if (map.get("x-tt-tnc-abtest") == null || TextUtils.isEmpty((CharSequence) ((List) map.get("x-tt-tnc-abtest")).get(0))) {
                                    str5 = "";
                                } else {
                                    str5 = (String) ((List) map.get("x-tt-tnc-abtest")).get(0);
                                }
                                if (map.get("x-tt-tnc-control") != null && !TextUtils.isEmpty((CharSequence) ((List) map.get("x-tt-tnc-control")).get(0))) {
                                    str8 = (String) ((List) map.get("x-tt-tnc-control")).get(0);
                                }
                                Logger.debug();
                                C1A5E.LIZIZ(context).getClass();
                                C1A5E.LIZ();
                                C1A5E.LIZJ.notifyTNCConfigUpdated(str2, str3, str4, str5, str8, strLIZ);
                                return;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ttn.con1.CronetRetryEventHandler", "updateConfigOnCronetFailed", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                return;
                            }
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onWiFiToCellStateChangedOnIOThread(final int i, final int i2) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5U
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.c.onMultiNetworkStateChanged(i, i2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public Map<String, String> onCallToAddSecurityFactor(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(entry.getValue());
            map2.put(entry.getKey(), arrayList);
        }
        return NetworkParams.tryAddSecurityFactor(str, map2);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onMultiNetStateChanged(int i, int i2) {
        Logger.debug();
        try {
            Reflect reflectOn = Reflect.on((Class<?>) TTMultiNetwork.class);
            Class<?> cls = Integer.TYPE;
            reflectOn.call("notifyMultiNetState", new Class[]{cls, cls}, Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter", "onMultiNetStateChanged", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public void onNetworkQualityRttAndThroughputNotifiedOnIOThread(final int i, final int i2, final int i3) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5W
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.d.onNetworkQualityRttAndThroughputNotified(i, i2, i3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onRTTOrThroughputEstimatesComputedOnIOThread(final int i, final int i2, final int i3) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5R
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.d.onRTTOrThroughputEstimatesComputed(i, i2, i3);
                this.d.onNQERTTOrThroughputComputed(i, i2, i3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onTncRequestSucceeded(final boolean z, final boolean z2, final int i) {
        try {
            Logger.debug();
            new ThreadPlus() { // from class: X.1A4i
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() {
                    try {
                        C1A5G.LIZIZ(TTNetInit.getTTNetDepend().getContext()).LIZJ(z, z2, i);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter$20", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.cro.AbsCronetDependAdapter", "onTncRequestSucceeded", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onPacketLossComputedOnIOThread(final int i, final double d, final double d2, final double d3, final double d4) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5O
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                this.f.onPacketLossComputed(i, d, d2, d3, d4);
                this.f.onNQEPacketLossComputed(i, d, d2, d3, d4);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onStoreIdcChanged(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        Logger.debug();
        new ThreadPlus() { // from class: X.1A5H
            public CallbackRunnable _d_p;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                if (C20343214c7.LIZ == null) {
                    synchronized (C20343214c7.class) {
                        if (C20343214c7.LIZ == null) {
                            C20343214c7.LIZ = new C20343214c7();
                        }
                    }
                }
                C20343214c7.LIZ.LIZ(str, str2, str3, str4, str5, str6);
                StoreRegionManager storeRegionManagerInst = StoreRegionManager.inst();
                String str7 = str2;
                String str8 = str3;
                String str9 = str4;
                String str10 = str5;
                if (storeRegionManagerInst.LJIIJ != null && storeRegionManagerInst.LJIIJJI && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                    if (storeRegionManagerInst.LIZ.equalsIgnoreCase(str7) && storeRegionManagerInst.LIZIZ.equalsIgnoreCase(str8) && storeRegionManagerInst.LIZLLL.equalsIgnoreCase(str10)) {
                        return;
                    }
                    storeRegionManagerInst.LIZLLL = str10;
                    storeRegionManagerInst.LIZ = str7;
                    storeRegionManagerInst.LIZIZ = str8;
                    storeRegionManagerInst.LIZJ = str9;
                    Logger.debug();
                    SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(storeRegionManagerInst.LJIIJ, "ttnet_store_region", 0).edit();
                    editorEdit.putString("store_region", storeRegionManagerInst.LIZ);
                    editorEdit.putString("store_region_src", storeRegionManagerInst.LIZIZ);
                    editorEdit.putString("store_sec_uid", storeRegionManagerInst.LIZLLL);
                    editorEdit.apply();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
            }
        }.start();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onTTDnsResolveResult(final String str, final String str2, final int i, final int i2, final int i3, final List<String> list, final String str3) {
        Logger.debug();
        new ThreadPlus(str, str2, i, i2, i3, list, str3) { // from class: X.1A5K
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;
            public final /* synthetic */ List c;

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public final void run() {
                C1A5S c1a5s;
                synchronized (C1A5S.class) {
                    if (C1A5S.LIZIZ == null) {
                        C1A5S.LIZIZ = new C1A5S();
                    }
                    c1a5s = C1A5S.LIZIZ;
                }
                String str4 = this.a;
                int i4 = this.b;
                List list2 = this.c;
                C1A5M c1a5m = (C1A5M) ((ConcurrentHashMap) c1a5s.LIZ).get(str4);
                if (c1a5m != null) {
                    c1a5m.LIZLLL = new C437100GyH(i4, list2);
                    c1a5m.LIZJ.countDown();
                    ((ConcurrentHashMap) c1a5s.LIZ).remove(str4);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("NetWork-Event");
                this.b = i;
                this.c = list;
            }
        }.start();
    }
}
