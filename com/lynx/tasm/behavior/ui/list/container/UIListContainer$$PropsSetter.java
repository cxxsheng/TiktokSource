package com.lynx.tasm.behavior.ui.list.container;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes46.dex */
public class UIListContainer$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIListContainer uIListContainer = (UIListContainer) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2062142952:
                if (str.equals("update-animation-fade-in-duration")) {
                    uIListContainer.setUpdateAnimationFadeInDuration(stylesDiffMap.getInt(str, 100));
                    return;
                }
                break;
            case -1741552957:
                if (str.equals("enable-fade-in-animation")) {
                    uIListContainer.setEnableFadeInAnimation(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1512080424:
                if (str.equals("experimental-recycle-sticky-item")) {
                    uIListContainer.setEnableRecycleStickyItem(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -1305579111:
                if (str.equals("enable-nested-scroll")) {
                    uIListContainer.setEnableNestedScroll(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -892259863:
                if (str.equals("sticky")) {
                    uIListContainer.setEnableListSticky(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -773140599:
                if (str.equals("list-container-info")) {
                    uIListContainer.setDiffInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -711580976:
                if (str.equals("scroll-orientation")) {
                    uIListContainer.setScrollOrientation(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -169901481:
                if (str.equals("enable-scroll")) {
                    uIListContainer.setEnableScroll(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 954804946:
                if (str.equals("experimental-max-fling-distance-ratio")) {
                    uIListContainer.setMaxFlingDistanceRatio(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1013897100:
                if (str.equals("force-can-scroll")) {
                    uIListContainer.setForceCanScroll(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1276968466:
                if (str.equals("experimental-batch-render-strategy")) {
                    uIListContainer.setBatchRenderStrategy(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1296520439:
                if (str.equals("sticky-offset")) {
                    uIListContainer.setStickyOffset(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1844261742:
                if (str.equals("experimental-update-sticky-for-diff")) {
                    uIListContainer.setUpdateStickyForDiff(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 2069690902:
                if (str.equals("need-visible-item-info")) {
                    uIListContainer.setNeedVisibleItemInfo(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2083253753:
                if (str.equals("vertical-orientation")) {
                    uIListContainer.setVerticalOrientation(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2107607620:
                if (str.equals("item-snap")) {
                    uIListContainer.setPagingAlignment(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
