package com.tt.miniapp.component.nativeview.input;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class PlaceholderStyleBuilder {
    public PlaceholderStyle data;
    public JSONObject jsonObject;

    public PlaceholderStyle data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public PlaceholderStyleBuilder(PlaceholderStyle placeholderStyle) throws JSONException {
        this.data = placeholderStyle;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("fontWeight", placeholderStyle.fontWeight);
        this.jsonObject.put("fontSize", placeholderStyle.fontSize);
        this.jsonObject.put("color", placeholderStyle.color);
    }

    public PlaceholderStyleBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        PlaceholderStyle placeholderStyle = new PlaceholderStyle();
        this.data = placeholderStyle;
        placeholderStyle.fontWeight = (String) JsonFieldUtils.opt(jSONObject, true, "fontWeight", String.class, placeholderStyle.fontWeight, new JsonFieldConstraint[0]);
        PlaceholderStyle placeholderStyle2 = this.data;
        placeholderStyle2.fontSize = ((Integer) JsonFieldUtils.opt(jSONObject, true, "fontSize", Integer.TYPE, Integer.valueOf(placeholderStyle2.fontSize), new JsonFieldConstraint[0])).intValue();
        PlaceholderStyle placeholderStyle3 = this.data;
        placeholderStyle3.color = (String) JsonFieldUtils.opt(jSONObject, true, "color", String.class, placeholderStyle3.color, new JsonFieldConstraint[0]);
    }
}
