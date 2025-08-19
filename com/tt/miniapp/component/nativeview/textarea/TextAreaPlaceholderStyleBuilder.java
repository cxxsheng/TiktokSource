package com.tt.miniapp.component.nativeview.textarea;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class TextAreaPlaceholderStyleBuilder {
    public TextAreaPlaceholderStyle data;
    public JSONObject jsonObject;

    public TextAreaPlaceholderStyle data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public TextAreaPlaceholderStyleBuilder(TextAreaPlaceholderStyle textAreaPlaceholderStyle) throws JSONException {
        this.data = textAreaPlaceholderStyle;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("fontWeight", textAreaPlaceholderStyle.fontWeight);
        this.jsonObject.put("fontSize", textAreaPlaceholderStyle.fontSize);
        this.jsonObject.put("color", textAreaPlaceholderStyle.color);
    }

    public TextAreaPlaceholderStyleBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        TextAreaPlaceholderStyle textAreaPlaceholderStyle = new TextAreaPlaceholderStyle();
        this.data = textAreaPlaceholderStyle;
        textAreaPlaceholderStyle.fontWeight = (String) JsonFieldUtils.opt(jSONObject, true, "fontWeight", String.class, textAreaPlaceholderStyle.fontWeight, new JsonFieldConstraint[0]);
        TextAreaPlaceholderStyle textAreaPlaceholderStyle2 = this.data;
        textAreaPlaceholderStyle2.fontSize = ((Integer) JsonFieldUtils.opt(jSONObject, true, "fontSize", Integer.TYPE, Integer.valueOf(textAreaPlaceholderStyle2.fontSize), new JsonFieldConstraint[0])).intValue();
        TextAreaPlaceholderStyle textAreaPlaceholderStyle3 = this.data;
        textAreaPlaceholderStyle3.color = (String) JsonFieldUtils.opt(jSONObject, true, "color", String.class, textAreaPlaceholderStyle3.color, new JsonFieldConstraint[0]);
    }
}
