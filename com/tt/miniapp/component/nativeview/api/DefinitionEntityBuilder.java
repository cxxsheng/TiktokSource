package com.tt.miniapp.component.nativeview.api;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class DefinitionEntityBuilder {
    public DefinitionEntity data;
    public JSONObject jsonObject;

    public DefinitionEntity data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public DefinitionEntityBuilder(DefinitionEntity definitionEntity) throws JSONException {
        this.data = definitionEntity;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("list", definitionEntity.list);
        this.jsonObject.put("defaultDefinition", definitionEntity.defaultDefinition);
        this.jsonObject.put("adaptiveBitrate", definitionEntity.adaptiveBitrate);
        this.jsonObject.put("format", definitionEntity.format);
        this.jsonObject.put("duration", definitionEntity.duration);
    }

    public DefinitionEntityBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        DefinitionEntity definitionEntity = new DefinitionEntity();
        this.data = definitionEntity;
        definitionEntity.list = (JSONArray) JsonFieldUtils.opt(jSONObject, true, "list", JSONArray.class, definitionEntity.list, new JsonFieldConstraint[0]);
        DefinitionEntity definitionEntity2 = this.data;
        definitionEntity2.defaultDefinition = (String) JsonFieldUtils.opt(jSONObject, true, "defaultDefinition", String.class, definitionEntity2.defaultDefinition, new JsonFieldConstraint[0]);
        DefinitionEntity definitionEntity3 = this.data;
        definitionEntity3.adaptiveBitrate = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "adaptiveBitrate", Boolean.TYPE, Boolean.valueOf(definitionEntity3.adaptiveBitrate), new JsonFieldConstraint[0])).booleanValue();
        DefinitionEntity definitionEntity4 = this.data;
        definitionEntity4.format = (String) JsonFieldUtils.opt(jSONObject, true, "format", String.class, definitionEntity4.format, new JsonFieldConstraint[0]);
        DefinitionEntity definitionEntity5 = this.data;
        definitionEntity5.duration = ((Long) JsonFieldUtils.opt(jSONObject, true, "duration", Long.TYPE, Long.valueOf(definitionEntity5.duration), new JsonFieldConstraint[0])).longValue();
        this.data.hasDefaultDefinition = JsonFieldUtils.has(jSONObject, true, "defaultDefinition");
        this.data.hasAdaptiveBitrate = JsonFieldUtils.has(jSONObject, true, "adaptiveBitrate");
        this.data.hasFormat = JsonFieldUtils.has(jSONObject, true, "format");
        this.data.hasDuration = JsonFieldUtils.has(jSONObject, true, "duration");
    }
}
