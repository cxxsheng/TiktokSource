package com.ss.videoarch.strategy.strategy.liveio;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.IFunctionCalledByStrategyEngine;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LiveIOEngine {
    public IFunctionCalledByStrategyEngine mEngine;
    public Map<String, PreconnInfo> mPreconnResultsMap;
    public List<String> mPreconnDomainList = new ArrayList();
    public Map<String, Integer> mPreconnProtoInfoMap = new ArrayMap();
    public Map<String, JSONObject> mPreconnParamsMap = new ArrayMap();
    public final String QUIC = "quic";
    public long mTTL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public int mPreconnMapCapacity = 50;

    public class PreconnInfo {
        public JSONObject preConnResults;
        public long preconnUpdateTime;

        public JSONObject getPreConnResults() {
            return this.preConnResults;
        }

        public long getPreconnUpdateTime() {
            return this.preconnUpdateTime;
        }

        public PreconnInfo(JSONObject jSONObject, long j) {
            this.preConnResults = jSONObject;
            this.preconnUpdateTime = j;
        }
    }

    public void resetPreconnResults() {
        Map<String, PreconnInfo> map = this.mPreconnResultsMap;
        if (map != null && !map.isEmpty()) {
            this.mPreconnResultsMap.clear();
        }
    }

    public void updatePreconnResultMap() {
        Map<String, PreconnInfo> map = this.mPreconnResultsMap;
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, PreconnInfo>> it = this.mPreconnResultsMap.entrySet().iterator();
            while (it.hasNext()) {
                PreconnInfo value = it.next().getValue();
                if (value != null) {
                    long preconnUpdateTime = value.getPreconnUpdateTime();
                    if (preconnUpdateTime > 0 && System.currentTimeMillis() - preconnUpdateTime > this.mTTL) {
                        it.remove();
                    }
                }
            }
        }
    }

    public void setIFunctionCalledByStrategyEngine(IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine) {
        if (iFunctionCalledByStrategyEngine != null) {
            this.mEngine = iFunctionCalledByStrategyEngine;
        }
    }

    public void notifyCharacterChange(String str) {
        IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine = this.mEngine;
        if (iFunctionCalledByStrategyEngine != null) {
            iFunctionCalledByStrategyEngine.callFunctionByKey(2, str);
        }
    }

    public LiveIOEngine(IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine) {
        this.mEngine = null;
        if (iFunctionCalledByStrategyEngine != null) {
            this.mEngine = iFunctionCalledByStrategyEngine;
        }
    }

    public JSONObject getPreconnResults(String str) {
        PreconnInfo preconnInfo;
        Map<String, PreconnInfo> map = this.mPreconnResultsMap;
        if (map == null || map.isEmpty() || !this.mPreconnResultsMap.containsKey(str) || (preconnInfo = this.mPreconnResultsMap.get(str)) == null) {
            return null;
        }
        return preconnInfo.getPreConnResults();
    }

    public void savePreconnResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = "";
            if (jSONObject.has("ip")) {
                strOptString = jSONObject.optString("ip");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
            }
            Map<String, PreconnInfo> map = this.mPreconnResultsMap;
            if (map != null) {
                if (map.size() >= this.mPreconnMapCapacity) {
                    updatePreconnResultMap();
                }
                this.mPreconnResultsMap.put(strOptString, new PreconnInfo(jSONObject, System.currentTimeMillis()));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.liveio.LiveIOEngine", "savePreconnResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setLiveIOPreconnConfig(String str) {
        String strOptString;
        String str2 = (String) LSSettings.inst().getAppInfoForKey("live_stream_strategy_preconnect_protocol", "{}");
        this.mPreconnDomainList = (List) LSSettings.inst().getAppInfoForKey("live_stream_strategy_preconnect_domains", new ArrayList());
        String str3 = (String) LSSettings.inst().getAppInfoForKey("live_stream_strategy_peconnect_params", "{}");
        this.mTTL = ((Long) LSSettings.inst().getAppInfoForKey("live_stream_strategy_peconnect_result_ttl", Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL))).longValue();
        this.mPreconnMapCapacity = ((Integer) LSSettings.inst().getAppInfoForKey("live_stream_strategy_peconnect_result_capacity", 50)).intValue();
        this.mPreconnResultsMap = new ArrayMap(this.mPreconnMapCapacity);
        if (str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.mPreconnProtoInfoMap.put(next, Integer.valueOf(jSONObject.optInt(next)));
                    if (str3 != null && (strOptString = new JSONObject(str3).optString(next)) != null) {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        if (next.equals("quic") && !TextUtils.isEmpty(str)) {
                            jSONObject2.put("scfg_address", str);
                        }
                        this.mPreconnParamsMap.put(next, jSONObject2);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.liveio.LiveIOEngine", "setLiveIOPreconnConfig", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void doPreConnectTask(String str, String str2) {
        JSONObject jSONObject;
        PreconnInfo preconnInfo;
        if (this.mPreconnDomainList.isEmpty() || this.mPreconnProtoInfoMap.isEmpty() || !this.mPreconnDomainList.contains(str)) {
            return;
        }
        Map<String, PreconnInfo> map = this.mPreconnResultsMap;
        if (map != null && map.containsKey(str2) && (preconnInfo = this.mPreconnResultsMap.get(str2)) != null) {
            long preconnUpdateTime = preconnInfo.getPreconnUpdateTime();
            if (preconnUpdateTime > 0 && System.currentTimeMillis() - preconnUpdateTime < this.mTTL) {
                return;
            }
        }
        for (String str3 : this.mPreconnProtoInfoMap.keySet()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                int iIntValue = this.mPreconnProtoInfoMap.get(str3).intValue();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("given_ips", str2);
                jSONObject3.put("host", str);
                jSONObject3.put("port", iIntValue);
                jSONObject3.put("suggest_protocol", str3);
                jSONObject2.put("url_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                if (this.mPreconnParamsMap.containsKey(str3) && (jSONObject = this.mPreconnParamsMap.get(str3)) != null) {
                    jSONObject2.put("preconn_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine = this.mEngine;
                if (iFunctionCalledByStrategyEngine != null) {
                    iFunctionCalledByStrategyEngine.callFunctionByKey(1, String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.liveio.LiveIOEngine", "doPreConnectTask", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
