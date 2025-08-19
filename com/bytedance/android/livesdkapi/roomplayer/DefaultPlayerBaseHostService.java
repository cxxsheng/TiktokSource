package com.bytedance.android.livesdkapi.roomplayer;

import X.C07W2;
import X.C0ZNX;
import X.C0ZXS;
import X.C0ZYL;
import X.C0ZYT;
import X.C0ZYY;
import X.C0ZZ9;
import X.C0ZZJ;
import X.C0ZZK;
import X.C0ZZL;
import X.C0ZZM;
import X.C0ZZQ;
import X.C442780HHt;
import X.C903470ZPq;
import X.C904910ZVe;
import X.C905620ZXx;
import X.C906060ZZp;
import X.C906100ZZt;
import X.C906540Zab;
import X.C906720Zat;
import X.C906880Zb9;
import X.C907160Zbb;
import X.C907650ZcO;
import X.C907920Zcp;
import android.content.Context;
import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerPrePrepareConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.model.PlayerTrafficMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;
import com.bytedance.android.livesdkapi.model.SettingsExtraInfo;
import com.bytedance.android.livesdkapi.model.SurfaceViewSmoothConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class DefaultPlayerBaseHostService implements ILivePlayerHostService {
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public ILivePlayerALogger alog() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int appId() {
        return 1128;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appLogServerDeviceID() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appName() {
        return "undefine";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String appRegion() {
        return "undefine";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int audienceCount() {
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String channel() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Context context() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String currentUserId() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public float deviceScore() {
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public long dnsDelayLoadTime(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return 5L;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void doJatoBigCore() {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void doJatoBoostCpu(long j) {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void doJatoRestCore() {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean enableLiveIO() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public C0ZNX getColorWeakModelEffectInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int getDalvikPss(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String getEffectModelFilePath(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String getGeckoRootDirPath() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Object getHostData(HostDataKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, Long> getPssInfo(boolean z, boolean z2) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, Object> getQualityBySdkKey(String identifier, String sdkKey) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final JSONObject getResolutionSdkParamsObj(String streamDataString, String sdkKey) {
        Intrinsics.checkNotNullParameter(streamDataString, "streamDataString");
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T> T getSettingsValueForKey(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T getSettingsValueForKey(String key, T defaultValue, SettingsExtraInfo settingsExtraInfo) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(settingsExtraInfo, "settingsExtraInfo");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isFoldScreen() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isFreeFlow() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isLocalTest() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public boolean isPad() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public ILivePlayerNetwork livePlayerNetwork() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int loadLibrary(String shortName) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T> T onGetConfig(T t2) {
        return t2;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void onNetworkQualityChanged(int i, String str) {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void postRxBusEvent(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final JSONObject readSeiJsonCache(String seiJsonString) {
        Intrinsics.checkNotNullParameter(seiJsonString, "seiJsonString");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String readSharedPreferences(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return defaultValue;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void reportDataToDiagnoseDataManager(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean shouldResetVrEnable() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void slardarLog(String tag, JSONObject info) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void teaLog(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public String tobLicenseDir() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void traceLog(C907920Zcp traceLogData) {
        Intrinsics.checkNotNullParameter(traceLogData, "traceLogData");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public void updateSetting() {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public int updateVersionCode() {
        return 1234;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void writeSharedPreferences(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void writeToSeiJsonCache(String seiJsonString, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(seiJsonString, "seiJsonString");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public LivePlayerHostFlavor hostFlavor() {
        return LivePlayerHostFlavor.DEFAULT;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public <T extends C07W2> HashMap<Class<T>, T> getBusiness() {
        return new HashMap<>();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, String> nqeParams() {
        return new HashMap();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public JSONObject getStreamDataJsonObject(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        return new JSONObject();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T getConfig(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, C0ZZL.class)) {
            return (T) new C0ZZL();
        }
        if (Intrinsics.areEqual(type, PlayerApplogConfig.class)) {
            return (T) new PlayerApplogConfig(false, false, false, 0L, false, false, false, new ArrayList());
        }
        if (Intrinsics.areEqual(type, PlayerOptimizeConfig.class)) {
            return (T) new PlayerOptimizeConfig();
        }
        if (Intrinsics.areEqual(type, PlayerFeatureConfig.class)) {
            return (T) new PlayerFeatureConfig();
        }
        if (Intrinsics.areEqual(type, PlayerMonitorConfig.class)) {
            return (T) new PlayerMonitorConfig(true, false, false, false, true, true, true, true, true, true, false, false);
        }
        if (Intrinsics.areEqual(type, PlayerBlackScreenMonitorConfig.class)) {
            return (T) new PlayerBlackScreenMonitorConfig(1000, 5L, 60L);
        }
        if (Intrinsics.areEqual(type, PlayerTrafficMonitorConfig.class)) {
            return (T) new PlayerTrafficMonitorConfig(true, 600L, 500L);
        }
        if (Intrinsics.areEqual(type, C0ZZK.class)) {
            return (T) new C0ZZK(10);
        }
        if (Intrinsics.areEqual(type, PlayerConfig.class)) {
            return (T) new PlayerConfig(true, true, false, true, false, true, true, true, true, true, true, true, true, false, true, false, true, true, true, true, true, false, true, false);
        }
        if (Intrinsics.areEqual(type, PlayerModularizationConfig.class)) {
            return (T) new PlayerModularizationConfig(true, false);
        }
        if (Intrinsics.areEqual(type, PlayerShareConfig.class)) {
            return (T) new PlayerShareConfig(true, 0, new ArrayList(), new ArrayList(), 100L, false, new ArrayList(), new ArrayList(), false, new ArrayList(), true, false, false, false);
        }
        if (Intrinsics.areEqual(type, C442780HHt.class)) {
            return (T) new C442780HHt(false, 3);
        }
        if (Intrinsics.areEqual(type, C0ZZ9.class)) {
            return (T) new C0ZZ9(true, true, true, true, true, false, true, true, true, true, 5, 5, false, false, false, 0);
        }
        if (Intrinsics.areEqual(type, PlayerSpmLoggerConfig.class)) {
            return (T) new PlayerSpmLoggerConfig(false, true, true, false);
        }
        if (Intrinsics.areEqual(type, C906060ZZp.class)) {
            return (T) new C906060ZZp(true, 1.1f, 7, 0.9f, 3);
        }
        if (Intrinsics.areEqual(type, PlayerSurfaceRenderConfig.class)) {
            return (T) new PlayerSurfaceRenderConfig(false, false, false, false, false, false);
        }
        if (Intrinsics.areEqual(type, C907650ZcO.class)) {
            return (T) new C907650ZcO(false, 0, "", "");
        }
        if (Intrinsics.areEqual(type, C906540Zab.class)) {
            return (T) new C906540Zab();
        }
        if (Intrinsics.areEqual(type, C0ZZJ.class)) {
            return (T) new C0ZZJ(false, false);
        }
        if (Intrinsics.areEqual(type, C904910ZVe.class)) {
            return (T) new C904910ZVe(false, true);
        }
        if (Intrinsics.areEqual(type, PlayerVrConfig.class)) {
            return (T) new PlayerVrConfig(true, true, true, true, "", true, "", -1.0f);
        }
        if (Intrinsics.areEqual(type, C903470ZPq.class)) {
            return (T) new C903470ZPq();
        }
        if (Intrinsics.areEqual(type, C906720Zat.class)) {
            return (T) new C906720Zat();
        }
        if (Intrinsics.areEqual(type, C0ZZQ.class)) {
            return (T) new C0ZZQ();
        }
        if (Intrinsics.areEqual(type, C0ZYY.class)) {
            return (T) new C0ZYY();
        }
        if (Intrinsics.areEqual(type, C906100ZZt.class)) {
            return (T) new C906100ZZt();
        }
        if (Intrinsics.areEqual(type, PlayerPrePrepareConfig.class)) {
            return (T) new PlayerPrePrepareConfig();
        }
        if (Intrinsics.areEqual(type, C0ZYT.class)) {
            return (T) new C0ZYT();
        }
        if (Intrinsics.areEqual(type, C0ZYL.class)) {
            return (T) new C0ZYL();
        }
        if (Intrinsics.areEqual(type, SurfaceViewSmoothConfig.class)) {
            return (T) new SurfaceViewSmoothConfig(false);
        }
        if (Intrinsics.areEqual(type, C906880Zb9.class)) {
            return (T) new C906880Zb9();
        }
        if (Intrinsics.areEqual(type, C0ZXS.class)) {
            return (T) new C0ZXS();
        }
        if (Intrinsics.areEqual(type, C0ZZM.class)) {
            return (T) new C0ZZM();
        }
        if (Intrinsics.areEqual(type, C907160Zbb.class)) {
            return (T) new C907160Zbb();
        }
        if (Intrinsics.areEqual(type, C905620ZXx.class)) {
            return (T) new C905620ZXx();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unSupport Player Config ");
        sb.append(type.getSimpleName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public Map<String, Double> getCpuRateAndSpeed(Context appContext, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new HashMap();
    }
}
