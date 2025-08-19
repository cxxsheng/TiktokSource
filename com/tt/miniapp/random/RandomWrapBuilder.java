package com.tt.miniapp.random;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class RandomWrapBuilder {
    public RandomWrap data;
    public JSONObject jsonObject;

    public RandomWrap data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public RandomWrapBuilder(RandomWrap randomWrap) throws JSONException {
        this.data = randomWrap;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("length", randomWrap.length);
    }

    public RandomWrapBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        RandomWrap randomWrap = new RandomWrap();
        this.data = randomWrap;
        randomWrap.length = ((Integer) JsonFieldUtils.opt(jSONObject, true, "length", Integer.TYPE, Integer.valueOf(randomWrap.length), new JsonFieldConstraint[0])).intValue();
    }
}
