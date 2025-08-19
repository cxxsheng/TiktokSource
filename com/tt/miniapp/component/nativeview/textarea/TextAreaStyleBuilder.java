package com.tt.miniapp.component.nativeview.textarea;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class TextAreaStyleBuilder {
    public TextAreaStyle data;
    public JSONObject jsonObject;

    public TextAreaStyle data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public TextAreaStyleBuilder(TextAreaStyle textAreaStyle) throws JSONException {
        this.data = textAreaStyle;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("width", textAreaStyle.width);
        this.jsonObject.put("height", textAreaStyle.height);
        this.jsonObject.put("left", textAreaStyle.left);
        this.jsonObject.put("top", textAreaStyle.top);
        this.jsonObject.put("maxHeight", textAreaStyle.maxHeight);
        this.jsonObject.put("minHeight", textAreaStyle.minHeight);
        this.jsonObject.put("fontWeight", textAreaStyle.fontWeight);
        this.jsonObject.put("fontSize", textAreaStyle.fontSize);
        this.jsonObject.put("lineSpace", textAreaStyle.lineSpace);
        this.jsonObject.put("textAlign", textAreaStyle.textAlign);
        this.jsonObject.put("color", textAreaStyle.color);
        this.jsonObject.put("backgroundColor", textAreaStyle.backgroundColor);
        this.jsonObject.put("marginBottom", textAreaStyle.marginBottom);
    }

    public TextAreaStyleBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        TextAreaStyle textAreaStyle = new TextAreaStyle();
        this.data = textAreaStyle;
        Class cls = Integer.TYPE;
        textAreaStyle.width = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(textAreaStyle.width), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle2 = this.data;
        textAreaStyle2.height = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(textAreaStyle2.height), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle3 = this.data;
        textAreaStyle3.left = ((Integer) JsonFieldUtils.opt(jSONObject, true, "left", cls, Integer.valueOf(textAreaStyle3.left), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle4 = this.data;
        textAreaStyle4.top = ((Integer) JsonFieldUtils.opt(jSONObject, true, "top", cls, Integer.valueOf(textAreaStyle4.top), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle5 = this.data;
        textAreaStyle5.maxHeight = ((Integer) JsonFieldUtils.opt(jSONObject, true, "maxHeight", cls, Integer.valueOf(textAreaStyle5.maxHeight), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle6 = this.data;
        textAreaStyle6.minHeight = ((Integer) JsonFieldUtils.opt(jSONObject, true, "minHeight", cls, Integer.valueOf(textAreaStyle6.minHeight), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle7 = this.data;
        textAreaStyle7.fontWeight = (String) JsonFieldUtils.opt(jSONObject, true, "fontWeight", String.class, textAreaStyle7.fontWeight, new JsonFieldConstraint[0]);
        TextAreaStyle textAreaStyle8 = this.data;
        textAreaStyle8.fontSize = ((Integer) JsonFieldUtils.opt(jSONObject, true, "fontSize", cls, Integer.valueOf(textAreaStyle8.fontSize), new JsonFieldConstraint[0])).intValue();
        TextAreaStyle textAreaStyle9 = this.data;
        textAreaStyle9.lineSpace = ((Integer) JsonFieldUtils.opt(jSONObject, true, "lineSpace", cls, Integer.valueOf(textAreaStyle9.lineSpace), Constraints.DIMENSION_RX)).intValue();
        TextAreaStyle textAreaStyle10 = this.data;
        textAreaStyle10.textAlign = (String) JsonFieldUtils.opt(jSONObject, true, "textAlign", String.class, textAreaStyle10.textAlign, new JsonFieldConstraint[0]);
        TextAreaStyle textAreaStyle11 = this.data;
        textAreaStyle11.color = (String) JsonFieldUtils.opt(jSONObject, true, "color", String.class, textAreaStyle11.color, new JsonFieldConstraint[0]);
        TextAreaStyle textAreaStyle12 = this.data;
        textAreaStyle12.backgroundColor = (String) JsonFieldUtils.opt(jSONObject, true, "backgroundColor", String.class, textAreaStyle12.backgroundColor, new JsonFieldConstraint[0]);
        TextAreaStyle textAreaStyle13 = this.data;
        textAreaStyle13.marginBottom = ((Integer) JsonFieldUtils.opt(jSONObject, true, "marginBottom", cls, Integer.valueOf(textAreaStyle13.marginBottom), Constraints.DIMENSION_RX)).intValue();
    }
}
