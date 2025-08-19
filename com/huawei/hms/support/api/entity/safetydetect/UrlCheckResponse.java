package com.huawei.hms.support.api.entity.safetydetect;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UrlCheckResponse {
    public List<UrlCheckThreat> urlCheckThreats;

    public UrlCheckResponse(String str) {
        JSONObject jSONObject = new JSONObject(str);
        this.urlCheckThreats = new ArrayList();
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(jSONObject, "rtdResults"), "threatType");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.urlCheckThreats.add(new UrlCheckThreat(JSONArrayProtectorUtils.getInt(jSONArray, i)));
        }
    }

    public List<UrlCheckThreat> getUrlCheckResponse() {
        return this.urlCheckThreats;
    }
}
