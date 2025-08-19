package com.tt.miniapp.component.nativeview.livepreview.delegate;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class PositionBuilder {
    public Position data;
    public JSONObject jsonObject;

    public Position data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public PositionBuilder(Position position) throws JSONException {
        this.data = position;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("left", position.left);
        this.jsonObject.put("top", position.top);
        this.jsonObject.put("width", position.width);
        this.jsonObject.put("height", position.height);
    }

    public PositionBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        Position position = new Position();
        this.data = position;
        Class cls = Integer.TYPE;
        position.left = ((Integer) JsonFieldUtils.opt(jSONObject, true, "left", cls, Integer.valueOf(position.left), new JsonFieldConstraint[0])).intValue();
        Position position2 = this.data;
        position2.top = ((Integer) JsonFieldUtils.opt(jSONObject, true, "top", cls, Integer.valueOf(position2.top), new JsonFieldConstraint[0])).intValue();
        Position position3 = this.data;
        position3.width = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(position3.width), new JsonFieldConstraint[0])).intValue();
        Position position4 = this.data;
        position4.height = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(position4.height), new JsonFieldConstraint[0])).intValue();
    }
}
