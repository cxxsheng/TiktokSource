package com.bytedance.android.livesdkapi.host;

import X.C07W2;
import X.C0ZNX;
import X.C907920Zcp;
import android.content.Context;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.model.SettingsExtraInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ILivePlayerHostService {
    ILivePlayerALogger alog();

    int appId();

    String appLogServerDeviceID();

    String appName();

    String appRegion();

    int audienceCount();

    String channel();

    Context context();

    String currentUserId();

    float deviceScore();

    long dnsDelayLoadTime(String str);

    void doJatoBigCore();

    void doJatoBoostCpu(long j);

    void doJatoRestCore();

    boolean enableLiveIO();

    <T extends C07W2> HashMap<Class<T>, T> getBusiness();

    C0ZNX getColorWeakModelEffectInfo();

    @Deprecated(message = "tmp save for saas")
    <T> T getConfig(Class<T> cls);

    Map<String, Double> getCpuRateAndSpeed(Context context, boolean z);

    int getDalvikPss(Context context);

    String getEffectModelFilePath(String str);

    String getGeckoRootDirPath();

    Object getHostData(HostDataKey hostDataKey);

    Map<String, Long> getPssInfo(boolean z, boolean z2);

    Map<String, Object> getQualityBySdkKey(String str, String str2);

    JSONObject getResolutionSdkParamsObj(String str, String str2);

    <T> T getSettingsValueForKey(String str, T t2);

    <T> T getSettingsValueForKey(String str, T t2, SettingsExtraInfo settingsExtraInfo);

    JSONObject getStreamDataJsonObject(String str);

    LivePlayerHostFlavor hostFlavor();

    boolean isFoldScreen();

    boolean isFreeFlow();

    boolean isLocalTest();

    boolean isPad();

    ILivePlayerNetwork livePlayerNetwork();

    int loadLibrary(String str);

    Map<String, String> nqeParams();

    <T> T onGetConfig(T t2);

    void onNetworkQualityChanged(int i, String str);

    void postRxBusEvent(Object obj);

    JSONObject readSeiJsonCache(String str);

    String readSharedPreferences(String str, String str2);

    void reportDataToDiagnoseDataManager(JSONObject jSONObject);

    boolean shouldResetVrEnable();

    void slardarLog(String str, JSONObject jSONObject);

    void teaLog(String str, Map<String, String> map);

    String tobLicenseDir();

    void traceLog(C907920Zcp c907920Zcp);

    void updateSetting();

    int updateVersionCode();

    void writeSharedPreferences(String str, String str2);

    void writeToSeiJsonCache(String str, JSONObject jSONObject);
}
