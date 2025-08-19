package com.ss.edgeai.utils;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class EventParams {
    public JSONObject jsonObject;
    public Map<String, String> map;

    public EventParams(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
    }

    public EventParams(Map<String, String> map) {
        this.map = map;
    }

    public Object opt(String str) {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject != null) {
            return jSONObject.opt(str);
        }
        Map<String, String> map = this.map;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public String optString(String str) {
        String str2;
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject != null) {
            return jSONObject.optString(str);
        }
        Map<String, String> map = this.map;
        if (map == null || (str2 = map.get(str)) == null) {
            return "";
        }
        return str2;
    }
}
