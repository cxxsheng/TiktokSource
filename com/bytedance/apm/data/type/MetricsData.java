package com.bytedance.apm.data.type;

import X.C1285970jSa;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MetricsData implements ITypeData {
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return "timer";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return "timer";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.LIZ);
            jSONObject.put("key", this.LIZIZ);
            jSONObject.put("value", this.LIZJ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.MetricsData", "packLog", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        return C1285970jSa.LIZ.LIZJ(this.LIZ);
    }

    public MetricsData(String str, String str2, float f) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
    }
}
