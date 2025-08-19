package com.bytedance.apm.data.type;

import X.C1285970jSa;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CommonLogData implements ITypeData {
    public final String LIZ;
    public final JSONObject LIZIZ;

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return "common_log";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() throws JSONException {
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null) {
            try {
                jSONObject.put("log_type", this.LIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.CommonLogData", "packLog", "org/json/JSONException", ProfileManager.VERSION);
            }
            return this.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        return C1285970jSa.LIZ.getLogTypeSwitch(this.LIZ);
    }

    public CommonLogData(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
