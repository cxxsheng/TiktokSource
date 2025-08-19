package com.bytedance.bdp.serviceapi.hostimpl.ad.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdSiteOpenModel {
    public AdSiteDxppModel dxppModel;
    public JSONObject originalJson;
    public String schema;
    public String type;

    public JSONObject getDataJson() {
        JSONObject jSONObject = this.originalJson;
        if (jSONObject != null) {
            return jSONObject.optJSONObject("data");
        }
        AdSiteDxppModel adSiteDxppModel = this.dxppModel;
        if (adSiteDxppModel != null) {
            return adSiteDxppModel.toJson();
        }
        return null;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.originalJson;
            if (jSONObject2 != null) {
                jSONObject.put("__original_json__", jSONObject2);
            }
            jSONObject.put("type", this.type);
            jSONObject.put("schema", this.schema);
            AdSiteDxppModel adSiteDxppModel = this.dxppModel;
            if (adSiteDxppModel != null) {
                jSONObject.put("data", adSiteDxppModel.toJson());
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ad.ent1.ads14", "tj", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static AdSiteOpenModel fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        AdSiteOpenModel adSiteOpenModel = new AdSiteOpenModel();
        if (jSONObject.has("__original_json__")) {
            adSiteOpenModel.originalJson = jSONObject.optJSONObject("__original_json__");
        } else {
            adSiteOpenModel.originalJson = jSONObject;
        }
        adSiteOpenModel.type = jSONObject.optString("type");
        adSiteOpenModel.schema = jSONObject.optString("schema");
        adSiteOpenModel.dxppModel = AdSiteDxppModel.fromJson(jSONObject.optJSONObject("data"));
        return adSiteOpenModel;
    }

    public static ParamCheckModel checkParams(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ParamCheckModel("type", String.class, false));
        arrayList.add(new ParamCheckModel("schema", String.class, false));
        arrayList.add(new ParamCheckModel("data", JSONObject.class, true));
        ParamCheckModel paramCheckModelCheckParams = ParamCheckModel.checkParams(jSONObject, arrayList);
        if (paramCheckModelCheckParams != null) {
            return paramCheckModelCheckParams;
        }
        ParamCheckModel paramCheckModelCheckParams2 = AdSiteDxppModel.checkParams(jSONObject.optJSONObject("data"), false);
        if (paramCheckModelCheckParams2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data.");
            sb.append(paramCheckModelCheckParams2.name);
            return new ParamCheckModel(StringBuilderCache.release(sb), paramCheckModelCheckParams2.type, paramCheckModelCheckParams2.required);
        }
        return null;
    }
}
