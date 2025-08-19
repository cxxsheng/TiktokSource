package com.bytedance.frameworks.baselib.network.http.cronet;

import X.C13B7;
import X.C909570ZfU;
import android.content.Context;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.TTDispatchResult;
import java.net.HttpURLConnection;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public interface ICronetClient {

    public interface ICronetBootFailureCheckerProvider {
        boolean isCronetBootFailureExpected();
    }

    public interface ICronetThreadStackOptFailureCheckerProvider {
        String getThreadStackInitReason();

        boolean isCronetThreadStackOptFailureExpected();
    }

    void addClientOpaqueData(String[] strArr, byte[] bArr, byte[] bArr2, long j, long j2);

    void bindBigCore(TTNetThreadConfig.ThreadType threadType);

    void bindLittleCore(TTNetThreadConfig.ThreadType threadType);

    void clearClientOpaqueData();

    void enableTTBizHttpDns(boolean z, String str, String str2, String str3, boolean z2, String str4);

    int getCronetInternalErrorCode(HttpURLConnection httpURLConnection);

    String getCronetVersion();

    int getEffectiveConnectionType();

    int getEffectiveHttpRttMs();

    int getEffectiveRxThroughputKbps();

    int getEffectiveTransportRttMs();

    Map<String, C13B7> getGroupRttEstimates();

    void getMappingRequestState(String str);

    C13B7 getNetworkQuality();

    int getNetworkQualityLevel();

    C909570ZfU getPacketLossRateMetrics(int i);

    boolean isCronetHttpURLConnection(HttpURLConnection httpURLConnection);

    void notifyStoreRegionUpdated(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11);

    boolean notifySwitchToMultiNetwork(boolean z);

    void notifyTNCConfigUpdated(String str, String str2, String str3, String str4, String str5, String str6);

    HttpURLConnection openConnection(Context context, String str, boolean z, String str2, BaseHttpRequestInfo baseHttpRequestInfo, ICronetAppProvider iCronetAppProvider);

    void preconnectUrl(String str, Map<String, String> map);

    void removeClientOpaqueData(String str);

    void reportNetDiagnosisUserLog(String str);

    void resetCoreBind(TTNetThreadConfig.ThreadType threadType);

    void runInBackGround(boolean z);

    void setAlogFuncAddr(long j);

    void setBestHostWithRouteSelectionName(String str, String str2);

    void setCookieInitCompleted();

    void setCronetBootFailureCheckerProvider(ICronetBootFailureCheckerProvider iCronetBootFailureCheckerProvider);

    void setCronetThreadStackOptFailureCheckerProvider(ICronetThreadStackOptFailureCheckerProvider iCronetThreadStackOptFailureCheckerProvider);

    void setHostResolverRules(String str);

    void setHttpDnsForTesting(boolean z, boolean z2, boolean z3);

    void setProxy(String str);

    void setSlaSamplingSetting(JSONObject jSONObject);

    void setZstdFuncAddr(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8);

    void startThrottle(String[] strArr, int i, long j);

    void stopThrottle(String[] strArr, int i);

    void triggerGetDomain(boolean z);

    void triggerSwitchingToCellular();

    void tryCreateCronetEngine(Context context, boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, ICronetAppProvider iCronetAppProvider);

    void tryStartNetDetect(String[] strArr, int i, int i2);

    void ttDnsResolve(String str, int i, String str2, Map<String, String> map);

    TTDispatchResult ttUrlDispatch(String str, int i, boolean z);
}
