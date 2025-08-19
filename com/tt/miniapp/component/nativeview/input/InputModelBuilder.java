package com.tt.miniapp.component.nativeview.input;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class InputModelBuilder {
    public InputModel data;
    public JSONObject jsonObject;

    public InputModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public InputModelBuilder(InputModel inputModel) throws JSONException {
        this.data = inputModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("style", new StyleBuilder(inputModel.style).jsonObject());
        this.jsonObject.put("placeholderStyle", new PlaceholderStyleBuilder(inputModel.placeholderStyle).jsonObject());
        this.jsonObject.put("maxlength", inputModel.maxlength);
        this.jsonObject.put("inputId", inputModel.inputId);
        this.jsonObject.put("type", inputModel.type);
        this.jsonObject.put("placeholder", inputModel.placeholder);
        this.jsonObject.put("disabled", inputModel.disabled);
        this.jsonObject.put("hidden", inputModel.hidden);
        this.jsonObject.put("confirmType", inputModel.confirmType);
        this.jsonObject.put("data", inputModel.data);
        this.jsonObject.put("adjustPosition", inputModel.adjustPosition);
        this.jsonObject.put("value", inputModel.value);
        this.jsonObject.put("holdKeyboard", inputModel.holdKeyboard);
        this.jsonObject.put("cursor", inputModel.cursor);
        this.jsonObject.put("selectionStart", inputModel.selectionStart);
        this.jsonObject.put("selectionEnd", inputModel.selectionEnd);
        this.jsonObject.put("focus", inputModel.focus);
        this.jsonObject.put("password", inputModel.password);
        this.jsonObject.put("fixed", inputModel.fixed);
        this.jsonObject.put("zIndex", inputModel.zIndex);
        this.jsonObject.put("confirmHold", inputModel.confirmHold);
        this.jsonObject.put("hasFixed", inputModel.hasFixed);
    }

    public InputModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        InputModel inputModel = new InputModel();
        this.data = inputModel;
        inputModel.style = new StyleBuilder(jSONObject.optJSONObject("style")).data();
        this.data.placeholderStyle = new PlaceholderStyleBuilder(jSONObject.optJSONObject("placeholderStyle")).data();
        InputModel inputModel2 = this.data;
        Class cls = Integer.TYPE;
        inputModel2.maxlength = ((Integer) JsonFieldUtils.opt(jSONObject, true, "maxlength", cls, Integer.valueOf(inputModel2.maxlength), new JsonFieldConstraint[0])).intValue();
        InputModel inputModel3 = this.data;
        inputModel3.inputId = (String) JsonFieldUtils.opt(jSONObject, true, "inputId", String.class, inputModel3.inputId, new JsonFieldConstraint[0]);
        InputModel inputModel4 = this.data;
        inputModel4.type = (String) JsonFieldUtils.opt(jSONObject, true, "type", String.class, inputModel4.type, new JsonFieldConstraint[0]);
        InputModel inputModel5 = this.data;
        inputModel5.placeholder = (String) JsonFieldUtils.opt(jSONObject, true, "placeholder", String.class, inputModel5.placeholder, new JsonFieldConstraint[0]);
        InputModel inputModel6 = this.data;
        Class cls2 = Boolean.TYPE;
        inputModel6.disabled = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "disabled", cls2, Boolean.valueOf(inputModel6.disabled), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel7 = this.data;
        inputModel7.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", cls2, Boolean.valueOf(inputModel7.hidden), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel8 = this.data;
        inputModel8.confirmType = (String) JsonFieldUtils.opt(jSONObject, true, "confirmType", String.class, inputModel8.confirmType, new JsonFieldConstraint[0]);
        InputModel inputModel9 = this.data;
        inputModel9.data = (String) JsonFieldUtils.opt(jSONObject, true, "data", String.class, inputModel9.data, new JsonFieldConstraint[0]);
        InputModel inputModel10 = this.data;
        inputModel10.adjustPosition = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "adjustPosition", cls2, Boolean.valueOf(inputModel10.adjustPosition), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel11 = this.data;
        inputModel11.value = (String) JsonFieldUtils.opt(jSONObject, true, "value", String.class, inputModel11.value, new JsonFieldConstraint[0]);
        InputModel inputModel12 = this.data;
        inputModel12.holdKeyboard = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "holdKeyboard", cls2, Boolean.valueOf(inputModel12.holdKeyboard), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel13 = this.data;
        inputModel13.cursor = ((Integer) JsonFieldUtils.opt(jSONObject, true, "cursor", cls, Integer.valueOf(inputModel13.cursor), new JsonFieldConstraint[0])).intValue();
        InputModel inputModel14 = this.data;
        inputModel14.selectionStart = ((Integer) JsonFieldUtils.opt(jSONObject, true, "selectionStart", cls, Integer.valueOf(inputModel14.selectionStart), new JsonFieldConstraint[0])).intValue();
        InputModel inputModel15 = this.data;
        inputModel15.selectionEnd = ((Integer) JsonFieldUtils.opt(jSONObject, true, "selectionEnd", cls, Integer.valueOf(inputModel15.selectionEnd), new JsonFieldConstraint[0])).intValue();
        InputModel inputModel16 = this.data;
        inputModel16.focus = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "focus", cls2, Boolean.valueOf(inputModel16.focus), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel17 = this.data;
        inputModel17.password = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "password", cls2, Boolean.valueOf(inputModel17.password), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel18 = this.data;
        inputModel18.fixed = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "fixed", cls2, Boolean.valueOf(inputModel18.fixed), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel19 = this.data;
        inputModel19.zIndex = ((Integer) JsonFieldUtils.opt(jSONObject, true, "zIndex", cls, Integer.valueOf(inputModel19.zIndex), new JsonFieldConstraint[0])).intValue();
        InputModel inputModel20 = this.data;
        inputModel20.confirmHold = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "confirmHold", cls2, Boolean.valueOf(inputModel20.confirmHold), new JsonFieldConstraint[0])).booleanValue();
        InputModel inputModel21 = this.data;
        inputModel21.hasFixed = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hasFixed", cls2, Boolean.valueOf(inputModel21.hasFixed), new JsonFieldConstraint[0])).booleanValue();
        this.data.hasZIndex = JsonFieldUtils.has(jSONObject, true, "zIndex");
        this.data.hasMaxlength = JsonFieldUtils.has(jSONObject, true, "maxlength");
        this.data.hasValue = JsonFieldUtils.has(jSONObject, true, "value");
        this.data.hasPlaceholderStyle = JsonFieldUtils.has(jSONObject, true, "placeholderStyle");
        this.data.hasPlaceholder = JsonFieldUtils.has(jSONObject, true, "placeholder");
        this.data.hasStyle = JsonFieldUtils.has(jSONObject, true, "style");
        this.data.hasConfirmType = JsonFieldUtils.has(jSONObject, true, "confirmType");
        this.data.hasHoldKeyboard = JsonFieldUtils.has(jSONObject, true, "holdKeyboard");
        this.data.hasAdjustPosition = JsonFieldUtils.has(jSONObject, true, "adjustPosition");
        this.data.hasCursor = JsonFieldUtils.has(jSONObject, true, "cursor");
        this.data.hasSelectionStart = JsonFieldUtils.has(jSONObject, true, "selectionStart");
        this.data.hasSelectionEnd = JsonFieldUtils.has(jSONObject, true, "selectionEnd");
        this.data.hasHidden = JsonFieldUtils.has(jSONObject, true, "hidden");
        this.data.hasDisabled = JsonFieldUtils.has(jSONObject, true, "disabled");
        this.data.hasFocus = JsonFieldUtils.has(jSONObject, true, "focus");
        this.data.hasPassword = JsonFieldUtils.has(jSONObject, true, "password");
        this.data.hasType = JsonFieldUtils.has(jSONObject, true, "type");
        this.data.hasConfirmHold = JsonFieldUtils.has(jSONObject, true, "confirmHold");
    }
}
