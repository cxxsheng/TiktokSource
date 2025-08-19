package com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType Immediately;
    public static final TriggerType OnAppBackground;
    public static final TriggerType OnFirstFrame;
    public static final TriggerType OnFirstRefresh;
    public static final TriggerType OnInit;
    public static final TriggerType OnRefresh;
    public static final TriggerType OnResume;
    public static final TriggerType Undefined;
    public static final TriggerType onAppForeground;
    public static final TriggerType onFinishLoad;
    public static final TriggerType onHalfScreenDialogClose;
    public static final TriggerType onHalfScreenDialogCloseOrNotShow;
    public static final TriggerType onHalfScreenDialogShow;
    public static final TriggerType onLeavePage;
    public static final TriggerType onScrollStateIdle;
    public static final TriggerType onScrollToTopCardEnd;
    public static final TriggerType onTabSelected;
    public static final TriggerType onUiComponentHide;
    public static final TriggerType onUiComponentShow;
    public static final TriggerType triggerCombination;
    public final String trigger;

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public final String getTrigger() {
        return this.trigger;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType triggerType = new TriggerType("Undefined", 0, "undefined");
        Undefined = triggerType;
        TriggerType triggerType2 = new TriggerType("Immediately", 1, "immediately");
        Immediately = triggerType2;
        TriggerType triggerType3 = new TriggerType("triggerCombination", 2, "trigger_combination");
        triggerCombination = triggerType3;
        TriggerType triggerType4 = new TriggerType("OnInit", 3, "on_page_load");
        OnInit = triggerType4;
        TriggerType triggerType5 = new TriggerType("OnResume", 4, "on_page_visible");
        OnResume = triggerType5;
        TriggerType triggerType6 = new TriggerType("OnFirstFrame", 5, "on_first_frame");
        OnFirstFrame = triggerType6;
        TriggerType triggerType7 = new TriggerType("OnFirstRefresh", 6, "on_first_refresh");
        OnFirstRefresh = triggerType7;
        TriggerType triggerType8 = new TriggerType("OnRefresh", 7, "on_refresh");
        OnRefresh = triggerType8;
        TriggerType triggerType9 = new TriggerType("OnAppBackground", 8, "on_app_background");
        OnAppBackground = triggerType9;
        TriggerType triggerType10 = new TriggerType("onAppForeground", 9, "on_app_foreground");
        onAppForeground = triggerType10;
        TriggerType triggerType11 = new TriggerType("onScrollStateIdle", 10, "on_scroll_end");
        onScrollStateIdle = triggerType11;
        TriggerType triggerType12 = new TriggerType("onLeavePage", 11, "on_leave_page");
        onLeavePage = triggerType12;
        TriggerType triggerType13 = new TriggerType("onHalfScreenDialogShow", 12, "on_half_screen_show");
        onHalfScreenDialogShow = triggerType13;
        TriggerType triggerType14 = new TriggerType("onHalfScreenDialogClose", 13, "on_half_screen_close");
        onHalfScreenDialogClose = triggerType14;
        TriggerType triggerType15 = new TriggerType("onHalfScreenDialogCloseOrNotShow", 14, "on_half_screen_close_or_not_show");
        onHalfScreenDialogCloseOrNotShow = triggerType15;
        TriggerType triggerType16 = new TriggerType("onScrollToTopCardEnd", 15, "on_scroll_to_top_card_end");
        onScrollToTopCardEnd = triggerType16;
        TriggerType triggerType17 = new TriggerType("onUiComponentShow", 16, "on_ui_component_show");
        onUiComponentShow = triggerType17;
        TriggerType triggerType18 = new TriggerType("onUiComponentHide", 17, "on_ui_component_hide");
        onUiComponentHide = triggerType18;
        TriggerType triggerType19 = new TriggerType("onTabSelected", 18, "on_tab_selected");
        onTabSelected = triggerType19;
        TriggerType triggerType20 = new TriggerType("onFinishLoad", 19, "on_finish_load");
        onFinishLoad = triggerType20;
        TriggerType[] triggerTypeArr = {triggerType, triggerType2, triggerType3, triggerType4, triggerType5, triggerType6, triggerType7, triggerType8, triggerType9, triggerType10, triggerType11, triggerType12, triggerType13, triggerType14, triggerType15, triggerType16, triggerType17, triggerType18, triggerType19, triggerType20};
        $VALUES = triggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i, String str2) {
        this.trigger = str2;
    }
}
