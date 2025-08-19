package com.bytedance.vcloud.strategy;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SmartServiceWrapper {
    public SmartService mSmartServiceInstance;

    public void preloadEnv() {
        SmartService smartService = this.mSmartServiceInstance;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public float getLastResult() {
        SmartOutputData smartOutputDataLJII;
        SmartService smartService = this.mSmartServiceInstance;
        if (smartService != null && smartService.LJI() && (smartOutputDataLJII = this.mSmartServiceInstance.LJII()) != null && smartOutputDataLJII.success() && smartOutputDataLJII.getValue() != null) {
            return smartOutputDataLJII.getValue().floatValue();
        }
        return -1.0f;
    }

    public float[] jsonArray2FloatArray(JSONArray jSONArray) {
        float[] fArr = new float[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            fArr[i] = (float) jSONArray.optDouble(i, 0.0d);
        }
        return fArr;
    }

    public Boolean configServer(String str) {
        SmartService smartServiceLIZIZ = SmartServiceManager.LIZJ().LIZIZ("vod_smart_speed");
        this.mSmartServiceInstance = smartServiceLIZIZ;
        if (smartServiceLIZIZ != null) {
            SmartServiceConfig smartServiceConfig = new SmartServiceConfig("vod_smart_speed");
            Map<String, Object> mapLIZ = smartServiceConfig.LIZ();
            mapLIZ.put("engineType", "mlsdk");
            mapLIZ.put("outputType", "regression");
            mapLIZ.put("packageUrl", str);
            this.mSmartServiceInstance.LJFF(smartServiceConfig);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public float predictSmartSlice(JSONObject jSONObject) {
        SmartService smartService;
        SmartOutputData smartOutputDataRunSync;
        SmartInputData smartInputData = new SmartInputData();
        if (-1 == getIntelligentInput(jSONObject, smartInputData) || (smartService = this.mSmartServiceInstance) == null || (smartOutputDataRunSync = smartService.runSync(smartInputData)) == null || !smartOutputDataRunSync.success() || smartOutputDataRunSync.getValue() == null) {
            return -1.0f;
        }
        return smartOutputDataRunSync.getValue().floatValue();
    }

    public float parseIntelligentInputFromJson(JSONObject jSONObject, String str) {
        try {
            return (float) JSONObjectProtectorUtils.getDouble(jSONObject, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.str.SmartServiceWrapper", "parseIntelligentInputFromJson", "org/json/JSONException", ProfileManager.VERSION);
            return 0.0f;
        }
    }

    public int getIntelligentInput(JSONObject jSONObject, SmartInputData smartInputData) throws JSONException {
        Map<String, Object> mapLIZLLL = smartInputData.LIZLLL();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if ((obj instanceof JSONArray) && ((JSONArray) obj).length() > 0) {
                    mapLIZLLL.put(next, jsonArray2FloatArray((JSONArray) obj));
                } else {
                    mapLIZLLL.put(next, obj);
                }
            }
            return 0;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.str.SmartServiceWrapper", "getIntelligentInput", "org/json/JSONException", ProfileManager.VERSION);
            return -1;
        }
    }
}
