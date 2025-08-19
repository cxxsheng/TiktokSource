package com.hihonor.mcs.system.diagnosis.core.stability;

import com.GlobalProxyLancet;
import com.hihonor.mcs.system.diagnosis.core.a;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class CrashMetirc extends BaseFaultMetric {
    public static final long serialVersionUID = -4077277468513803419L;
    public String diagInfo;
    public String lifeTime;

    @Override // com.hihonor.mcs.system.diagnosis.core.stability.BaseFaultMetric
    public String getDiagInfo() {
        return this.diagInfo;
    }

    public String getLifeTime() {
        return this.lifeTime;
    }

    public void setDiagInfo(JSONObject jSONObject) {
        this.diagInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void setLifeTime(String str) {
        this.lifeTime = str;
    }

    @Override // com.hihonor.mcs.system.diagnosis.core.stability.BaseFaultMetric
    public String toString() {
        StringBuilder sbA = a.a("CrashMetirc{");
        sbA.append(super.toString());
        sbA.append(", diagInfo='");
        sbA.append(this.diagInfo);
        sbA.append('\'');
        sbA.append(", lifeTime='");
        sbA.append(this.lifeTime);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
