package com.bytedance.ies.ugc.classroom_host_impl.platform;

import com.bytedance.apm.ApmAgent;
import com.bytedance.classroom.hostapi.platform.IHostMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ClassroomHostMonitor implements IHostMonitor {
    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor
    public void monitorCommonLog(String str, JSONObject jSONObject) {
        ApmAgent.monitorCommonLog(str, jSONObject);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        if (r3.length() == 0) goto L8;
     */
    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ensureNotReachHere(java.lang.Throwable r2, java.lang.String r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L18
            if (r3 == 0) goto L10
            int r0 = r3.length()
            if (r0 != 0) goto L14
            int r0 = r3.length()
            if (r0 != 0) goto L24
        L10:
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2)
            return
        L14:
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2, r3)
            return
        L18:
            if (r3 == 0) goto L24
            int r0 = r3.length()
            if (r0 == 0) goto L24
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r3)
            return
        L24:
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostMonitor.ensureNotReachHere(java.lang.Throwable, java.lang.String):void");
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor
    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor
    public void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        ApmAgent.monitorStatusAndEvent(str, i, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor
    public void monitorApiError(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        ApmAgent.monitorApiError(j, j2, str, str2, str3, i, jSONObject);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor
    public void monitorSLA(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        ApmAgent.monitorSLA(j, j2, str, str2, str3, i, jSONObject);
    }
}
