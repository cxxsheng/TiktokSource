package com.hihonor.mcs.system.diagnosis.core.performance;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ActivityStartTimeoutMetric extends BasePerformanceMetric {
    public static final long serialVersionUID = 9017481057796481895L;
    public String diagInfo;

    @Override // com.hihonor.mcs.system.diagnosis.core.performance.BasePerformanceMetric
    public String getDiagInfo() {
        return this.diagInfo;
    }

    public void setDiagInfo(JSONObject jSONObject) {
        this.diagInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // com.hihonor.mcs.system.diagnosis.core.performance.BasePerformanceMetric
    public String toString() {
        StringBuilder sbA = a.a("ActivityStartTimeoutMetric{");
        sbA.append(super.toString());
        sbA.append(", diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
