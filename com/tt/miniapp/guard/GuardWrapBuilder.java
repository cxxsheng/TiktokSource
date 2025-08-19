package com.tt.miniapp.guard;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class GuardWrapBuilder {
    public GuardWrap data;
    public JSONObject jsonObject;

    public GuardWrap data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public GuardWrapBuilder(GuardWrap guardWrap) throws JSONException {
        this.data = guardWrap;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("callBackCounts", guardWrap.callBackCounts);
    }

    public GuardWrapBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        GuardWrap guardWrap = new GuardWrap();
        this.data = guardWrap;
        guardWrap.callBackCounts = ((Integer) JsonFieldUtils.opt(jSONObject, true, "callBackCounts", Integer.TYPE, Integer.valueOf(guardWrap.callBackCounts), new JsonFieldConstraint[0])).intValue();
    }
}
