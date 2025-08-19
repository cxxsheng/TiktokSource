package com.tt.miniapp.component.awemeuser;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntityBuilder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AwemeUserModelBuilder {
    public AwemeUserModel data;
    public JSONObject jsonObject;

    public AwemeUserModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public AwemeUserModelBuilder(AwemeUserModel awemeUserModel) throws JSONException {
        this.data = awemeUserModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("x", awemeUserModel.x);
        this.jsonObject.put("y", awemeUserModel.y);
        this.jsonObject.put("width", awemeUserModel.width);
        this.jsonObject.put("height", awemeUserModel.height);
        this.jsonObject.put("padding", awemeUserModel.padding);
        this.jsonObject.put("fixedPosition", awemeUserModel.fixedPosition);
        this.jsonObject.put("fixed", awemeUserModel.fixed);
        this.jsonObject.put("hidden", awemeUserModel.hidden);
        this.jsonObject.put("componentId", awemeUserModel.componentId);
        this.jsonObject.put("uid", awemeUserModel.uid);
        this.jsonObject.put("secUid", awemeUserModel.secUid);
        this.jsonObject.put("openId", awemeUserModel.openId);
        this.jsonObject.put("position", new ComponentPositionEntityBuilder(awemeUserModel.position).jsonObject());
        this.jsonObject.put("expand", awemeUserModel.expand);
        this.jsonObject.put("awemeId", awemeUserModel.awemeId);
    }

    public AwemeUserModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        AwemeUserModel awemeUserModel = new AwemeUserModel();
        this.data = awemeUserModel;
        Class cls = Integer.TYPE;
        awemeUserModel.x = ((Integer) JsonFieldUtils.opt(jSONObject, true, "x", cls, Integer.valueOf(awemeUserModel.x), Constraints.DIMENSION_RX)).intValue();
        AwemeUserModel awemeUserModel2 = this.data;
        awemeUserModel2.y = ((Integer) JsonFieldUtils.opt(jSONObject, true, "y", cls, Integer.valueOf(awemeUserModel2.y), Constraints.DIMENSION_RX)).intValue();
        AwemeUserModel awemeUserModel3 = this.data;
        awemeUserModel3.width = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(awemeUserModel3.width), Constraints.DIMENSION_RX)).intValue();
        AwemeUserModel awemeUserModel4 = this.data;
        awemeUserModel4.height = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(awemeUserModel4.height), Constraints.DIMENSION_RX)).intValue();
        AwemeUserModel awemeUserModel5 = this.data;
        awemeUserModel5.padding = ((Integer) JsonFieldUtils.opt(jSONObject, true, "padding", cls, Integer.valueOf(awemeUserModel5.padding), Constraints.DIMENSION_RX)).intValue();
        AwemeUserModel awemeUserModel6 = this.data;
        Class cls2 = Boolean.TYPE;
        awemeUserModel6.fixedPosition = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixedPosition", cls2, Boolean.valueOf(awemeUserModel6.fixedPosition), new JsonFieldConstraint[0])).booleanValue();
        AwemeUserModel awemeUserModel7 = this.data;
        awemeUserModel7.fixed = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixed", cls2, Boolean.valueOf(awemeUserModel7.fixed), new JsonFieldConstraint[0])).booleanValue();
        AwemeUserModel awemeUserModel8 = this.data;
        awemeUserModel8.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", cls2, Boolean.valueOf(awemeUserModel8.hidden), new JsonFieldConstraint[0])).booleanValue();
        AwemeUserModel awemeUserModel9 = this.data;
        awemeUserModel9.componentId = (String) JsonFieldUtils.opt(jSONObject, true, "componentId", String.class, awemeUserModel9.componentId, new JsonFieldConstraint[0]);
        AwemeUserModel awemeUserModel10 = this.data;
        awemeUserModel10.uid = (String) JsonFieldUtils.opt(jSONObject, true, "uid", String.class, awemeUserModel10.uid, new JsonFieldConstraint[0]);
        AwemeUserModel awemeUserModel11 = this.data;
        awemeUserModel11.secUid = (String) JsonFieldUtils.opt(jSONObject, true, "secUid", String.class, awemeUserModel11.secUid, new JsonFieldConstraint[0]);
        AwemeUserModel awemeUserModel12 = this.data;
        awemeUserModel12.openId = (String) JsonFieldUtils.opt(jSONObject, true, "openId", String.class, awemeUserModel12.openId, new JsonFieldConstraint[0]);
        this.data.position = new ComponentPositionEntityBuilder(jSONObject.optJSONObject("position")).data();
        AwemeUserModel awemeUserModel13 = this.data;
        awemeUserModel13.expand = (String) JsonFieldUtils.opt(jSONObject, true, "expand", String.class, awemeUserModel13.expand, new JsonFieldConstraint[0]);
        AwemeUserModel awemeUserModel14 = this.data;
        awemeUserModel14.awemeId = (String) JsonFieldUtils.opt(jSONObject, true, "awemeId", String.class, awemeUserModel14.awemeId, new JsonFieldConstraint[0]);
        this.data.hasX = JsonFieldUtils.has(jSONObject, true, "x");
        this.data.hasY = JsonFieldUtils.has(jSONObject, true, "y");
        this.data.hasWidth = JsonFieldUtils.has(jSONObject, true, "width");
        this.data.hasHeight = JsonFieldUtils.has(jSONObject, true, "height");
        this.data.hasPadding = JsonFieldUtils.has(jSONObject, true, "padding");
        this.data.hasFixedPosition = JsonFieldUtils.has(jSONObject, true, "fixedPosition");
        this.data.hasFixed = JsonFieldUtils.has(jSONObject, true, "fixed");
        this.data.hasHidden = JsonFieldUtils.has(jSONObject, true, "hidden");
        this.data.hasPosition = JsonFieldUtils.has(jSONObject, true, "position");
    }
}
