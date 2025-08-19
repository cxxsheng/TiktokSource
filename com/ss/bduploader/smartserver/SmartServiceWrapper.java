package com.ss.bduploader.smartserver;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SmartServiceWrapper implements SmartServiceInterface {
    public SmartService mMLSDKService;
    public String mMLSDKEngineType = "";
    public String mMLSDKServiceName = "";
    public String mMLSDKOutputType = "";
    public String mIntelligentURL = "";

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public void runAsync(Map map, SmartServiceListener smartServiceListener) {
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public float runAsyncJsonObject(JSONObject jSONObject, SmartServiceListener smartServiceListener) {
        return 0.0f;
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public float runSyncJsonObject(JSONObject jSONObject) {
        return 0.0f;
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public void setIntValue(int i, int i2) {
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public void preloadEnv() {
        SmartService smartService = this.mMLSDKService;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public boolean serviceEnabled() {
        SmartService smartService = this.mMLSDKService;
        if (smartService != null && smartService.enable()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public void configServer() {
        if (!TextUtils.isEmpty(this.mMLSDKEngineType) && !TextUtils.isEmpty(this.mMLSDKOutputType) && !TextUtils.isEmpty(this.mMLSDKServiceName) && !TextUtils.isEmpty(this.mIntelligentURL)) {
            SmartService smartServiceLIZIZ = SmartServiceManager.LIZJ().LIZIZ(this.mMLSDKServiceName);
            this.mMLSDKService = smartServiceLIZIZ;
            if (smartServiceLIZIZ != null) {
                SmartServiceConfig smartServiceConfig = new SmartServiceConfig(this.mMLSDKServiceName);
                Map<String, Object> mapLIZ = smartServiceConfig.LIZ();
                mapLIZ.put("engineType", this.mMLSDKEngineType);
                mapLIZ.put("outputType", this.mMLSDKOutputType);
                mapLIZ.put("packageUrl", this.mIntelligentURL);
                this.mMLSDKService.LJFF(smartServiceConfig);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public float runSync(Map map) {
        SmartOutputData smartOutputDataRunSync;
        SmartInputData smartInputData = new SmartInputData();
        Map<String, Object> mapLIZLLL = smartInputData.LIZLLL();
        for (Object obj : map.keySet()) {
            mapLIZLLL.put(obj, map.get(obj));
        }
        SmartService smartService = this.mMLSDKService;
        if (smartService != null && smartService.enable() && (smartOutputDataRunSync = this.mMLSDKService.runSync(smartInputData)) != null && smartOutputDataRunSync.success() && smartOutputDataRunSync.getValue() != null) {
            return smartOutputDataRunSync.getValue().floatValue();
        }
        return -1.0f;
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public void setStringValue(int i, String str) {
        switch (i) {
            case 1000:
                this.mMLSDKEngineType = str;
                break;
            case 1001:
                this.mMLSDKServiceName = str;
                break;
            case 1002:
                this.mMLSDKOutputType = str;
                break;
            case 1003:
                this.mIntelligentURL = str;
                break;
        }
    }

    @Override // com.ss.bduploader.smartserver.SmartServiceInterface
    public int getIntelligentInput(JSONObject jSONObject, SmartInputData smartInputData) {
        Map<String, Object> mapLIZLLL = smartInputData.LIZLLL();
        try {
            if (JSONObjectProtectorUtils.getJSONObject(jSONObject, "optimized_info") != null) {
                if (JSONObjectProtectorUtils.getInt(jSONObject, "origin_speed_test") > 0) {
                    mapLIZLLL.put("origin_speed_test", Float.valueOf(parseIntelligentInputFloat(jSONObject, "origin_speed_test", 0)));
                    mapLIZLLL.put("init_rtt", Double.valueOf(parseIntelligentInputFloat(jSONObject, "init_rtt", 1) / 1000.0d));
                    mapLIZLLL.put("close_rtt", Double.valueOf(parseIntelligentInputFloat(jSONObject, "close_rtt", 1) / 1000.0d));
                    mapLIZLLL.put("mss", Float.valueOf(parseIntelligentInputFloat(jSONObject, "mss", 1)));
                    mapLIZLLL.put("inner_time", Double.valueOf(parseIntelligentInputFloat(jSONObject, "inner", 1) / 1000.0d));
                    mapLIZLLL.put("origin_time", Double.valueOf(parseIntelligentInputFloat(jSONObject, "origin", 1) / 1000.0d));
                    String intelligentInputString = parseIntelligentInputString(jSONObject, "apply_start", 0);
                    String intelligentInputString2 = parseIntelligentInputString(jSONObject, "apply_end", 0);
                    if (!intelligentInputString2.isEmpty() && !intelligentInputString.isEmpty()) {
                        float fLongValue = Long.valueOf(intelligentInputString2).longValue() - Long.valueOf(intelligentInputString).longValue();
                        if (fLongValue < 0.0f) {
                            return -1;
                        }
                        mapLIZLLL.put("apply_duration", Float.valueOf(fLongValue));
                        String intelligentInputString3 = parseIntelligentInputString(jSONObject, "node_type", 0);
                        intelligentInputString3.getClass();
                        if (!intelligentInputString3.equals("Origin")) {
                            if (!intelligentInputString3.equals("Edge")) {
                                mapLIZLLL.put("node_type", Float.valueOf(0.0f));
                                return 0;
                            }
                            mapLIZLLL.put("node_type", Float.valueOf(1.0f));
                            return 0;
                        }
                        mapLIZLLL.put("node_type", Float.valueOf(2.0f));
                        return 0;
                    }
                }
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.smartserver.SmartServiceWrapper", "getIntelligentInput", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    private float parseIntelligentInputFloat(JSONObject jSONObject, String str, int i) {
        double d;
        try {
            if (i == 1) {
                d = JSONObjectProtectorUtils.getDouble(JSONObjectProtectorUtils.getJSONObject(jSONObject, "optimized_info"), str);
            } else {
                d = JSONObjectProtectorUtils.getDouble(jSONObject, str);
            }
            return (float) d;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.smartserver.SmartServiceWrapper", "parseIntelligentInputFloat", "java/lang/Exception", ProfileManager.VERSION);
            return 0.0f;
        }
    }

    private String parseIntelligentInputString(JSONObject jSONObject, String str, int i) {
        try {
            if (i == 1) {
                return JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "optimized_info"), str);
            }
            return JSONObjectProtectorUtils.getString(jSONObject, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.smartserver.SmartServiceWrapper", "parseIntelligentInputString", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
