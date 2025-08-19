package org.chromium;

import X.C1288040jVv;
import X.C1288050jVw;
import X.C1288060jVx;
import X.C13B7;
import X.C1A5C;
import X.C1A5D;
import X.C1A5P;
import X.C2377871Hvy;
import X.C2377911Hw2;
import X.C909570ZfU;
import X.InterfaceC2377921Hw3;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.TTDispatchResult;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.ttnet.config.AppConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ttnet.org.chromium.base.Logger;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.ExperimentalCronetEngine;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.TTAppInfoProvider;
import com.ttnet.org.chromium.net.TTNetVersion;
import com.ttnet.org.chromium.net.TTSamplingSettingProvider;
import com.ttnet.org.chromium.net.TTThreadConfigInfoProvider;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.impl.CronetUrlRequest;
import com.ttnet.org.chromium.net.impl.CronetUrlRequestMapping;
import com.ttnet.org.chromium.net.urlconnection.CronetHttpURLConnection;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UnknownFormatConversionException;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class CronetClient implements ICronetClient {
    public static int sAppID = 0;
    public static ICronetClient.ICronetBootFailureCheckerProvider sCronetBootFailureCheckerProvider = null;
    public static volatile CronetEngine sCronetEngine = null;
    public static ICronetClient.ICronetThreadStackOptFailureCheckerProvider sCronetThreadStackOptFailureCheckerProvider = null;
    public static volatile int sNetworkThreadPriority = 20;
    public int mCrashDetectTimerInterval = 5000;
    public int mCrashLimitTimes;
    public int mTTNetCrashTimes;

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public String getCronetVersion() {
        return TTNetVersion.VERSION;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setHttpDnsForTesting(boolean z, boolean z2, boolean z3) {
    }

    public static CronetEngine getCronetEngine() {
        if (sCronetEngine != null) {
            return sCronetEngine;
        }
        throw new NullPointerException("Cronet engine is null.");
    }

    public static long getALogFuncAddr() {
        return ((Long) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTALog").newInstance()).call("getALogFuncAddr").get()).longValue();
    }

    public static JSONObject getSlaSamplingSetting() {
        try {
            return (JSONObject) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getSlaSamplingSetting").get();
        } catch (Exception unused) {
            return null;
        }
    }

    public static InterfaceC2377921Hw3 getThreadConfigCallbackImpl() {
        try {
            return (InterfaceC2377921Hw3) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getThreadConfigCallbackImpl").get();
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList<TTNetThreadConfig> getThreadConfigInfoList() {
        try {
            return (ArrayList) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getThreadConfigInfoList").get();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public int getEffectiveConnectionType() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            return ((ExperimentalCronetEngine) sCronetEngine).getEffectiveConnectionType();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public int getEffectiveHttpRttMs() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            return ((ExperimentalCronetEngine) sCronetEngine).getEffectiveHttpRtt();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public int getEffectiveRxThroughputKbps() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            return ((ExperimentalCronetEngine) sCronetEngine).getEffectiveRxThroughput();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public int getEffectiveTransportRttMs() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            return ((ExperimentalCronetEngine) sCronetEngine).getEffectiveTransportRtt();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public int getNetworkQualityLevel() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            return ((ExperimentalCronetEngine) sCronetEngine).getNetworkQualityLevel();
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setCookieInitCompleted() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            sCronetEngine.setCookieInitCompleted();
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void triggerSwitchingToCellular() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).triggerWiFiToCellularByThirdParty();
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    public static int getAppSecurityLevel() {
        try {
            return ((Integer) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getAppSecurityLevel").get()).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static boolean getListenAppStateIndependently() {
        try {
            return ((Boolean) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getListenAppStateIndependently").get()).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static long getMaxHttpDiskCacheSize() {
        try {
            return ((Long) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getMaxHttpDiskCacheSize").get()).longValue();
        } catch (Exception unused) {
            return 67108864L;
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void clearClientOpaqueData() {
        try {
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetClient", "clearClientOpaqueData start");
            }
            if (sCronetEngine instanceof ExperimentalCronetEngine) {
                ((ExperimentalCronetEngine) sCronetEngine).clearClientOpaqueData();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public C13B7 getNetworkQuality() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ExperimentalCronetEngine experimentalCronetEngine = (ExperimentalCronetEngine) sCronetEngine;
            C13B7 c13b7 = new C13B7();
            c13b7.LIZ = experimentalCronetEngine.getTransportRttMs();
            c13b7.LIZIZ = experimentalCronetEngine.getHttpRttMs();
            c13b7.LIZJ = experimentalCronetEngine.getDownstreamThroughputKbps();
            return c13b7;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    public static String getDomainConfigByRegion() {
        String strLIZ = CronetAppProviderManager.inst().LIZ("getCarrierRegion");
        String strLIZ2 = CronetAppProviderManager.inst().LIZ("getSysRegion");
        String strLIZ3 = CronetAppProviderManager.inst().LIZ("getRegion");
        if (TextUtils.isEmpty(strLIZ)) {
            if (!TextUtils.isEmpty(strLIZ2)) {
                strLIZ = strLIZ2;
            } else {
                strLIZ = strLIZ3;
            }
        }
        if (TextUtils.isEmpty(strLIZ)) {
            return null;
        }
        try {
            return (String) Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("getGetDomainConfigByRegion", new Class[]{String.class}, strLIZ).get();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public Map<String, C13B7> getGroupRttEstimates() {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ExperimentalCronetEngine experimentalCronetEngine = (ExperimentalCronetEngine) sCronetEngine;
            HashMap map = new HashMap();
            for (Map.Entry<String, int[]> entry : experimentalCronetEngine.getGroupRttEstimates().entrySet()) {
                if (entry.getValue().length == 2) {
                    C13B7 c13b7 = new C13B7();
                    c13b7.LIZ = entry.getValue()[0];
                    c13b7.LIZIZ = entry.getValue()[1];
                    c13b7.LIZJ = -1;
                    map.put(entry.getKey(), c13b7);
                } else {
                    throw new UnknownFormatConversionException("getGroupRttEstimates returns wrong format");
                }
            }
            return map;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    public static void setNetworkThreadPriority(int i) {
        sNetworkThreadPriority = i;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public boolean isCronetHttpURLConnection(HttpURLConnection httpURLConnection) {
        return httpURLConnection instanceof CronetHttpURLConnection;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setCronetBootFailureCheckerProvider(ICronetClient.ICronetBootFailureCheckerProvider iCronetBootFailureCheckerProvider) {
        sCronetBootFailureCheckerProvider = iCronetBootFailureCheckerProvider;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setCronetThreadStackOptFailureCheckerProvider(ICronetClient.ICronetThreadStackOptFailureCheckerProvider iCronetThreadStackOptFailureCheckerProvider) {
        sCronetThreadStackOptFailureCheckerProvider = iCronetThreadStackOptFailureCheckerProvider;
    }

    public TTThreadConfigInfoProvider.Callback convertToCronetThreadConfigCallback(final InterfaceC2377921Hw3 interfaceC2377921Hw3) {
        if (interfaceC2377921Hw3 == null) {
            return null;
        }
        return new TTThreadConfigInfoProvider.Callback() { // from class: org.chromium.CronetClient.2
            @Override // com.ttnet.org.chromium.net.TTThreadConfigInfoProvider.Callback
            public void bindBigCore(int i) {
                interfaceC2377921Hw3.bindBigCore();
            }

            @Override // com.ttnet.org.chromium.net.TTThreadConfigInfoProvider.Callback
            public void bindLittleCore(int i) {
                interfaceC2377921Hw3.LIZ();
            }

            @Override // com.ttnet.org.chromium.net.TTThreadConfigInfoProvider.Callback
            public void resetCoreBind(int i) {
                interfaceC2377921Hw3.resetCoreBind();
            }
        };
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public int getCronetInternalErrorCode(HttpURLConnection httpURLConnection) {
        try {
            if (!(httpURLConnection instanceof CronetHttpURLConnection)) {
                return 0;
            }
            return ((CronetHttpURLConnection) httpURLConnection).getCronetInternalErrorCode();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void setAppStartUpState(int i) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            sCronetEngine.setAppStartUpState(i);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void bindBigCore(TTNetThreadConfig.ThreadType threadType) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).bindBigCore(threadType.ordinal());
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void bindLittleCore(TTNetThreadConfig.ThreadType threadType) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).bindLittleCore(threadType.ordinal());
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void getMappingRequestState(final String str) {
        try {
            CronetUrlRequest cronetUrlRequestGetRequest = CronetUrlRequestMapping.GetRequest(str);
            if (cronetUrlRequestGetRequest != null) {
                cronetUrlRequestGetRequest.getStatus(new UrlRequest.StatusListener() { // from class: org.chromium.CronetClient.5
                    @Override // com.ttnet.org.chromium.net.UrlRequest.StatusListener
                    public void onStatus(int i) {
                        C2377871Hvy c2377871HvyLIZ = C2377871Hvy.LIZ();
                        String str2 = str;
                        if (c2377871HvyLIZ.LIZ) {
                            CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
                            cronetAppProviderManagerInst.getClass();
                            if (CronetDependManager.inst().loggerDebug()) {
                                CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onMappingRequestStatus key = ");
                                sb.append(str2);
                                sb.append(" status = ");
                                sb.append(i);
                                cronetDependManagerInst.loggerD("CronetAppProviderManager", StringBuilderCache.release(sb));
                            }
                            try {
                                Object obj = cronetAppProviderManagerInst.LIZ;
                                if (obj != null) {
                                    com.ttnet.org.chromium.base.Reflect.on(obj).call("onMappingRequestStatus", new Class[]{String.class, Integer.TYPE}, str2, Integer.valueOf(i));
                                }
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public boolean notifySwitchToMultiNetwork(boolean z) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).notifySwitchToMultiNetwork(z);
            return true;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void reportNetDiagnosisUserLog(String str) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).reportNetDiagnosisUserLog(str);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void resetCoreBind(TTNetThreadConfig.ThreadType threadType) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).resetCoreBind(threadType.ordinal());
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setAlogFuncAddr(long j) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            sCronetEngine.setAlogFuncAddr(j);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setHostResolverRules(String str) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            sCronetEngine.setHostResolverRules(str);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setProxy(String str) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).setProxy(str);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    private TTAppInfoProvider.AppInfo convertToCronetAppInfo(C1A5P c1a5p) {
        TTAppInfoProvider.AppInfo appInfo = new TTAppInfoProvider.AppInfo();
        appInfo.setAbSdkVersion(c1a5p.LIZ);
        appInfo.setHostFirst(c1a5p.LIZIZ);
        appInfo.setHostSecond(c1a5p.LIZJ);
        appInfo.setHostThird(c1a5p.LIZLLL);
        appInfo.setDomainHttpDns(c1a5p.LJ);
        appInfo.setDomainBoe(c1a5p.LJFF);
        appInfo.setDomainBoeHttps(c1a5p.LJI);
        appInfo.setInitRegion(c1a5p.LJII);
        return appInfo;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public C909570ZfU getPacketLossRateMetrics(int i) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            C909570ZfU c909570ZfU = new C909570ZfU();
            ExperimentalCronetEngine experimentalCronetEngine = (ExperimentalCronetEngine) sCronetEngine;
            c909570ZfU.LIZ = experimentalCronetEngine.getUpstreamPacketLossRate(i);
            experimentalCronetEngine.getUpstreamPacketLossRateVariance(i);
            c909570ZfU.LIZIZ = experimentalCronetEngine.getDownstreamPacketLossRate(i);
            experimentalCronetEngine.getDownstreamPacketLossRateVariance(i);
            return c909570ZfU;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void removeClientOpaqueData(String str) {
        try {
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetClient", "removeClientOpaqueData start");
            }
            if (sCronetEngine instanceof ExperimentalCronetEngine) {
                ((ExperimentalCronetEngine) sCronetEngine).removeClientOpaqueData(str);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void runInBackGround(boolean z) {
        try {
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetClient", "runInBackGround start");
            }
            if (sCronetEngine instanceof ExperimentalCronetEngine) {
                ((ExperimentalCronetEngine) sCronetEngine).runInBackGround(z);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setSlaSamplingSetting(JSONObject jSONObject) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            TTSamplingSettingProvider.TTSlaSamplingSetting tTSlaSamplingSettingConvertToCronetSlaSamplingSetting = convertToCronetSlaSamplingSetting(C1288040jVv.LIZ(sAppID, jSONObject));
            if (tTSlaSamplingSettingConvertToCronetSlaSamplingSetting == null) {
                return;
            }
            ((ExperimentalCronetEngine) sCronetEngine).addSamplingSetting(tTSlaSamplingSettingConvertToCronetSlaSamplingSetting);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void triggerGetDomain(boolean z) {
        try {
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetClient", "triggerGetDomain start");
            }
            if (sCronetEngine instanceof ExperimentalCronetEngine) {
                ((ExperimentalCronetEngine) sCronetEngine).triggerGetDomain(z);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static TTSamplingSettingProvider.TTSlaSamplingSetting convertToCronetSlaSamplingSetting(C1288050jVw c1288050jVw) {
        TTSamplingSettingProvider.TTSlaSamplingRule tTSlaSamplingRule;
        TTSamplingSettingProvider.TTEventLogSamplingRule tTEventLogSamplingRule;
        if (c1288050jVw == null) {
            return null;
        }
        try {
            C2377911Hw2 c2377911Hw2 = c1288050jVw.LIZJ;
            if (c2377911Hw2 != null) {
                tTSlaSamplingRule = new TTSamplingSettingProvider.TTSlaSamplingRule();
                tTSlaSamplingRule.mEnableBaseApiAll = c2377911Hw2.LIZ;
                tTSlaSamplingRule.mEnableApiAllUpload = c2377911Hw2.LIZIZ;
                tTSlaSamplingRule.mUrlRegexBlackList = c2377911Hw2.LIZJ;
                tTSlaSamplingRule.mPathEqualWhiteList = c2377911Hw2.LIZLLL;
                tTSlaSamplingRule.mPathPrefixWhiteList = c2377911Hw2.LJFF;
                tTSlaSamplingRule.mPathContainWhiteList = c2377911Hw2.LJ;
                tTSlaSamplingRule.mPathRegexWhiteList = c2377911Hw2.LJI;
                tTSlaSamplingRule.mHostPatternWhiteList = c2377911Hw2.LJIIIIZZ;
                tTSlaSamplingRule.mUrlRegexWhiteList = c2377911Hw2.LJII;
            } else {
                tTSlaSamplingRule = null;
            }
            C1288060jVx c1288060jVx = c1288050jVw.LIZLLL;
            if (c1288060jVx != null) {
                tTEventLogSamplingRule = new TTSamplingSettingProvider.TTEventLogSamplingRule();
                tTEventLogSamplingRule.mEventLogTypeWhiteList = c1288060jVx.LIZ;
            } else {
                tTEventLogSamplingRule = null;
            }
            TTSamplingSettingProvider.TTSlaSamplingSetting tTSlaSamplingSetting = new TTSamplingSettingProvider.TTSlaSamplingSetting();
            tTSlaSamplingSetting.mHostAid = c1288050jVw.LIZ;
            tTSlaSamplingSetting.mSdkAid = c1288050jVw.LIZIZ;
            tTSlaSamplingSetting.mSlaSamplingRule = tTSlaSamplingRule;
            tTSlaSamplingSetting.mEventLogSamplingRule = tTEventLogSamplingRule;
            return tTSlaSamplingSetting;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    private String getProxyConfig(String str) throws IOException {
        BufferedReader bufferedReader;
        String strOptString = "";
        if (!TextUtils.isEmpty(str)) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("ttnet_config.json");
                    File file = new File(StringBuilderCache.release(sb));
                    if (file.exists()) {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                            }
                            strOptString = new JSONObject(sb2.toString()).optString("ttnet_proxy", "");
                            bufferedReader2 = bufferedReader;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                    return strOptString;
                                }
                                return strOptString;
                            } catch (Throwable th2) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                        throw th2;
                                    } catch (IOException e) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        throw th2;
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                        return strOptString;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (IOException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return strOptString;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void preconnectUrl(String str, Map<String, String> map) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).preconnectUrl(str, 1, map);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setBestHostWithRouteSelectionName(String str, String str2) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).setRouteSelectionBestHost(str, str2);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void stopThrottle(String[] strArr, int i) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).stopThrottle(strArr, i);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    public ArrayList<TTThreadConfigInfoProvider.ThreadConfigInfo> convertToCronetThreadConfigInfoList(ArrayList<TTNetThreadConfig> arrayList, boolean z) {
        boolean z2;
        int i;
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList<TTThreadConfigInfoProvider.ThreadConfigInfo> arrayList2 = new ArrayList<>();
                    EnumSet enumSetNoneOf = EnumSet.noneOf(TTNetThreadConfig.ThreadType.class);
                    Iterator<TTNetThreadConfig> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TTNetThreadConfig next = it.next();
                        int i2 = next.LIZIZ;
                        boolean z3 = true;
                        if (i2 >= -20 && i2 <= 19) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z || (i = next.LIZJ) < 51200 || i > 5242880) {
                            z3 = false;
                        }
                        if (z2 || z3) {
                            if (!enumSetNoneOf.contains(next.LIZ)) {
                                TTThreadConfigInfoProvider.ThreadConfigInfo threadConfigInfo = new TTThreadConfigInfoProvider.ThreadConfigInfo();
                                threadConfigInfo.setThreadType(TTThreadConfigInfoProvider.ThreadType.values()[next.LIZ.ordinal()]);
                                if (z2) {
                                    threadConfigInfo.setThreadPriority(next.LIZIZ);
                                }
                                if (z3) {
                                    threadConfigInfo.setThreadStackSize(next.LIZJ);
                                }
                                arrayList2.add(threadConfigInfo);
                                enumSetNoneOf.add(next.LIZ);
                            }
                        }
                    }
                    return arrayList2;
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    private void detectCronetColdStartCrash(final Context context, ExperimentalCronetEngine.Builder builder) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "ss_app_config", 0);
        int i = sharedPreferences.getInt("crash_limit_times", 0);
        this.mCrashLimitTimes = i;
        if (i <= 0) {
            int i2 = sharedPreferences.getInt("ttnet_crash_times", 0);
            this.mTTNetCrashTimes = i2;
            if (i2 > 0) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt("ttnet_crash_times", 0);
                editorEdit.apply();
                return;
            }
            return;
        }
        this.mTTNetCrashTimes = sharedPreferences.getInt("ttnet_crash_times", 0);
        int i3 = sharedPreferences.getInt("crash_detect_interval_ms", 5000);
        this.mCrashDetectTimerInterval = i3;
        if (i3 <= 0) {
            this.mCrashDetectTimerInterval = 5000;
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processname is ");
            sb.append(ProcessUtils.LIZIZ(context));
            sb.append(" count is ");
            sb.append(this.mTTNetCrashTimes);
            sb.append(" limit is ");
            sb.append(this.mCrashLimitTimes);
            sb.append(" interval is ");
            sb.append(this.mCrashDetectTimerInterval);
            Logger.d("CronetClient", StringBuilderCache.release(sb));
        }
        if (this.mTTNetCrashTimes >= this.mCrashLimitTimes) {
            if (Logger.debug()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("processname is ");
                sb2.append(ProcessUtils.LIZIZ(context));
                sb2.append("set secure mode true");
                Logger.d("CronetClient", StringBuilderCache.release(sb2));
            }
            builder.enableTncSecureMode(true);
        }
        if (!ProcessUtils.LIZJ(context)) {
            return;
        }
        final SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        int i4 = this.mTTNetCrashTimes + 1;
        this.mTTNetCrashTimes = i4;
        editorEdit2.putInt("ttnet_crash_times", i4);
        editorEdit2.commit();
        if (Logger.debug()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("processname is ");
            sb3.append(ProcessUtils.LIZIZ(context));
            sb3.append(" save count ");
            sb3.append(this.mTTNetCrashTimes);
            Logger.d("CronetClient", StringBuilderCache.release(sb3));
        }
        C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D(this.mCrashDetectTimerInterval, 0L) { // from class: org.chromium.CronetClient.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (Logger.debug()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("processname is ");
                    sb4.append(ProcessUtils.LIZIZ(context));
                    sb4.append(" clear count ");
                    Logger.d("CronetClient", StringBuilderCache.release(sb4));
                }
                editorEdit2.putInt("ttnet_crash_times", 0);
                editorEdit2.apply();
            }
        });
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void startThrottle(String[] strArr, int i, long j) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).startThrottle(strArr, i, j);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void tryStartNetDetect(String[] strArr, int i, int i2) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).tryStartNetDetect(strArr, i, i2);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public TTDispatchResult ttUrlDispatch(String str, int i, boolean z) throws URISyntaxException {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            Map<String, String> mapTtUrlDispatch = ((ExperimentalCronetEngine) sCronetEngine).ttUrlDispatch(str, i, z);
            String str2 = mapTtUrlDispatch.get("final_url");
            if (!TextUtils.isEmpty(str2)) {
                new URL(str2).toURI();
                return new TTDispatchResult(str2, mapTtUrlDispatch.get("epoch"), mapTtUrlDispatch.get("etag"), mapTtUrlDispatch.get("ttnet_origin_host"));
            }
            throw new UnknownFormatConversionException("ttUrlDispatch returns wrong format");
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void ttDnsResolve(String str, int i, String str2, Map<String, String> map) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).ttDnsResolve(str, i, str2, map);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void addClientOpaqueData(String[] strArr, byte[] bArr, byte[] bArr2, long j, long j2) {
        try {
            if (CronetDependManager.inst().loggerDebug()) {
                CronetDependManager.inst().loggerD("CronetClient", "addClientOpaqueData start");
            }
            if (sCronetEngine instanceof ExperimentalCronetEngine) {
                ((ExperimentalCronetEngine) sCronetEngine).addClientOpaqueData(strArr, bArr, bArr2, j, j2);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void enableTTBizHttpDns(boolean z, String str, String str2, String str3, boolean z2, String str4) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).enableTTBizHttpDns(z, str, str2, str3, z2, str4);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void notifyTNCConfigUpdated(String str, String str2, String str3, String str4, String str5, String str6) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).notifyTNCConfigUpdated(str, str2, str3, str4, str5, str6);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public HttpURLConnection openConnection(Context context, String str, boolean z, String str2, final BaseHttpRequestInfo baseHttpRequestInfo, ICronetAppProvider iCronetAppProvider) throws IOException {
        try {
            if (TTNetInitMetrics.LJ().LIZ == TTNetInitMetrics.CronetInitMode.NONE) {
                TTNetInitMetrics.LJ().LIZ = TTNetInitMetrics.CronetInitMode.LAZY_INIT;
            }
            tryCreateCronetEngine(context, false, false, false, z, str2, false, iCronetAppProvider);
            CronetHttpURLConnection cronetHttpURLConnection = (CronetHttpURLConnection) sCronetEngine.openConnection(new URL(str), Proxy.NO_PROXY, baseHttpRequestInfo.useCronetInputStreamWithTTBuffer);
            cronetHttpURLConnection.setRequestFinishedListener(new RequestFinishedInfo.Listener(baseHttpRequestInfo) { // from class: X.1A64
                public final BaseHttpRequestInfo LIZ;

                public static long LIZ(long j, long j2) {
                    if (j2 == -1 || j == -1 || j2 > j) {
                        return -1L;
                    }
                    return j - j2;
                }

                {
                    super(new Executor() { // from class: X.12mO
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    });
                    this.LIZ = baseHttpRequestInfo;
                }

                public static long LIZIZ(Date date) {
                    if (date == null) {
                        return -1L;
                    }
                    return date.getTime();
                }

                public static long LIZJ(Long l) {
                    if (l == null) {
                        return -1L;
                    }
                    return l.longValue();
                }

                @Override // com.ttnet.org.chromium.net.RequestFinishedInfo.Listener
                public final void onRequestFinished(RequestFinishedInfo requestFinishedInfo) throws JSONException {
                    RequestFinishedInfo.Metrics metrics;
                    int iIntValue;
                    JSONObject jSONObject;
                    InterfaceC2177751A4s interfaceC2177751A4s;
                    JSONObject jSONObject2;
                    if (this.LIZ == null || requestFinishedInfo == null || (metrics = requestFinishedInfo.getMetrics()) == null) {
                        return;
                    }
                    this.LIZ.nativeRequestStartTime = LIZIZ(metrics.getRequestStart());
                    this.LIZ.metrics.setKernelDns(LIZ(LIZIZ(metrics.getDnsEnd()), LIZIZ(metrics.getDnsStart())));
                    this.LIZ.metrics.setKernelTCPConnect(LIZ(LIZIZ(metrics.getConnectEnd()), LIZIZ(metrics.getConnectStart())));
                    this.LIZ.metrics.setKernelTls(LIZ(LIZIZ(metrics.getSslEnd()), LIZIZ(metrics.getSslStart())));
                    this.LIZ.metrics.setKernelSend(LIZ(LIZIZ(metrics.getSendingEnd()), LIZIZ(metrics.getSendingStart())));
                    this.LIZ.metrics.setKernelPush(LIZ(LIZIZ(metrics.getPushEnd()), LIZIZ(metrics.getPushStart())));
                    this.LIZ.metrics.setKernelTTFB(LIZJ(metrics.getTtfbMs()));
                    this.LIZ.metrics.setKernelReceiveBody(LIZ(LIZIZ(metrics.getRequestEnd()), LIZIZ(metrics.getResponseStart())));
                    this.LIZ.metrics.setKernelTotal(LIZJ(metrics.getTotalTimeMs()));
                    this.LIZ.metrics.setUpperAddCookieDurationUs(LIZJ(metrics.getAddCookieCostUs()));
                    this.LIZ.metrics.setUpperSaveCookieDurationUs(LIZJ(metrics.getSaveCookieCostUs()));
                    RetrofitMetrics retrofitMetrics = this.LIZ.metrics;
                    Integer requestCookieSource = metrics.getRequestCookieSource();
                    if (requestCookieSource == null) {
                        iIntValue = -1;
                    } else {
                        iIntValue = requestCookieSource.intValue();
                    }
                    retrofitMetrics.setRequestCookieSourceType(iIntValue);
                    this.LIZ.metrics.setNetworkKernelRawRequestLog(metrics.getRequestLog());
                    Object obj = new Object() { // from class: X.1A5u
                    };
                    metrics.getURLDispatchDropReason();
                    this.LIZ.metrics.setRequestExtraInfo(obj);
                    BaseHttpRequestInfo baseHttpRequestInfo2 = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(metrics.getPeerAddr());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(metrics.getPeerPort());
                    baseHttpRequestInfo2.remoteIp = StringBuilderCache.release(sb);
                    this.LIZ.isSocketReused = metrics.getSocketReused();
                    this.LIZ.sentByteCount = LIZJ(metrics.getSentByteCount());
                    this.LIZ.receivedByteCount = LIZJ(metrics.getReceivedByteCount());
                    this.LIZ.retryAttempts = LIZJ(metrics.getRetryAttempts());
                    this.LIZ.requestHeaders = metrics.getRequestHeaders();
                    this.LIZ.responseHeaders = metrics.getResponseHeaders();
                    this.LIZ.hasSampled = metrics.getPreSamplingReportable();
                    this.LIZ.bypassApiReport = metrics.getBypassApiReport();
                    if (TextUtils.isEmpty(this.LIZ.requestLog) && (jSONObject = this.LIZ.extraInfo) != null && (interfaceC2177751A4s = C1A5E.LJIILIIL) != null && (jSONObject2 = ((AppConfig) interfaceC2177751A4s).y) != null) {
                        try {
                            jSONObject.put("ab_test", jSONObject2);
                        } catch (JSONException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    try {
                        BaseHttpRequestInfo baseHttpRequestInfo3 = this.LIZ;
                        baseHttpRequestInfo3.metrics.extra.put("sentByteCount", Long.valueOf(baseHttpRequestInfo3.sentByteCount));
                        BaseHttpRequestInfo baseHttpRequestInfo4 = this.LIZ;
                        baseHttpRequestInfo4.metrics.extra.put("receivedByteCount", Long.valueOf(baseHttpRequestInfo4.receivedByteCount));
                        BaseHttpRequestInfo baseHttpRequestInfo5 = this.LIZ;
                        baseHttpRequestInfo5.extraInfo.put("retrofit", baseHttpRequestInfo5.metrics.getRetrofitLog());
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    this.LIZ.metrics.markNetworkKernelLogCollected();
                }
            });
            return cronetHttpURLConnection;
        } catch (Throwable th) {
            if (!(th instanceof MalformedURLException)) {
                if ((th instanceof UnsupportedOperationException) && th.getMessage() != null && th.getMessage().contains("Unexpected protocol")) {
                    throw new IOException("MalformedURLException", th);
                }
                throw new IOException(th);
            }
            throw th;
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void setZstdFuncAddr(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).setZstdFuncAddr(j, j2, j3, j4, j5, j6, j7, j8);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(86:16|(1:21)(1:20)|22|242|23|(81:25|(2:27|32)|33|269|34|35|(1:37)|38|255|39|42|(1:46)|47|(1:49)|50|259|51|(2:53|(2:55|58))|59|273|60|(2:62|(2:64|67))|68|250|69|(2:71|(2:73|76))|77|(1:79)|(1:81)|82|(1:84)|85|(4:87|263|88|(1:90)(1:93))|94|(1:96)|97|277|98|(2:100|(1:107))|108|253|109|(2:111|(1:118))|119|265|120|(2:122|(3:126|(2:129|127)|279))|132|275|133|(2:135|(2:137|140))|141|248|142|(1:144)(1:147)|148|(2:150|(1:152))|153|246|154|(26:156|(1:158)|176|244|177|(1:179)(1:182)|183|(1:185)|186|(1:188)|189|271|190|(1:192)(1:195)|196|(1:198)|257|199|(1:201)|(1:205)|206|(1:208)(1:209)|210|(1:212)(1:216)|213|(8:215|261|217|(1:219)|220|(1:223)|224|(3:228|(1:230)|231)))(1:161)|162|(29:267|164|(1:166)|167|(1:169)|176|244|177|(0)(0)|183|(0)|186|(0)|189|271|190|(0)(0)|196|(0)|257|199|(0)|(0)|206|(0)(0)|210|(0)(0)|213|(0))|173|(9:175|176|244|177|(0)(0)|183|(0)|186|(0))|189|271|190|(0)(0)|196|(0)|257|199|(0)|(0)|206|(0)(0)|210|(0)(0)|213|(0))(1:30)|31|33|269|34|35|(0)|38|255|39|42|(2:44|46)|47|(0)|50|259|51|(0)|59|273|60|(0)|68|250|69|(0)|77|(0)|(0)|82|(0)|85|(0)|94|(0)|97|277|98|(0)|108|253|109|(0)|119|265|120|(0)|132|275|133|(0)|141|248|142|(0)(0)|148|(0)|153|246|154|(0)(0)|162|(0)|173|(0)|189|271|190|(0)(0)|196|(0)|257|199|(0)|(0)|206|(0)(0)|210|(0)(0)|213|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02fe, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02ff, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x032a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x032b, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0395, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0396, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03bb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03bc, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03e4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03e5, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0443, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0444, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x047a, code lost:
    
        if (r7 != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04d9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04da, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x04f3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04f4, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x018a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x018b, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
        r4.enableHttpCache(0, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01cf, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01fa, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0224, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0225, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02eb A[Catch: all -> 0x02fe, TryCatch #18 {all -> 0x02fe, blocks: (B:98:0x02e7, B:100:0x02eb), top: B:277:0x02e7, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0317 A[Catch: all -> 0x032a, TryCatch #6 {all -> 0x032a, blocks: (B:109:0x0313, B:111:0x0317), top: B:253:0x0313, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0343 A[Catch: all -> 0x0395, TryCatch #12 {all -> 0x0395, blocks: (B:120:0x033f, B:122:0x0343), top: B:265:0x033f, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03a4 A[Catch: all -> 0x03bb, TryCatch #17 {all -> 0x03bb, blocks: (B:133:0x03a0, B:135:0x03a4), top: B:275:0x03a0, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03d3 A[Catch: all -> 0x03e4, TRY_LEAVE, TryCatch #3 {all -> 0x03e4, blocks: (B:142:0x03cf, B:144:0x03d3), top: B:248:0x03cf, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03ef A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0428 A[Catch: all -> 0x0443, TryCatch #2 {all -> 0x0443, blocks: (B:154:0x0424, B:156:0x0428), top: B:246:0x0424, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0482 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0491 A[Catch: all -> 0x04a2, TRY_LEAVE, TryCatch #1 {all -> 0x04a2, blocks: (B:177:0x048d, B:179:0x0491), top: B:244:0x048d, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04ad A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04ba A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04c8 A[Catch: all -> 0x04d9, TRY_LEAVE, TryCatch #15 {all -> 0x04d9, blocks: (B:190:0x04c4, B:192:0x04c8), top: B:271:0x04c4, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04e4 A[Catch: all -> 0x05a7, TRY_LEAVE, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04ef A[Catch: Exception -> 0x04f3, all -> 0x05a7, TRY_LEAVE, TryCatch #8 {Exception -> 0x04f3, blocks: (B:199:0x04e7, B:201:0x04ef), top: B:257:0x04e7, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04f9 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0502 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x053a A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0543 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0548 A[Catch: all -> 0x05a7, TRY_LEAVE, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0452 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0139 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a9 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b7 A[Catch: all -> 0x01ce, TryCatch #9 {all -> 0x01ce, blocks: (B:51:0x01b3, B:53:0x01b7), top: B:259:0x01b3, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e2 A[Catch: all -> 0x01f9, TryCatch #16 {all -> 0x01f9, blocks: (B:60:0x01de, B:62:0x01e2), top: B:273:0x01de, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020d A[Catch: all -> 0x0224, TryCatch #4 {all -> 0x0224, blocks: (B:69:0x0209, B:71:0x020d), top: B:250:0x0209, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025a A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x026a A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0294 A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b6 A[Catch: all -> 0x05a7, TRY_LEAVE, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02dd A[Catch: all -> 0x05a7, TryCatch #5 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0021, B:12:0x0025, B:14:0x002b, B:15:0x0032, B:16:0x0033, B:18:0x0042, B:22:0x004b, B:32:0x0088, B:33:0x008c, B:34:0x00de, B:35:0x00e8, B:37:0x0139, B:38:0x013c, B:42:0x0192, B:44:0x0198, B:46:0x019e, B:47:0x01a3, B:49:0x01a9, B:50:0x01ac, B:58:0x01d3, B:59:0x01d7, B:67:0x01fe, B:68:0x0202, B:76:0x0229, B:77:0x022d, B:79:0x025a, B:81:0x026a, B:82:0x0271, B:84:0x0294, B:85:0x02ac, B:87:0x02b6, B:92:0x02d3, B:94:0x02d7, B:96:0x02dd, B:97:0x02e0, B:105:0x0303, B:107:0x0309, B:108:0x030c, B:116:0x032f, B:118:0x0335, B:119:0x0338, B:124:0x0355, B:126:0x035b, B:127:0x0363, B:129:0x0369, B:132:0x0399, B:140:0x03c0, B:141:0x03c8, B:148:0x03e9, B:150:0x03ef, B:152:0x0409, B:153:0x041d, B:158:0x043e, B:176:0x0486, B:183:0x04a7, B:185:0x04ad, B:186:0x04b0, B:188:0x04ba, B:189:0x04bd, B:196:0x04de, B:198:0x04e4, B:199:0x04e7, B:201:0x04ef, B:205:0x04f9, B:206:0x04fc, B:210:0x0506, B:212:0x053a, B:213:0x053d, B:215:0x0543, B:233:0x0590, B:216:0x0548, B:209:0x0502, B:203:0x04f4, B:194:0x04da, B:181:0x04a3, B:162:0x0448, B:173:0x047c, B:175:0x0482, B:171:0x0477, B:160:0x0444, B:146:0x03e5, B:139:0x03bc, B:131:0x0396, B:115:0x032b, B:104:0x02ff, B:75:0x0225, B:66:0x01fa, B:57:0x01cf, B:41:0x018b, B:29:0x0082, B:234:0x0593, B:235:0x05a5, B:23:0x0066, B:25:0x006a, B:177:0x048d, B:179:0x0491, B:154:0x0424, B:156:0x0428, B:142:0x03cf, B:144:0x03d3, B:69:0x0209, B:71:0x020d, B:109:0x0313, B:111:0x0317, B:39:0x0156, B:51:0x01b3, B:53:0x01b7, B:217:0x054d, B:219:0x0555, B:220:0x0558, B:223:0x0560, B:224:0x0563, B:226:0x0570, B:228:0x0576, B:230:0x0585, B:231:0x0588, B:88:0x02bd, B:90:0x02c1, B:120:0x033f, B:122:0x0343, B:164:0x0452, B:166:0x0465, B:167:0x0468, B:169:0x0471, B:190:0x04c4, B:192:0x04c8, B:60:0x01de, B:62:0x01e2, B:133:0x03a0, B:135:0x03a4, B:98:0x02e7, B:100:0x02eb), top: B:252:0x0007, inners: #0, #1, #2, #3, #4, #6, #7, #8, #9, #10, #11, #12, #13, #15, #16, #17, #18 }] */
    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryCreateCronetEngine(android.content.Context r15, boolean r16, boolean r17, boolean r18, boolean r19, java.lang.String r20, boolean r21, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider r22) {
        /*
            Method dump skipped, instructions count: 1451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.CronetClient.tryCreateCronetEngine(android.content.Context, boolean, boolean, boolean, boolean, java.lang.String, boolean, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider):void");
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient
    public void notifyStoreRegionUpdated(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (sCronetEngine instanceof ExperimentalCronetEngine) {
            ((ExperimentalCronetEngine) sCronetEngine).updateStoreRegionFromServer(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
            return;
        }
        throw new UnsupportedOperationException("CronetEngine has not been initialized.");
    }
}
