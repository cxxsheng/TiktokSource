package com.bytedance.apm.data.type;

import X.C1285970jSa;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.ITypeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ExceptionLogData implements ITypeData {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public boolean LIZJ;
    public final long LIZLLL;

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExceptionLogData{eventType='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", logJson=");
        sb.append(this.LIZIZ);
        sb.append(", forceSampled=");
        sb.append(this.LIZJ);
        sb.append(", time=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() throws JSONException {
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null) {
            try {
                jSONObject.put("timestamp", this.LIZLLL);
                this.LIZIZ.put("crash_time", this.LIZLLL);
                this.LIZIZ.put("is_main_process", ApmContext.isMainProcess());
                this.LIZIZ.put("process_name", ApmContext.getCurrentProcessName());
                this.LIZIZ.put("log_type", this.LIZ);
                if (ApmContext.getAppLaunchStartTimestamp() <= ApmContext.getStartId() && ApmContext.getAppLaunchStartTimestamp() != 0) {
                    this.LIZIZ.put("app_launch_start_time", ApmContext.getAppLaunchStartTimestamp());
                } else {
                    this.LIZIZ.put("app_launch_start_time", ApmContext.getStartId());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.dat.typ.ExceptionLogData", "packLog", "org/json/JSONException", ProfileManager.VERSION);
            }
            return this.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        if (!this.LIZJ && !C1285970jSa.LIZJ(this.LIZ)) {
            return false;
        }
        return true;
    }

    public ExceptionLogData(String str, JSONObject jSONObject) {
        this(str, jSONObject, System.currentTimeMillis());
    }

    public ExceptionLogData(String str, JSONObject jSONObject, long j) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZLLL = j;
    }
}
