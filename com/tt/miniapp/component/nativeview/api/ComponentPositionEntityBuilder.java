package com.tt.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ComponentPositionEntityBuilder {
    public ComponentPositionEntity data;
    public JSONObject jsonObject;

    public ComponentPositionEntity data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public ComponentPositionEntityBuilder(ComponentPositionEntity componentPositionEntity) throws JSONException {
        this.data = componentPositionEntity;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("top", componentPositionEntity.top);
        this.jsonObject.put("left", componentPositionEntity.left);
        this.jsonObject.put("width", componentPositionEntity.width);
        this.jsonObject.put("height", componentPositionEntity.height);
    }

    public ComponentPositionEntityBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        ComponentPositionEntity componentPositionEntity = new ComponentPositionEntity();
        this.data = componentPositionEntity;
        Class cls = Integer.TYPE;
        componentPositionEntity.top = ((Integer) JsonFieldUtils.opt(jSONObject, true, "top", cls, Integer.valueOf(componentPositionEntity.top), Constraints.DIMENSION_RX)).intValue();
        ComponentPositionEntity componentPositionEntity2 = this.data;
        componentPositionEntity2.left = ((Integer) JsonFieldUtils.opt(jSONObject, true, "left", cls, Integer.valueOf(componentPositionEntity2.left), Constraints.DIMENSION_RX)).intValue();
        ComponentPositionEntity componentPositionEntity3 = this.data;
        componentPositionEntity3.width = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(componentPositionEntity3.width), Constraints.DIMENSION_RX)).intValue();
        ComponentPositionEntity componentPositionEntity4 = this.data;
        componentPositionEntity4.height = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(componentPositionEntity4.height), Constraints.DIMENSION_RX)).intValue();
    }
}
