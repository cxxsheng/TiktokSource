package com.bytedance.apm.impl;

import X.C1285280jRT;
import X.C1285320jRX;
import android.content.Context;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.services.apm.api.EventConfig;
import com.bytedance.services.apm.api.IApmAgent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmAgentServiceImpl implements IApmAgent {
    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorEvent(EventConfig eventConfig) {
        C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
        c1285320jRXLIZ.LIZ = eventConfig.getServiceName();
        c1285320jRXLIZ.LIZIZ = eventConfig.getStatus();
        c1285320jRXLIZ.LIZJ = eventConfig.getCategory();
        c1285320jRXLIZ.LIZLLL = eventConfig.getMetric();
        c1285320jRXLIZ.LJ = eventConfig.getExtraLog();
        c1285320jRXLIZ.LJFF = eventConfig.isUploadImmediate();
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorCommonLog(String str, JSONObject jSONObject) {
        ApmAgent.monitorCommonLog(str, jSONObject);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorExceptionLog(String str, JSONObject jSONObject) throws JSONException {
        ApmAgent.monitorExceptionLog(str, jSONObject);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorLog(String str, JSONObject jSONObject) {
        ApmAgent.monitorCommonLog(str, jSONObject);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        ApmAgent.monitorDuration(str, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorStatusRate(String str, int i, JSONObject jSONObject) throws JSONException {
        ApmAgent.monitorStatusRate(str, i, jSONObject);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        ApmAgent.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    @Override // com.bytedance.services.apm.api.IApmAgent
    public void reportLegacyMonitorLog(Context context, long j, long j2, boolean z) {
        ApmAgent.reportLegacyMonitorLog(ApmContext.getContext(), j, j2, z);
    }
}
