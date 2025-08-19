package com.bytedance.dux.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class DuxComponent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DuxComponent[] $VALUES;
    public static final DuxComponent ACTION_SHEET;
    public static final DuxComponent AVATAR;
    public static final DuxComponent BADGE;
    public static final DuxComponent BASIC_PANEL;
    public static final DuxComponent BOTTOM_NOTIFICATION;
    public static final DuxComponent BUTTON;
    public static final DuxComponent CAROUSEL_INDICATOR;
    public static final DuxComponent CHECK_BOX;
    public static final DuxComponent DIALOG;
    public static final DuxComponent FEEDBACK;
    public static final DuxComponent FILTER;
    public static final DuxComponent FILTER_PANEL;
    public static final DuxComponent FORM_ITEMS;
    public static final DuxComponent INFO_PANEL;
    public static final DuxComponent PICKER;
    public static final DuxComponent PLACEHOLDER;
    public static final DuxComponent POPOVER_MENU;
    public static final DuxComponent PROGRESS_INDICATOR;
    public static final DuxComponent RADIO;
    public static final DuxComponent SEARCH_BAR;
    public static final DuxComponent SELECTION;
    public static final DuxComponent SLIDER;
    public static final DuxComponent STEPPERS;
    public static final DuxComponent SWITCH;
    public static final DuxComponent TAB_BAR;
    public static final DuxComponent TAG;
    public static final DuxComponent TIPS;
    public static final DuxComponent TITLE_BAR;
    public static final DuxComponent TOAST;
    public static final DuxComponent TOOLTIPS;
    public static final DuxComponent UPLOADER;
    public static final DuxComponent VACANT_VIEW;
    public final String id;

    public static EnumEntries<DuxComponent> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static DuxComponent[] values() {
        return (DuxComponent[]) $VALUES.clone();
    }

    static {
        DuxComponent duxComponent = new DuxComponent("DIALOG", 0, "DuxDialog");
        DIALOG = duxComponent;
        DuxComponent duxComponent2 = new DuxComponent("BUTTON", 1, "DuxButton");
        BUTTON = duxComponent2;
        DuxComponent duxComponent3 = new DuxComponent("SWITCH", 2, "DuxSwitch");
        SWITCH = duxComponent3;
        DuxComponent duxComponent4 = new DuxComponent("ACTION_SHEET", 3, "DuxActionSheet");
        ACTION_SHEET = duxComponent4;
        DuxComponent duxComponent5 = new DuxComponent("BADGE", 4, "DuxBadge");
        BADGE = duxComponent5;
        DuxComponent duxComponent6 = new DuxComponent("TOAST", 5, "DuxToast");
        TOAST = duxComponent6;
        DuxComponent duxComponent7 = new DuxComponent("TITLE_BAR", 6, "DuxTitleBar");
        TITLE_BAR = duxComponent7;
        DuxComponent duxComponent8 = new DuxComponent("POPOVER_MENU", 7, "DuxPopoverMenu");
        POPOVER_MENU = duxComponent8;
        DuxComponent duxComponent9 = new DuxComponent("TAB_BAR", 8, "DuxTabLayout");
        TAB_BAR = duxComponent9;
        DuxComponent duxComponent10 = new DuxComponent("SEARCH_BAR", 9, "DuxSearchBar");
        SEARCH_BAR = duxComponent10;
        DuxComponent duxComponent11 = new DuxComponent("FORM_ITEMS", 10, "DuxForms");
        FORM_ITEMS = duxComponent11;
        DuxComponent duxComponent12 = new DuxComponent("FILTER", 11, "DuxFilter");
        FILTER = duxComponent12;
        DuxComponent duxComponent13 = new DuxComponent("RADIO", 12, "DuxRadio");
        RADIO = duxComponent13;
        DuxComponent duxComponent14 = new DuxComponent("CHECK_BOX", 13, "DuxCheckBox");
        CHECK_BOX = duxComponent14;
        DuxComponent duxComponent15 = new DuxComponent("INFO_PANEL", 14, "DuxInfoPanel");
        INFO_PANEL = duxComponent15;
        DuxComponent duxComponent16 = new DuxComponent("BOTTOM_NOTIFICATION", 15, "DuxPopupNotice");
        BOTTOM_NOTIFICATION = duxComponent16;
        DuxComponent duxComponent17 = new DuxComponent("TOOLTIPS", 16, "DuxPopover");
        TOOLTIPS = duxComponent17;
        DuxComponent duxComponent18 = new DuxComponent("TAG", 17, "DuxTag");
        TAG = duxComponent18;
        DuxComponent duxComponent19 = new DuxComponent("STEPPERS", 18, "DuxSteppers");
        STEPPERS = duxComponent19;
        DuxComponent duxComponent20 = new DuxComponent("AVATAR", 19, "DuxAvatar");
        AVATAR = duxComponent20;
        DuxComponent duxComponent21 = new DuxComponent("TIPS", 20, "DuxTips");
        TIPS = duxComponent21;
        DuxComponent duxComponent22 = new DuxComponent("BASIC_PANEL", 21, "DuxBasicPanel");
        BASIC_PANEL = duxComponent22;
        DuxComponent duxComponent23 = new DuxComponent("PICKER", 22, "DuxPicker");
        PICKER = duxComponent23;
        DuxComponent duxComponent24 = new DuxComponent("SELECTION", 23, "DuxSelection");
        SELECTION = duxComponent24;
        DuxComponent duxComponent25 = new DuxComponent("FILTER_PANEL", 24, "DuxFilterPanel");
        FILTER_PANEL = duxComponent25;
        DuxComponent duxComponent26 = new DuxComponent("PROGRESS_INDICATOR", 25, "DuxProgressIndicator");
        PROGRESS_INDICATOR = duxComponent26;
        DuxComponent duxComponent27 = new DuxComponent("CAROUSEL_INDICATOR", 26, "DuxCarouselIndicator");
        CAROUSEL_INDICATOR = duxComponent27;
        DuxComponent duxComponent28 = new DuxComponent("UPLOADER", 27, "DuxUploader");
        UPLOADER = duxComponent28;
        DuxComponent duxComponent29 = new DuxComponent("FEEDBACK", 28, "DuxFeedback");
        FEEDBACK = duxComponent29;
        DuxComponent duxComponent30 = new DuxComponent("SLIDER", 29, "DuxSlider");
        SLIDER = duxComponent30;
        DuxComponent duxComponent31 = new DuxComponent("VACANT_VIEW", 30, "DuxVacantView");
        VACANT_VIEW = duxComponent31;
        DuxComponent duxComponent32 = new DuxComponent("PLACEHOLDER", 31, "placeholder");
        PLACEHOLDER = duxComponent32;
        DuxComponent[] duxComponentArr = {duxComponent, duxComponent2, duxComponent3, duxComponent4, duxComponent5, duxComponent6, duxComponent7, duxComponent8, duxComponent9, duxComponent10, duxComponent11, duxComponent12, duxComponent13, duxComponent14, duxComponent15, duxComponent16, duxComponent17, duxComponent18, duxComponent19, duxComponent20, duxComponent21, duxComponent22, duxComponent23, duxComponent24, duxComponent25, duxComponent26, duxComponent27, duxComponent28, duxComponent29, duxComponent30, duxComponent31, duxComponent32};
        $VALUES = duxComponentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(duxComponentArr);
    }

    public static DuxComponent valueOf(String str) {
        return (DuxComponent) Enum.valueOf(DuxComponent.class, str);
    }

    public DuxComponent(String str, int i, String str2) {
        this.id = str2;
    }
}
