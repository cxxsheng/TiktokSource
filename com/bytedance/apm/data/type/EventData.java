package com.bytedance.apm.data.type;

import X.C1285970jSa;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class EventData implements ITypeData {
    public final int LIZ;
    public final JSONObject LIZIZ;
    public JSONObject LIZJ;
    public JSONObject metric;
    public String serviceName;
    public JSONObject value;

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return "service_monitor";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return "service_monitor";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public JSONObject packLog() throws JSONException {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        try {
            this.LIZJ.put("log_type", "service_monitor");
            this.LIZJ.put("service", this.serviceName);
            this.LIZJ.put("status", this.LIZ);
            JSONObject jSONObject = this.value;
            if (jSONObject != null) {
                this.LIZJ.put("value", jSONObject);
            }
            JSONObject jSONObject2 = this.LIZIZ;
            if (jSONObject2 != null) {
                this.LIZJ.put("category", jSONObject2);
            }
            JSONObject jSONObject3 = this.metric;
            if (jSONObject3 != null) {
                this.LIZJ.put("metric", jSONObject3);
            }
            return this.LIZJ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.EventData", "packLog", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        return C1285970jSa.LIZLLL(this.serviceName);
    }

    public EventData(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.serviceName = str;
        this.LIZ = i;
        this.value = null;
        this.LIZIZ = jSONObject;
        this.metric = jSONObject2;
        this.LIZJ = jSONObject3;
    }

    public EventData(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.serviceName = str;
        this.LIZ = i;
        this.value = jSONObject;
        this.LIZIZ = jSONObject2;
        this.metric = jSONObject3;
        this.LIZJ = jSONObject4;
    }
}
