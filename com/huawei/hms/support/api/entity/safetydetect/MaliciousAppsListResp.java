package com.huawei.hms.support.api.entity.safetydetect;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.huawei.hms.support.api.entity.safetydetect.base.BaseResp;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MaliciousAppsListResp extends BaseResp {
    public ArrayList<MaliciousAppsData> maliciousAppsList = new ArrayList<>();

    public MaliciousAppsListResp(String str) {
        JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("harmfulAppsList");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            this.maliciousAppsList.add(new MaliciousAppsData(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i)));
        }
    }

    public ArrayList<MaliciousAppsData> getMaliciousAppsList() {
        return this.maliciousAppsList;
    }

    public void setMaliciousAppsList(ArrayList<MaliciousAppsData> arrayList) {
        this.maliciousAppsList = arrayList;
    }
}
