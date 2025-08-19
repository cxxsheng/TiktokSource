package com.hihonor.mcs.system.diagnosis.core.stability;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class TombstoneMetric extends BaseFaultMetric {
    public static final long serialVersionUID = 531743845553882655L;
    public String diagInfo;

    @Override // com.hihonor.mcs.system.diagnosis.core.stability.BaseFaultMetric
    public String getDiagInfo() {
        return this.diagInfo;
    }

    public void setDiagInfo(JSONObject jSONObject) {
        this.diagInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // com.hihonor.mcs.system.diagnosis.core.stability.BaseFaultMetric
    public String toString() {
        StringBuilder sbA = a.a("TombstoneMetric{");
        sbA.append(super.toString());
        sbA.append(", diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
