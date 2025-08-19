package com.tt.miniapp.component.nativeview.input;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class StyleBuilder {
    public Style data;
    public JSONObject jsonObject;

    public Style data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public StyleBuilder(Style style) throws JSONException {
        this.data = style;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("width", style.width);
        this.jsonObject.put("height", style.height);
        this.jsonObject.put("left", style.left);
        this.jsonObject.put("top", style.top);
        this.jsonObject.put("fontWeight", style.fontWeight);
        this.jsonObject.put("fontSize", style.fontSize);
        this.jsonObject.put("textAlign", style.textAlign);
        this.jsonObject.put("color", style.color);
        this.jsonObject.put("backgroundColor", style.backgroundColor);
        this.jsonObject.put("marginBottom", style.marginBottom);
    }

    public StyleBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        Style style = new Style();
        this.data = style;
        Class cls = Integer.TYPE;
        style.width = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(style.width), Constraints.DIMENSION_RX)).intValue();
        Style style2 = this.data;
        style2.height = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(style2.height), Constraints.DIMENSION_RX)).intValue();
        Style style3 = this.data;
        style3.left = ((Integer) JsonFieldUtils.opt(jSONObject, true, "left", cls, Integer.valueOf(style3.left), Constraints.DIMENSION_RX)).intValue();
        Style style4 = this.data;
        style4.top = ((Integer) JsonFieldUtils.opt(jSONObject, true, "top", cls, Integer.valueOf(style4.top), Constraints.DIMENSION_RX)).intValue();
        Style style5 = this.data;
        style5.fontWeight = (String) JsonFieldUtils.opt(jSONObject, true, "fontWeight", String.class, style5.fontWeight, new JsonFieldConstraint[0]);
        Style style6 = this.data;
        style6.fontSize = ((Integer) JsonFieldUtils.opt(jSONObject, true, "fontSize", cls, Integer.valueOf(style6.fontSize), new JsonFieldConstraint[0])).intValue();
        Style style7 = this.data;
        style7.textAlign = (String) JsonFieldUtils.opt(jSONObject, true, "textAlign", String.class, style7.textAlign, new JsonFieldConstraint[0]);
        Style style8 = this.data;
        style8.color = (String) JsonFieldUtils.opt(jSONObject, true, "color", String.class, style8.color, new JsonFieldConstraint[0]);
        Style style9 = this.data;
        style9.backgroundColor = (String) JsonFieldUtils.opt(jSONObject, true, "backgroundColor", String.class, style9.backgroundColor, new JsonFieldConstraint[0]);
        Style style10 = this.data;
        style10.marginBottom = ((Integer) JsonFieldUtils.opt(jSONObject, true, "marginBottom", cls, Integer.valueOf(style10.marginBottom), Constraints.DIMENSION_RX)).intValue();
    }
}
