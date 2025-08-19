package com.lynx.tasm.behavior.ui.image;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes32.dex */
public class AbsUIImage$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        AbsUIImage absUIImage = (AbsUIImage) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1937917490:
                if (str.equals("cap-insets-scale")) {
                    absUIImage.setCapInsetsScale(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1249491252:
                if (str.equals("cover-start")) {
                    absUIImage.setCoverStart(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    absUIImage.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -629825370:
                if (str.equals("loop-count")) {
                    absUIImage.setLoopCount(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -320982203:
                if (str.equals("disable-default-resize")) {
                    absUIImage.setDisableDefaultResize(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -256430480:
                if (str.equals("prefetch-width")) {
                    absUIImage.setPreFetchWidth(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    absUIImage.setSource(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    absUIImage.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 207594941:
                if (str.equals("prefetch-height")) {
                    absUIImage.setPreFetchHeight(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 516005201:
                if (str.equals("cap-insets")) {
                    absUIImage.setCapInsetsBackUp(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    absUIImage.setPlaceholder(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 681292984:
                if (str.equals("blur-radius")) {
                    absUIImage.setBlurRadius(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1198809474:
                if (str.equals("disable-default-placeholder")) {
                    absUIImage.setDisableDefaultPlaceholder(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1515751784:
                if (str.equals("capInsets")) {
                    absUIImage.setCapInsets(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1615092063:
                if (str.equals("auto-size")) {
                    absUIImage.setAutoSize(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
