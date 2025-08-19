package com.lynx.tasm.behavior.ui.list;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class UIList$$PropsSetter extends AbsLynxList$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.list.AbsLynxList$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIList uIList = (UIList) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1836837422:
                if (str.equals("scroll-index")) {
                    uIList.setScrollIndex(stylesDiffMap.getInt(str, -1));
                    return;
                }
                break;
            case -1775291141:
                if (str.equals("android-stack-from-end")) {
                    uIList.setStackFromEnd(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1751296064:
                if (str.equals("android-new-scroll-top")) {
                    uIList.setListNewScrollTopSwitch(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1498894801:
                if (str.equals("max-fling-velocity-percent")) {
                    uIList.setMaxFlingVelocityPercent(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case -1471202561:
                if (str.equals("android-enable-strict-scrollable")) {
                    uIList.setEnableStrictScrollable(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1305579111:
                if (str.equals("enable-nested-scroll")) {
                    uIList.enableNestedScroll(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -1232185977:
                if (str.equals("android-enable-gap-item-decoration")) {
                    uIList.setEnableGapItemDecoration(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1200045995:
                if (str.equals("use-old-sticky")) {
                    uIList.setListOldStickySwitch(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -1042889767:
                if (str.equals("enable-async-list")) {
                    uIList.setEnableAsyncList(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1035189822:
                if (str.equals("enable-new-exposure-strategy")) {
                    uIList.setNewAppear(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -942713210:
                if (str.equals("preload-buffer-count")) {
                    uIList.setPreloadBufferCount(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case -529325351:
                if (str.equals("list-platform-info")) {
                    uIList.setListPlatformInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -505938823:
                if (str.equals("update-list-info")) {
                    uIList.updateListActionInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 616977828:
                if (str.equals("android-preference-consume-gesture")) {
                    uIList.setPreferenceConsumeGesture(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 626658734:
                if (str.equals("android-enable-overflow")) {
                    uIList.setEnableOverflow(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 821895493:
                if (str.equals("android-enable-item-prefetch")) {
                    uIList.setEnableItemPrefetch(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 1458283840:
                if (str.equals("enable-size-cache")) {
                    uIList.setEnableSizeCache(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1598314955:
                if (str.equals("scroll-upper-lower-switch")) {
                    uIList.setUpperLowerSwitch(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1636003801:
                if (str.equals("enable-disappear")) {
                    uIList.setEnableDisappear(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1683042429:
                if (str.equals("android-diffable")) {
                    uIList.setDiffable(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1702184795:
                if (str.equals("android-trigger-sticky-layout")) {
                    uIList.setTriggerStickyLayout(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1816872768:
                if (str.equals("auto-measure")) {
                    uIList.setAutoMeasure(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1836550134:
                if (str.equals("android-ignore-attach-for-binding")) {
                    uIList.setAndroidIgnoreAttachForBinding(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1839496169:
                if (str.equals("android-enable-focus-search")) {
                    uIList.setEnableFocusSearch(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 1852315393:
                if (str.equals("item-holder-type")) {
                    uIList.setItemHolderType(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1892080416:
                if (str.equals("enable-rtl")) {
                    uIList.enableRtl(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2083253753:
                if (str.equals("vertical-orientation")) {
                    uIList.setVerticalOrientation(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
