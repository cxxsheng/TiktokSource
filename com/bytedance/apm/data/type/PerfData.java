package com.bytedance.apm.data.type;

import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PerfData implements ITypeData {
    public final String LIZ;
    public final boolean LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public JSONObject extraValues;
    public String serviceName;

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return "performance_monitor";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return true;
    }

    public PerfData() {
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return this.serviceName;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() throws JSONException {
        try {
            if (this.LJ == null) {
                this.LJ = new JSONObject();
            }
            this.LJ.put("log_type", "performance_monitor");
            this.LJ.put("service", this.serviceName);
            if (!JsonUtils.isEmpty(this.extraValues)) {
                this.LJ.put("extra_values", this.extraValues);
            }
            if (TextUtils.equals("start", this.serviceName) && TextUtils.equals("from", this.LJ.optString("monitor-plugin"))) {
                if (this.LIZJ == null) {
                    this.LIZJ = new JSONObject();
                }
                this.LIZJ.put("start_mode", ApmContext.getLaunchMode());
            }
            if (!JsonUtils.isEmpty(this.LIZJ)) {
                this.LJ.put("extra_status", this.LIZJ);
            }
            if (!JsonUtils.isEmpty(this.LIZLLL)) {
                this.LJ.put("filters", this.LIZLLL);
            }
            return this.LJ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.PerfData", "packLog", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public PerfData(JSONObject jSONObject) {
        this("thread", "", null, null, jSONObject, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    @Override // com.bytedance.apm.data.ITypeData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(org.json.JSONObject r4) {
        /*
            r3 = this;
            java.lang.String r1 = "fps"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            r2 = 0
            if (r0 != 0) goto Lb8
            java.lang.String r1 = "fps_drop"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb8
            java.lang.String r1 = "temperature"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2d
            java.lang.String r0 = r3.serviceName
            boolean r1 = X.C1285970jSa.LIZJ(r0)
        L25:
            boolean r0 = r3.LIZIZ
            if (r0 != 0) goto L2b
            if (r1 == 0) goto L2c
        L2b:
            r2 = 1
        L2c:
            return r2
        L2d:
            java.lang.String r1 = "battery"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb5
            java.lang.String r1 = "start"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L55
            java.lang.String r0 = r3.serviceName
            boolean r0 = X.C1285970jSa.LIZ(r0)
            if (r0 != 0) goto Lb5
            java.lang.String r1 = r3.LIZ
            X.0jSb r0 = X.C1285970jSa.LIZ
            boolean r0 = r0.LIZJ(r1)
            if (r0 != 0) goto Lb5
            r1 = 0
            goto L25
        L55:
            java.lang.String r1 = "start_trace"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L8a
            if (r4 == 0) goto L83
            java.lang.String r0 = "enable_perf_data_collect"
            boolean r0 = X.C1285970jSa.LIZJ(r0)
            if (r0 != 0) goto L6e
            java.lang.String r0 = "perf_data"
            r4.remove(r0)
        L6e:
            java.lang.String r0 = r3.serviceName
            boolean r0 = X.C1285970jSa.LIZ(r0)
            if (r0 != 0) goto L83
            java.lang.String r0 = "trace"
            org.json.JSONObject r1 = r4.optJSONObject(r0)
            if (r1 == 0) goto L83
            java.lang.String r0 = "spans"
            r1.remove(r0)
        L83:
            java.lang.String r0 = r3.serviceName
            boolean r1 = X.C1285970jSa.LIZ(r0)
            goto L25
        L8a:
            java.lang.String r1 = "traffic"
            java.lang.String r0 = r3.serviceName
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lad
            if (r4 == 0) goto La5
            java.lang.String r0 = "exception"
            boolean r0 = r4.optBoolean(r0, r2)
            if (r0 == 0) goto La5
            java.lang.String r0 = "enable_exception_upload"
            boolean r1 = X.C1285970jSa.LIZJ(r0)
            goto L25
        La5:
            java.lang.String r0 = r3.serviceName
            boolean r1 = X.C1285970jSa.LIZ(r0)
            goto L25
        Lad:
            java.lang.String r0 = r3.serviceName
            boolean r1 = X.C1285970jSa.LIZ(r0)
            goto L25
        Lb5:
            r1 = 1
            goto L25
        Lb8:
            java.lang.String r1 = r3.serviceName
            java.lang.String r0 = r3.LIZ
            boolean r1 = X.C1285970jSa.LIZIZ(r1, r0)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm.data.type.PerfData.LIZJ(org.json.JSONObject):boolean");
    }

    public PerfData(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this(str, str2, jSONObject, jSONObject2, jSONObject3, 0);
    }

    public PerfData(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        this.serviceName = str;
        this.LIZ = str2;
        this.LIZIZ = false;
        this.extraValues = jSONObject;
        this.LIZJ = jSONObject2;
        this.LJ = jSONObject3;
    }
}
