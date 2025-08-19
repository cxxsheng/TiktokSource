package com.bytedance.apm.data.type;

import X.C1285970jSa;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class UIActionData implements ITypeData {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public JSONObject LIZLLL;

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return "ui_action";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return "ui_action";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() throws JSONException {
        try {
            if (this.LIZLLL == null) {
                this.LIZLLL = new JSONObject();
            }
            this.LIZLLL.put("log_type", "ui_action");
            this.LIZLLL.put("action", this.LIZ);
            this.LIZLLL.put("page", this.LIZIZ);
            this.LIZLLL.put("context", this.LIZJ);
            return this.LIZLLL;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.UIActionData", "packLog", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        return C1285970jSa.LIZ("ui");
    }

    public UIActionData(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
    }
}
