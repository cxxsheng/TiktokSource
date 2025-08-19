package com.tt.miniapp.component.nativeview.textarea;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class TextAreaModelBuilder {
    public TextAreaModel data;
    public JSONObject jsonObject;

    public TextAreaModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public TextAreaModelBuilder(TextAreaModel textAreaModel) throws JSONException {
        this.data = textAreaModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("textAreaId", textAreaModel.textAreaId);
        this.jsonObject.put("style", new TextAreaStyleBuilder(textAreaModel.style).jsonObject());
        this.jsonObject.put("placeholderStyle", new TextAreaPlaceholderStyleBuilder(textAreaModel.placeholderStyle).jsonObject());
        this.jsonObject.put("maxlength", textAreaModel.maxlength);
        this.jsonObject.put("placeholder", textAreaModel.placeholder);
        this.jsonObject.put("disabled", textAreaModel.disabled);
        this.jsonObject.put("hidden", textAreaModel.hidden);
        this.jsonObject.put("autoHeight", textAreaModel.autoHeight);
        this.jsonObject.put("confirmType", textAreaModel.confirmType);
        this.jsonObject.put("confirmHold", textAreaModel.confirmHold);
        this.jsonObject.put("data", textAreaModel.data);
        this.jsonObject.put("fixed", textAreaModel.fixed);
        this.jsonObject.put("adjustPosition", textAreaModel.adjustPosition);
        this.jsonObject.put("zIndex", textAreaModel.zIndex);
        this.jsonObject.put("value", textAreaModel.value);
        this.jsonObject.put("holdKeyboard", textAreaModel.holdKeyboard);
        this.jsonObject.put("cursor", textAreaModel.cursor);
        this.jsonObject.put("selectionStart", textAreaModel.selectionStart);
        this.jsonObject.put("selectionEnd", textAreaModel.selectionEnd);
        this.jsonObject.put("focus", textAreaModel.focus);
        this.jsonObject.put("showConfirmBar", textAreaModel.showConfirmBar);
    }

    public TextAreaModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        TextAreaModel textAreaModel = new TextAreaModel();
        this.data = textAreaModel;
        textAreaModel.textAreaId = (String) JsonFieldUtils.opt(jSONObject, true, "textAreaId", String.class, textAreaModel.textAreaId, new JsonFieldConstraint[0]);
        this.data.style = new TextAreaStyleBuilder(jSONObject.optJSONObject("style")).data();
        this.data.placeholderStyle = new TextAreaPlaceholderStyleBuilder(jSONObject.optJSONObject("placeholderStyle")).data();
        TextAreaModel textAreaModel2 = this.data;
        Class cls = Integer.TYPE;
        textAreaModel2.maxlength = ((Integer) JsonFieldUtils.opt(jSONObject, true, "maxlength", cls, Integer.valueOf(textAreaModel2.maxlength), new JsonFieldConstraint[0])).intValue();
        TextAreaModel textAreaModel3 = this.data;
        textAreaModel3.placeholder = (String) JsonFieldUtils.opt(jSONObject, true, "placeholder", String.class, textAreaModel3.placeholder, new JsonFieldConstraint[0]);
        TextAreaModel textAreaModel4 = this.data;
        Class cls2 = Boolean.TYPE;
        textAreaModel4.disabled = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "disabled", cls2, Boolean.valueOf(textAreaModel4.disabled), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel5 = this.data;
        textAreaModel5.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", cls2, Boolean.valueOf(textAreaModel5.hidden), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel6 = this.data;
        textAreaModel6.autoHeight = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "autoHeight", cls2, Boolean.valueOf(textAreaModel6.autoHeight), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel7 = this.data;
        textAreaModel7.confirmType = (String) JsonFieldUtils.opt(jSONObject, true, "confirmType", String.class, textAreaModel7.confirmType, new JsonFieldConstraint[0]);
        TextAreaModel textAreaModel8 = this.data;
        textAreaModel8.confirmHold = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "confirmHold", cls2, Boolean.valueOf(textAreaModel8.confirmHold), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel9 = this.data;
        textAreaModel9.data = (String) JsonFieldUtils.opt(jSONObject, true, "data", String.class, textAreaModel9.data, new JsonFieldConstraint[0]);
        TextAreaModel textAreaModel10 = this.data;
        textAreaModel10.fixed = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixed", cls2, Boolean.valueOf(textAreaModel10.fixed), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel11 = this.data;
        textAreaModel11.adjustPosition = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "adjustPosition", cls2, Boolean.valueOf(textAreaModel11.adjustPosition), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel12 = this.data;
        textAreaModel12.zIndex = ((Integer) JsonFieldUtils.opt(jSONObject, true, "zIndex", cls, Integer.valueOf(textAreaModel12.zIndex), new JsonFieldConstraint[0])).intValue();
        TextAreaModel textAreaModel13 = this.data;
        textAreaModel13.value = (String) JsonFieldUtils.opt(jSONObject, true, "value", String.class, textAreaModel13.value, new JsonFieldConstraint[0]);
        TextAreaModel textAreaModel14 = this.data;
        textAreaModel14.holdKeyboard = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "holdKeyboard", cls2, Boolean.valueOf(textAreaModel14.holdKeyboard), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel15 = this.data;
        textAreaModel15.cursor = ((Integer) JsonFieldUtils.opt(jSONObject, true, "cursor", cls, Integer.valueOf(textAreaModel15.cursor), new JsonFieldConstraint[0])).intValue();
        TextAreaModel textAreaModel16 = this.data;
        textAreaModel16.selectionStart = ((Integer) JsonFieldUtils.opt(jSONObject, true, "selectionStart", cls, Integer.valueOf(textAreaModel16.selectionStart), new JsonFieldConstraint[0])).intValue();
        TextAreaModel textAreaModel17 = this.data;
        textAreaModel17.selectionEnd = ((Integer) JsonFieldUtils.opt(jSONObject, true, "selectionEnd", cls, Integer.valueOf(textAreaModel17.selectionEnd), new JsonFieldConstraint[0])).intValue();
        TextAreaModel textAreaModel18 = this.data;
        textAreaModel18.focus = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "focus", cls2, Boolean.valueOf(textAreaModel18.focus), new JsonFieldConstraint[0])).booleanValue();
        TextAreaModel textAreaModel19 = this.data;
        textAreaModel19.showConfirmBar = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showConfirmBar", cls2, Boolean.valueOf(textAreaModel19.showConfirmBar), new JsonFieldConstraint[0])).booleanValue();
        this.data.hasFixed = JsonFieldUtils.has(jSONObject, true, "fixed");
        this.data.hasMaxlength = JsonFieldUtils.has(jSONObject, true, "maxlength");
        this.data.hasValue = JsonFieldUtils.has(jSONObject, true, "value");
        this.data.hasPlaceholderStyle = JsonFieldUtils.has(jSONObject, true, "placeholderStyle");
        this.data.hasZIndex = JsonFieldUtils.has(jSONObject, true, "zIndex");
        this.data.hasAutoHeight = JsonFieldUtils.has(jSONObject, true, "autoHeight");
        this.data.hasPlaceholder = JsonFieldUtils.has(jSONObject, true, "placeholder");
        this.data.hasStyle = JsonFieldUtils.has(jSONObject, true, "style");
        this.data.hasConfirmType = JsonFieldUtils.has(jSONObject, true, "confirmType");
        this.data.hasConfirmHold = JsonFieldUtils.has(jSONObject, true, "confirmHold");
        this.data.hasHoldKeyboard = JsonFieldUtils.has(jSONObject, true, "holdKeyboard");
        this.data.hasAdjustPosition = JsonFieldUtils.has(jSONObject, true, "adjustPosition");
        this.data.hasCursor = JsonFieldUtils.has(jSONObject, true, "cursor");
        this.data.hasSelectionStart = JsonFieldUtils.has(jSONObject, true, "selectionStart");
        this.data.hasSelectionEnd = JsonFieldUtils.has(jSONObject, true, "selectionEnd");
        this.data.hasHidden = JsonFieldUtils.has(jSONObject, true, "hidden");
        this.data.hasDisabled = JsonFieldUtils.has(jSONObject, true, "disabled");
        this.data.hasFocus = JsonFieldUtils.has(jSONObject, true, "focus");
        this.data.hasShowConfirmBar = JsonFieldUtils.has(jSONObject, true, "showConfirmBar");
    }
}
