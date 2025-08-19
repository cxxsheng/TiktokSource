package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.image.AbsUIImage$$PropsSetter;

/* loaded from: classes32.dex */
public class UIImage$$PropsSetter extends AbsUIImage$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.image.AbsUIImage$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIImage uIImage = (UIImage) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1937917490:
                if (str.equals("cap-insets-scale")) {
                    uIImage.setCapInsetsScale(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1900756664:
                if (str.equals("enable-super-resolution")) {
                    uIImage.setImageSR(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1492006372:
                if (str.equals("enable-resource-hint")) {
                    uIImage.setEnableResourceHint(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1338903714:
                if (str.equals("skip-redirection")) {
                    uIImage.setSkipRedirection(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1320385523:
                if (str.equals("async-redirect")) {
                    uIImage.setAsyncRedirect(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1138223116:
                if (str.equals("image-config")) {
                    uIImage.setImageConfig(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -931992873:
                if (str.equals("android-simple-cache-key")) {
                    uIImage.setSimpleCacheKey(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -602643660:
                if (str.equals("fresco-nine-patch")) {
                    uIImage.setFrescoNinePatch(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 263914060:
                if (str.equals("cache-choice")) {
                    uIImage.setImageCacheChoice(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 512852970:
                if (str.equals("subsample")) {
                    uIImage.setSubSample(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 516005201:
                if (str.equals("cap-insets")) {
                    uIImage.setCapInsetsBackUp(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 828761943:
                if (str.equals("fetch-priority")) {
                    uIImage.setImageRequestPriority(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 893413739:
                if (str.equals("image-transition-style")) {
                    uIImage.setImageTransitionStyle(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 902281110:
                if (str.equals("suspendable")) {
                    uIImage.setSuspendable(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1090746891:
                if (str.equals("fresco-visible")) {
                    uIImage.setFrescoVisible(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1245269388:
                if (str.equals("fresco-attach")) {
                    uIImage.setFrescoAttach(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1338737543:
                if (str.equals("placeholder-hash-config")) {
                    uIImage.setImagePlaceHolderHashConfig(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    uIImage.setAutoPlay(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 1672916293:
                if (str.equals("fix-fresco-bug")) {
                    uIImage.fixFrescoWebPBug(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1739487650:
                if (str.equals("defer-src-invalidation")) {
                    uIImage.setDeferInvalidation(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1856274660:
                if (str.equals("additional-custom-info")) {
                    uIImage.setCustomParams(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1860054545:
                if (str.equals("tint-color")) {
                    uIImage.setTintColor(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    uIImage.setVisibility(stylesDiffMap.getInt(str, 1));
                    return;
                }
                break;
            case 1998893929:
                if (str.equals("enable-custom-gif-decoder")) {
                    uIImage.setEnableCustomGifDecoder(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2141225912:
                if (str.equals("extra-load-info")) {
                    uIImage.setExtraLoadInfo(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
