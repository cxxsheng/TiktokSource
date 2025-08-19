package com.bytedance.ies.xelement.picker;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes46.dex */
public class LynxPickerView$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        Boolean boolValueOf;
        LynxPickerView lynxPickerView = (LynxPickerView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1274708295:
                if (str.equals("fields")) {
                    lynxPickerView.setFields(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -854975978:
                if (str.equals("confirm-color")) {
                    lynxPickerView.setConfirmColor(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -752785969:
                if (str.equals("range-key")) {
                    lynxPickerView.setRangeKey(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case -586660946:
                if (str.equals("title-color")) {
                    lynxPickerView.setTitleColor(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -271594562:
                if (str.equals("confirm-string")) {
                    lynxPickerView.setConfirmString(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -28424822:
                if (str.equals("title-font-size")) {
                    lynxPickerView.setTitleFontSize(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    lynxPickerView.setEnd(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    lynxPickerView.setMode(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 49495748:
                if (str.equals("cancel-string")) {
                    lynxPickerView.setCancelString(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 108280125:
                if (str.equals("range")) {
                    lynxPickerView.setRange(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    lynxPickerView.setStart(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 110371416:
                if (str.equals(MiPushMessage.KEY_TITLE)) {
                    lynxPickerView.setTitle(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 111972721:
                if (str.equals("value")) {
                    lynxPickerView.setValue(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 270940796:
                if (str.equals("disabled")) {
                    if (stylesDiffMap.isNull(str)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(stylesDiffMap.getBoolean(str, false));
                    }
                    lynxPickerView.setDisabled(boolValueOf);
                    return;
                }
                break;
            case 1372139088:
                if (str.equals("cancel-color")) {
                    lynxPickerView.setCancelColor(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1732829925:
                if (str.equals("separator")) {
                    lynxPickerView.setSeparator(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
