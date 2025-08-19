package com.huawei.hms.support.api.entity.safetydetect;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UserDetectResponse {
    public String responseToken;

    public UserDetectResponse(String str) {
        this.responseToken = JSONObjectProtectorUtils.getString(new JSONObject(str), "responseToken");
    }

    public String getResponseToken() {
        return this.responseToken;
    }
}
