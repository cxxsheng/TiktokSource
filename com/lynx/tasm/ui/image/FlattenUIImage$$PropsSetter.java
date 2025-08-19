package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI$$PropsSetter;

/* loaded from: classes32.dex */
public class FlattenUIImage$$PropsSetter extends LynxFlattenUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxFlattenUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        FlattenUIImage flattenUIImage = (FlattenUIImage) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1937917490:
                if (str.equals("cap-insets-scale")) {
                    flattenUIImage.setCapInsetsScale(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1900756664:
                if (str.equals("enable-super-resolution")) {
                    flattenUIImage.setImageSR(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1492006372:
                if (str.equals("enable-resource-hint")) {
                    flattenUIImage.setEnableResourceHint(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1338903714:
                if (str.equals("skip-redirection")) {
                    flattenUIImage.setSkipRedirection(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1320385523:
                if (str.equals("async-redirect")) {
                    flattenUIImage.setAsyncRedirect(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1138223116:
                if (str.equals("image-config")) {
                    flattenUIImage.setImageConfig(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    flattenUIImage.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -931992873:
                if (str.equals("android-simple-cache-key")) {
                    flattenUIImage.setSimpleCacheKey(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -629825370:
                if (str.equals("loop-count")) {
                    flattenUIImage.setLoopCount(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -602643660:
                if (str.equals("fresco-nine-patch")) {
                    flattenUIImage.setFrescoNinePatch(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -320982203:
                if (str.equals("disable-default-resize")) {
                    flattenUIImage.setDisableDefaultResize(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -256430480:
                if (str.equals("prefetch-width")) {
                    flattenUIImage.setPreFetchWidth(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    flattenUIImage.setSource(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3357091:
                if (str.equals("mode")) {
                    flattenUIImage.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 108305470:
                if (str.equals("async-request")) {
                    flattenUIImage.setAsyncRequest(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 207594941:
                if (str.equals("prefetch-height")) {
                    flattenUIImage.setPreFetchHeight(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 263914060:
                if (str.equals("cache-choice")) {
                    flattenUIImage.setImageCacheChoice(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 516005201:
                if (str.equals("cap-insets")) {
                    flattenUIImage.setCapInsetsBackUp(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    flattenUIImage.setPlaceholder(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 681292984:
                if (str.equals("blur-radius")) {
                    flattenUIImage.setBlurRadius(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 828761943:
                if (str.equals("fetch-priority")) {
                    flattenUIImage.setImageRequestPriority(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 893413739:
                if (str.equals("image-transition-style")) {
                    flattenUIImage.setImageTransitionStyle(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 902281110:
                if (str.equals("suspendable")) {
                    flattenUIImage.setSuspendable(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1338737543:
                if (str.equals("placeholder-hash-config")) {
                    flattenUIImage.setImagePlaceHolderHashConfig(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    flattenUIImage.setAutoPlay(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 1515751784:
                if (str.equals("capInsets")) {
                    flattenUIImage.setCapInsets(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1615092063:
                if (str.equals("auto-size")) {
                    flattenUIImage.setAutoSize(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1739487650:
                if (str.equals("defer-src-invalidation")) {
                    flattenUIImage.setDeferInvalidation(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1856274660:
                if (str.equals("additional-custom-info")) {
                    flattenUIImage.setCustomParams(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1860054545:
                if (str.equals("tint-color")) {
                    flattenUIImage.setTintColor(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1998893929:
                if (str.equals("enable-custom-gif-decoder")) {
                    flattenUIImage.setEnableCustomGifDecoder(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2141225912:
                if (str.equals("extra-load-info")) {
                    flattenUIImage.setExtraLoadInfo(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
