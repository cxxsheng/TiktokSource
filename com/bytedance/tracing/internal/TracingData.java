package com.bytedance.tracing.internal;

import X.C1284130jPc;
import X.C1285970jSa;
import com.bytedance.apm.data.ITypeData;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class TracingData implements ITypeData {
    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZ() {
        return "tracing";
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final String LIZLLL() {
        return null;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final JSONObject packLog() {
        return null;
    }

    @Override // com.bytedance.apm.data.ITypeData
    public final boolean LIZJ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if ("app_launch_trace".equals(null)) {
            return C1285970jSa.LIZ("start_trace");
        }
        C1284130jPc c1284130jPcLIZ = C1284130jPc.LIZ();
        if (!c1284130jPcLIZ.b || (jSONObject2 = c1284130jPcLIZ.c) == null || jSONObject2.optDouble(null, -1.0d) <= 0.0d || ((byte) 1) == 0) {
            return false;
        }
        return true;
    }
}
