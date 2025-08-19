package com.tt.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ComponentSignatureEntityBuilder {
    public ComponentSignatureEntity data;
    public JSONObject jsonObject;

    public ComponentSignatureEntity data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public ComponentSignatureEntityBuilder(ComponentSignatureEntity componentSignatureEntity) throws JSONException {
        this.data = componentSignatureEntity;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put(MiPushMessage.KEY_CONTENT, componentSignatureEntity.content);
        this.jsonObject.put("enable", componentSignatureEntity.enable);
        this.jsonObject.put("color", componentSignatureEntity.color);
        this.jsonObject.put("position", componentSignatureEntity.position);
    }

    public ComponentSignatureEntityBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        ComponentSignatureEntity componentSignatureEntity = new ComponentSignatureEntity();
        this.data = componentSignatureEntity;
        componentSignatureEntity.content = (String) JsonFieldUtils.opt(jSONObject, true, MiPushMessage.KEY_CONTENT, String.class, componentSignatureEntity.content, new JsonFieldConstraint[0]);
        ComponentSignatureEntity componentSignatureEntity2 = this.data;
        componentSignatureEntity2.enable = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enable", Boolean.TYPE, Boolean.valueOf(componentSignatureEntity2.enable), new JsonFieldConstraint[0])).booleanValue();
        ComponentSignatureEntity componentSignatureEntity3 = this.data;
        componentSignatureEntity3.color = (String) JsonFieldUtils.opt(jSONObject, true, "color", String.class, componentSignatureEntity3.color, new JsonFieldConstraint[0]);
        ComponentSignatureEntity componentSignatureEntity4 = this.data;
        componentSignatureEntity4.position = ((Integer) JsonFieldUtils.opt(jSONObject, true, "position", Integer.TYPE, Integer.valueOf(componentSignatureEntity4.position), new JsonFieldConstraint[0])).intValue();
    }
}
