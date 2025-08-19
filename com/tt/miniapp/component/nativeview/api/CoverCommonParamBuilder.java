package com.tt.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class CoverCommonParamBuilder {
    public CoverCommonParam data;
    public JSONObject jsonObject;

    public CoverCommonParam data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public CoverCommonParamBuilder(CoverCommonParam coverCommonParam) throws JSONException {
        this.data = coverCommonParam;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("hidden", coverCommonParam.hidden);
        this.jsonObject.put("fixed", coverCommonParam.fixed);
        this.jsonObject.put("zIndex", coverCommonParam.zIndex);
    }

    public CoverCommonParamBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        CoverCommonParam coverCommonParam = new CoverCommonParam();
        this.data = coverCommonParam;
        Class cls = Boolean.TYPE;
        coverCommonParam.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", cls, Boolean.valueOf(coverCommonParam.hidden), new JsonFieldConstraint[0])).booleanValue();
        CoverCommonParam coverCommonParam2 = this.data;
        coverCommonParam2.fixed = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixed", cls, Boolean.valueOf(coverCommonParam2.fixed), new JsonFieldConstraint[0])).booleanValue();
        CoverCommonParam coverCommonParam3 = this.data;
        coverCommonParam3.zIndex = ((Integer) JsonFieldUtils.opt(jSONObject, true, "zIndex", Integer.TYPE, Integer.valueOf(coverCommonParam3.zIndex), new JsonFieldConstraint[0])).intValue();
        this.data.hasHidden = JsonFieldUtils.has(jSONObject, true, "hidden");
        this.data.hasFixed = JsonFieldUtils.has(jSONObject, true, "fixed");
        this.data.hasZIndex = JsonFieldUtils.has(jSONObject, true, "zIndex");
    }
}
