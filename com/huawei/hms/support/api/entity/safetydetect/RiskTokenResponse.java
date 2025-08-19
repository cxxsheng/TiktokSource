package com.huawei.hms.support.api.entity.safetydetect;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RiskTokenResponse {
    public String riskToken;

    public RiskTokenResponse(String str) {
        this.riskToken = JSONObjectProtectorUtils.getString(new JSONObject(str), "riskToken");
    }

    public String getRiskToken() {
        return this.riskToken;
    }
}
