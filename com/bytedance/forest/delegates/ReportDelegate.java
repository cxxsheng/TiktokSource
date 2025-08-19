package com.bytedance.forest.delegates;

import com.bytedance.forest.model.Response;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class ReportDelegate {
    @Deprecated(message = "use customReport with response instead")
    public void customReport(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
    }

    public void onReportResult(String str, Map<String, ? extends Map<String, ? extends Object>> map, Map<String, ? extends Object> map2, Response response) {
    }

    public void customReport(Response response, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        customReport(str, str2, str3, str4, jSONObject, jSONObject2, jSONObject3, i);
    }
}
